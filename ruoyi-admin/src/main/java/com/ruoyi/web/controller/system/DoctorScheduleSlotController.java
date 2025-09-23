package com.ruoyi.web.controller.system;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.core.domain.entity.DoctorScheduleSlot;
import com.ruoyi.system.service.IDoctorScheduleSlotService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 医生排班号源管理Controller
 * 
 * @author ruoyi
 */
@Api(tags = "医生排班号源管理")
@RestController
@RequestMapping("/system/schedule")
public class DoctorScheduleSlotController extends BaseController
{
    @Autowired
    private IDoctorScheduleSlotService doctorScheduleSlotService;

    /**
     * 查询医生排班号源列表
     */
    @ApiOperation("查询医生排班号源列表")
    @PreAuthorize("@ss.hasPermi('system:schedule:list')")
    @GetMapping("/list")
    public TableDataInfo list(DoctorScheduleSlot doctorScheduleSlot)
    {
        startPage();
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectDoctorScheduleSlotList(doctorScheduleSlot);
        return getDataTable(list);
    }

    /**
     * 导出医生排班号源列表
     */
    @ApiOperation("导出医生排班号源列表")
    @PreAuthorize("@ss.hasPermi('system:schedule:export')")
    @Log(title = "医生排班号源", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DoctorScheduleSlot doctorScheduleSlot)
    {
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectDoctorScheduleSlotList(doctorScheduleSlot);
        ExcelUtil<DoctorScheduleSlot> util = new ExcelUtil<DoctorScheduleSlot>(DoctorScheduleSlot.class);
        util.exportExcel(response, list, "医生排班号源数据");
    }

    /**
     * 获取医生排班号源详细信息
     */
    @ApiOperation("获取医生排班号源详细信息")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(doctorScheduleSlotService.selectDoctorScheduleSlotById(id));
    }

    /**
     * 新增医生排班号源
     */
    @ApiOperation("新增医生排班号源")
    @PreAuthorize("@ss.hasPermi('system:schedule:add')")
    @Log(title = "医生排班号源", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DoctorScheduleSlot doctorScheduleSlot)
    {
        doctorScheduleSlot.setCreateBy(getUsername());
        return toAjax(doctorScheduleSlotService.insertDoctorScheduleSlot(doctorScheduleSlot));
    }

    /**
     * 修改医生排班号源
     */
    @ApiOperation("修改医生排班号源")
    @PreAuthorize("@ss.hasPermi('system:schedule:edit')")
    @Log(title = "医生排班号源", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DoctorScheduleSlot doctorScheduleSlot)
    {
        doctorScheduleSlot.setUpdateBy(getUsername());
        return toAjax(doctorScheduleSlotService.updateDoctorScheduleSlot(doctorScheduleSlot));
    }

    /**
     * 删除医生排班号源
     */
    @ApiOperation("删除医生排班号源")
    @PreAuthorize("@ss.hasPermi('system:schedule:remove')")
    @Log(title = "医生排班号源", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(doctorScheduleSlotService.deleteDoctorScheduleSlotByIds(ids));
    }

    /**
     * 根据医生ID查询排班号源
     */
    @ApiOperation("根据医生ID查询排班号源")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping("/doctor/{doctorId}")
    public AjaxResult getByDoctorId(@PathVariable("doctorId") Long doctorId)
    {
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectDoctorScheduleSlotByDoctorId(doctorId);
        return success(list);
    }

    /**
     * 根据科室ID查询排班号源
     */
    @ApiOperation("根据科室ID查询排班号源")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping("/department/{departmentId}")
    public AjaxResult getByDepartmentId(@PathVariable("departmentId") Long departmentId)
    {
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectDoctorScheduleSlotByDeptId(departmentId);
        return success(list);
    }

    /**
     * 查询可用的排班号源
     */
    @ApiOperation("查询可用的排班号源")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping("/available")
    public AjaxResult getAvailableSlots(DoctorScheduleSlot doctorScheduleSlot)
    {
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectAvailableSlots(doctorScheduleSlot);
        return success(list);
    }

    /**
     * 根据时间范围查询排班号源
     */
    @ApiOperation("根据时间范围查询排班号源")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping("/timeRange")
    public AjaxResult getByTimeRange(
            @RequestParam("startTime") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @RequestParam("endTime") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime)
    {
        List<DoctorScheduleSlot> list = doctorScheduleSlotService.selectSlotsByTimeRange(startTime, endTime);
        return success(list);
    }

    /**
     * 更新号源状态
     */
    @ApiOperation("更新号源状态")
    @PreAuthorize("@ss.hasPermi('system:schedule:edit')")
    @Log(title = "更新号源状态", businessType = BusinessType.UPDATE)
    @PutMapping("/status/{id}/{status}")
    public AjaxResult updateStatus(@PathVariable("id") Long id, @PathVariable("status") String status)
    {
        return toAjax(doctorScheduleSlotService.updateSlotStatus(id, status, getUsername()));
    }

    /**
     * 校验医生时间段冲突
     */
    @ApiOperation("校验医生时间段冲突")
    @PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @GetMapping("/checkConflict")
    public AjaxResult checkTimeConflict(
            @RequestParam("doctorId") Long doctorId,
            @RequestParam("startTime") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @RequestParam("endTime") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime)
    {
        boolean hasConflict = doctorScheduleSlotService.checkTimeConflict(doctorId, startTime, endTime);
        return success(hasConflict);
    }
}