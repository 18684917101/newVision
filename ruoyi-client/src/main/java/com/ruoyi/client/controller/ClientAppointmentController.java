package com.ruoyi.client.controller;

import java.util.List;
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
import com.ruoyi.common.core.domain.entity.DoctorScheduleSlot;
import com.ruoyi.system.service.IAppointmentRecordService;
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
    @Autowired
    private IAppointmentRecordService appointmentRecordService;

    @Autowired
    private IDoctorScheduleSlotService doctorScheduleSlotService;

    /**
     * 获取我的预约记录列表
     */
    @ApiOperation("获取我的预约记录列表")
    @GetMapping("/my")
    public AjaxResult getMyAppointments()
    {
        // TODO: 根据当前登录用户的微信OpenID查询绑定的就诊人预约记录
        String currentOpenId = getCurrentUserOpenId();
        if (currentOpenId == null)
        {
            return error("请先进行微信授权登录");
        }

        // 这里需要根据OpenID查找绑定的就诊人ID列表，然后查询预约记录
        // 暂时返回空列表，需要实现微信用户与就诊人的绑定关系
        return success("功能开发中，需要先实现微信用户与就诊人的绑定关系");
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
            // TODO: 校验该就诊人是否属于当前登录用户
            appointmentRecord.setCreateBy(getCurrentUserOpenId());
            int result = appointmentRecordService.insertAppointmentRecord(appointmentRecord);
            if (result > 0)
            {
                return success( appointmentRecord);
            }
            return error("预约失败");
        }
        catch (Exception e)
        {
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
     * 根据医生ID获取可用号源
     */
    @ApiOperation("根据医生ID获取可用号源")
    @GetMapping("/slots/doctor/{doctorId}")
    public AjaxResult getSlotsByDoctorId(@ApiParam("医生ID") @PathVariable Long doctorId)
    {
        DoctorScheduleSlot query = new DoctorScheduleSlot();
        query.setDoctorId(doctorId);
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectAvailableSlots(query);
        return success(list);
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