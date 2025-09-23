package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.core.domain.entity.AppointmentRecord;
import com.ruoyi.system.service.IAppointmentRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 预约记录管理Controller
 * 
 * @author ruoyi
 */
@Api(tags = "预约记录管理")
@RestController
@RequestMapping("/system/appointment")
public class AppointmentRecordController extends BaseController
{
    @Autowired
    private IAppointmentRecordService appointmentRecordService;

    /**
     * 查询预约记录列表
     */
    @ApiOperation("查询预约记录列表")
    @PreAuthorize("@ss.hasPermi('system:appointment:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppointmentRecord appointmentRecord)
    {
        startPage();
        List<AppointmentRecord> list = appointmentRecordService.selectAppointmentRecordList(appointmentRecord);
        return getDataTable(list);
    }

    /**
     * 导出预约记录列表
     */
//    @ApiOperation("导出预约记录列表")
//    @PreAuthorize("@ss.hasPermi('system:appointment:export')")
//    @Log(title = "预约记录", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, AppointmentRecord appointmentRecord)
//    {
//        List<AppointmentRecord> list = appointmentRecordService.selectAppointmentRecordList(appointmentRecord);
//        ExcelUtil<AppointmentRecord> util = new ExcelUtil<AppointmentRecord>(AppointmentRecord.class);
//        util.exportExcel(response, list, "预约记录数据");
//    }

    /**
     * 获取预约记录详细信息
     */
    @ApiOperation("获取预约记录详细信息")
    @PreAuthorize("@ss.hasPermi('system:appointment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(appointmentRecordService.selectAppointmentRecordById(id));
    }

    /**
     * 新增预约记录
     */
    @ApiOperation("新增预约记录")
    @PreAuthorize("@ss.hasPermi('system:appointment:add')")
    @Log(title = "预约记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppointmentRecord appointmentRecord)
    {
        appointmentRecord.setCreateBy(getUsername());
        return toAjax(appointmentRecordService.insertAppointmentRecord(appointmentRecord));
    }

    /**
     * 修改预约记录
     */
    @ApiOperation("修改预约记录")
    @PreAuthorize("@ss.hasPermi('system:appointment:edit')")
    @Log(title = "预约记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppointmentRecord appointmentRecord)
    {
        appointmentRecord.setUpdateBy(getUsername());
        return toAjax(appointmentRecordService.updateAppointmentRecord(appointmentRecord));
    }

    /**
     * 取消预约
     */
    @ApiOperation("取消预约")
    @PreAuthorize("@ss.hasPermi('system:appointment:edit')")
    @Log(title = "取消预约", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel/{id}")
    public AjaxResult cancel(@PathVariable("id") Long id, @RequestBody AppointmentRecord appointmentRecord)
    {
        return toAjax(appointmentRecordService.cancelAppointment(id, appointmentRecord.getCancelReason(), getUsername()));
    }

    /**
     * 更新预约状态
     */
    @ApiOperation("更新预约状态")
    @PreAuthorize("@ss.hasPermi('system:appointment:edit')")
    @Log(title = "更新预约状态", businessType = BusinessType.UPDATE)
    @PutMapping("/status/{id}/{status}")
    public AjaxResult updateStatus(@PathVariable("id") Long id, @PathVariable("status") String status)
    {
        return toAjax(appointmentRecordService.updateAppointmentStatus(id, status, getUsername()));
    }

    /**
     * 更新支付状态
     */
    @ApiOperation("更新支付状态")
    @PreAuthorize("@ss.hasPermi('system:appointment:edit')")
    @Log(title = "更新支付状态", businessType = BusinessType.UPDATE)
    @PutMapping("/payment/{id}/{paymentStatus}")
    public AjaxResult updatePaymentStatus(@PathVariable("id") Long id, @PathVariable("paymentStatus") String paymentStatus)
    {
        return toAjax(appointmentRecordService.updatePaymentStatus(id, paymentStatus, getUsername()));
    }

    /**
     * 删除预约记录
     */
    @ApiOperation("删除预约记录")
    @PreAuthorize("@ss.hasPermi('system:appointment:remove')")
    @Log(title = "预约记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(appointmentRecordService.deleteAppointmentRecordByIds(ids));
    }

//    /**
//     * 根据预约单号查询预约记录
//     */
//    @ApiOperation("根据预约单号查询预约记录")
//    @PreAuthorize("@ss.hasPermi('system:appointment:query')")
//    @GetMapping("/no/{appointmentNo}")
//    public AjaxResult getByNo(@PathVariable("appointmentNo") String appointmentNo)
//    {
//        return success(appointmentRecordService.selectAppointmentRecordByNo(appointmentNo));
//    }
//
//    /**
//     * 根据就诊人ID查询预约记录
//     */
//    @ApiOperation("根据就诊人ID查询预约记录")
//    @PreAuthorize("@ss.hasPermi('system:appointment:query')")
//    @GetMapping("/customer/{customerAccountId}")
//    public AjaxResult getByCustomerId(@PathVariable("customerAccountId") Long customerAccountId)
//    {
//        List<AppointmentRecord> list = appointmentRecordService.selectAppointmentRecordByCustomerId(customerAccountId);
//        return success(list);
//    }
//
//    /**
//     * 根据医生ID查询预约记录
//     */
//    @ApiOperation("根据医生ID查询预约记录")
//    @PreAuthorize("@ss.hasPermi('system:appointment:query')")
//    @GetMapping("/doctor/{doctorId}")
//    public AjaxResult getByDoctorId(@PathVariable("doctorId") Long doctorId)
//    {
//        List<AppointmentRecord> list = appointmentRecordService.selectAppointmentRecordByDoctorId(doctorId);
//        return success(list);
//    }
}