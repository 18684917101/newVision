package com.ruoyi.client.controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.ruoyi.client.service.ClientLoginUser;
import com.ruoyi.client.service.EnterpriseWeChatNotificationService;
import com.ruoyi.client.utils.ClientUserUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.AppointmentRecord;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import com.ruoyi.common.core.domain.entity.DoctorScheduleSlot;
import com.ruoyi.system.service.IAppointmentRecordService;
import com.ruoyi.system.service.ICustomerAccountService;
import com.ruoyi.system.service.IDoctorScheduleSlotService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 微信小程序端预约挂号接口
 * 
 * @author ruoyi
 */
@Api(tags = "小程序端预约挂号")
@RestController
@RequestMapping("/c/appointment")
public class ClientAppointmentController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(ClientAppointmentController.class);
    
    @Autowired
    private IAppointmentRecordService appointmentRecordService;

    @Autowired
    private IDoctorScheduleSlotService doctorScheduleSlotService;

    @Autowired
    private ICustomerAccountService customerAccountService;

    @Autowired
    private EnterpriseWeChatNotificationService enterpriseWeChatNotificationService;

    /**
     * 获取我的预约记录列表
     */
    @ApiOperation("获取我的预约记录列表")
    @GetMapping("/my")
    public AjaxResult getMyAppointments()
    {
        try
        {

            String currentOpenId = ClientUserUtils.getCurrentOpenId();;
            if (currentOpenId == null)
            {
                return error("请先进行微信授权登录");
            }

            // 根据微信OpenID查询绑定的就诊人列表
            List<CustomerAccount> customerAccounts = customerAccountService.selectCustomerAccountListByWechatOpenid(currentOpenId);
            if (customerAccounts == null || customerAccounts.isEmpty())
            {
                log.info("微信用户 {} 暂无绑定的就诊人", currentOpenId);
                return success(Collections.emptyList());
            }

            // 提取就诊人ID列表
            List<Long> customerAccountIds = customerAccounts.stream()
                    .map(CustomerAccount::getId)
                    .collect(Collectors.toList());

            // 根据就诊人ID列表查询预约记录
            List<AppointmentRecord> appointmentRecords = appointmentRecordService.selectAppointmentRecordByCustomerIds(customerAccountIds);
            
            log.info("微信用户 {} 查询到 {} 条预约记录", currentOpenId, appointmentRecords.size());
            return success(appointmentRecords);
        }
        catch (Exception e)
        {
            log.error("获取我的预约记录失败，微信OpenID: {}", getCurrentUserOpenId(), e);
            return error("获取预约记录失败：" + e.getMessage());
        }
    }

    /**
     * 根据就诊人ID获取预约记录
     */
    @ApiOperation("根据就诊人ID获取预约记录")
    @GetMapping("/customer/{customerAccountId}")
    public AjaxResult getAppointmentsByCustomerId(@ApiParam("就诊人ID") @PathVariable Long customerAccountId)
    {
        // TODO: 校验该就诊人是否属于当前登录用户
        List<AppointmentRecord> list = appointmentRecordService.selectAppointmentRecordByCustomerId(customerAccountId);
        return success(list);
    }

    /**
     * 根据预约ID获取预约详情
     */
    @ApiOperation("根据预约ID获取预约详情")
    @GetMapping("/{id}")
    public AjaxResult getAppointmentDetail(@ApiParam("预约ID") @PathVariable Long id)
    {
        AppointmentRecord appointment = appointmentRecordService.selectAppointmentRecordById(id);
        if (appointment == null)
        {
            return error("预约记录不存在");
        }
        return success(appointment);
    }

    /**
     * 根据预约单号获取预约详情
     */
    @ApiOperation("根据预约单号获取预约详情")
    @GetMapping("/no/{appointmentNo}")
    public AjaxResult getAppointmentByNo(@ApiParam("预约单号") @PathVariable String appointmentNo)
    {
        AppointmentRecord appointment = appointmentRecordService.selectAppointmentRecordByNo(appointmentNo);
        if (appointment == null)
        {
            return error("预约记录不存在");
        }
        return success(appointment);
    }

    /**
     * 创建预约挂号
     */
    @ApiOperation("创建预约挂号")
    @PostMapping
    public AjaxResult createAppointment(@Validated @RequestBody AppointmentRecord appointmentRecord)
    {
        try
        {

            appointmentRecord.setCreateBy(getCurrentUserOpenId());
            int result = appointmentRecordService.insertAppointmentRecord(appointmentRecord);
            if (result > 0)
            {
                // 预约成功后发送企微机器人通知
                try
                {
                    enterpriseWeChatNotificationService.sendAppointmentNotification(appointmentRecord);
                }
                catch (Exception e)
                {
                    log.warn("发送企微通知失败，但预约已成功创建，预约单号: {}, 错误: {}", 
                        appointmentRecord.getAppointmentNo(), e.getMessage());
                }
                return success(appointmentRecord);
            }
            return error("预约失败");
        }
        catch (Exception e)
        {
            log.error("创建预约失败，预约信息: {}", appointmentRecord, e);
            return error(e.getMessage());
        }
    }

    /**
     * 取消预约
     */
    @ApiOperation("取消预约")
    @PutMapping("/cancel/{id}")
    public AjaxResult cancelAppointment(@ApiParam("预约ID") @PathVariable Long id, 
                                      @RequestBody AppointmentRecord appointmentRecord)
    {
        try
        {
            // TODO: 校验该预约是否属于当前登录用户
            int result = appointmentRecordService.cancelAppointment(id, appointmentRecord.getCancelReason(), getCurrentUserOpenId());
            if (result > 0)
            {
                return success("取消预约成功");
            }
            return error("取消预约失败");
        }
        catch (Exception e)
        {
            log.error("取消预约失败，预约ID: {}, 取消原因: {}", id, appointmentRecord.getCancelReason(), e);
            return error(e.getMessage());
        }
    }

    /**
     * 获取可用号源列表
     */
    @ApiOperation("获取可用号源列表")
    @GetMapping("/slots/available")
    public AjaxResult getAvailableSlots(DoctorScheduleSlot doctorScheduleSlot)
    {
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectAvailableSlots(doctorScheduleSlot);
        return success(list);
    }

    /**
     * 根据医生ID和日期获取可用号源
     */
    @ApiOperation("根据医生ID和日期获取可用号源")
    @GetMapping("/slots/doctor/{doctorId}/{date}")
    public AjaxResult getSlotsByDoctorIdAndDate(@ApiParam("医生ID") @PathVariable Long doctorId,
                                               @ApiParam("日期(yyyy-MM-dd)") @PathVariable String date)
    {
        try
        {
            // 解析日期参数
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date targetDate = sdf.parse(date);
            
            // 计算当天的开始和结束时间
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(targetDate);
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            Date startTime = calendar.getTime();
            
            calendar.add(Calendar.DAY_OF_MONTH, 1);
            Date endTime = calendar.getTime();
            
            // 构建查询条件
            DoctorScheduleSlot query = new DoctorScheduleSlot();
            query.setDoctorId(doctorId);
            
            // 使用params传递时间范围参数
            Map<String, Object> params = new HashMap<>();
            params.put("queryStartTime", startTime);
            params.put("queryEndTime", endTime);
            query.setParams(params);
            
            List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectAvailableSlots(query);
            return success(list);
        }
        catch (ParseException e)
        {
            log.error("日期格式解析错误，输入日期: {}", date, e);
            return error("日期格式错误，请使用 yyyy-MM-dd 格式");
        }
        catch (Exception e)
        {
            log.error("查询医生号源失败，医生ID: {}, 日期: {}", doctorId, date, e);
            return error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据科室ID获取可用号源
     */
    @ApiOperation("根据科室ID获取可用号源")
    @GetMapping("/slots/department/{departmentId}")
    public AjaxResult getSlotsByDepartmentId(@ApiParam("科室ID") @PathVariable Long departmentId)
    {
        DoctorScheduleSlot query = new DoctorScheduleSlot();
        query.setDepartmentId(departmentId);
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectAvailableSlots(query);
        return success(list);
    }

    /**
     * 获取号源详情
     */
    @ApiOperation("获取号源详情")
    @GetMapping("/slots/{id}")
    public AjaxResult getSlotDetail(@ApiParam("号源ID") @PathVariable Long id)
    {
        DoctorScheduleSlot slot = doctorScheduleSlotService.selectDoctorScheduleSlotById(id);
        if (slot == null)
        {
            return error("号源不存在");
        }
        return success(slot);
    }

    /**
     * 校验是否已预约该号源
     */
    @ApiOperation("校验是否已预约该号源")
    @GetMapping("/check/{scheduleId}/{customerAccountId}")
    public AjaxResult checkAppointmentExists(@ApiParam("号源ID") @PathVariable Long scheduleId,
                                           @ApiParam("就诊人ID") @PathVariable Long customerAccountId)
    {
        boolean exists = appointmentRecordService.checkAppointmentExists(scheduleId, customerAccountId);
        return success(exists);
    }

    /**
     * 获取当前用户的微信OpenID
     * TODO: 实现微信授权登录逻辑
     */
    private String getCurrentUserOpenId()
    {


        // 这里需要实现微信授权登录后获取用户OpenID的逻辑
        // 可以从JWT token中解析，或从session中获取
        return "temp_openid"; // 临时返回，实际需要实现微信登录
    }
}