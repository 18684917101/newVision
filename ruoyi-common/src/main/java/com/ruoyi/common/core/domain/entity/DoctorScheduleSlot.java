package com.ruoyi.common.core.domain.entity;

import java.math.BigDecimal;
import java.util.Date;
import javax.validation.constraints.*;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.annotation.Excel.Type;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 医生排班号源对象 doctor_schedule_slot
 * 
 * @author ruoyi
 */
public class DoctorScheduleSlot extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 号源ID */
    @Excel(name = "号源序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "号源编号")
    private Long id;

    /** 医生ID */
    private Long doctorId;

    /** 医生姓名 */
    @Excel(name = "医生姓名")
    private String doctorName;

    /** 科室ID */
    private Long departmentId;

    /** 科室名称 */
    @Excel(name = "科室名称")
    private String departmentName;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 可预约人数上限 */
    @Excel(name = "可预约人数")
    private Integer capacity;

    /** 已预约人数 */
    @Excel(name = "已预约人数")
    private Integer bookedCount;

    /** 挂号费 */
    @Excel(name = "挂号费")
    private BigDecimal slotFee;

    /** 号源类型 */
    @Excel(name = "号源类型", readConverterExp = "NORMAL=普通号,EXPERT=专家号,SPECIAL=特需号")
    private String slotType;

    /** 地点/院区 */
    @Excel(name = "地点")
    private String location;

    /** 诊室号 */
    @Excel(name = "诊室号")
    private String roomNo;

    /** 号源状态 */
    @Excel(name = "号源状态", readConverterExp = "OPEN=开放,FULL=已满,CLOSED=关闭,CANCELLED=已取消")
    private String status;

    public DoctorScheduleSlot()
    {

    }

    public DoctorScheduleSlot(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    @NotNull(message = "医生ID不能为空")
    public Long getDoctorId()
    {
        return doctorId;
    }

    public void setDoctorId(Long doctorId)
    {
        this.doctorId = doctorId;
    }

    @Xss(message = "医生姓名不能包含脚本字符")
    @NotBlank(message = "医生姓名不能为空")
    @Size(min = 0, max = 64, message = "医生姓名长度不能超过64个字符")
    public String getDoctorName()
    {
        return doctorName;
    }

    public void setDoctorName(String doctorName)
    {
        this.doctorName = doctorName;
    }

    @NotNull(message = "科室ID不能为空")
    public Long getDepartmentId()
    {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId)
    {
        this.departmentId = departmentId;
    }

    @Xss(message = "科室名称不能包含脚本字符")
    @NotBlank(message = "科室名称不能为空")
    @Size(min = 0, max = 64, message = "科室名称长度不能超过64个字符")
    public String getDepartmentName()
    {
        return departmentName;
    }

    public void setDepartmentName(String departmentName)
    {
        this.departmentName = departmentName;
    }

    @NotNull(message = "开始时间不能为空")
    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    @NotNull(message = "结束时间不能为空")
    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    @NotNull(message = "可预约人数不能为空")
    @Min(value = 1, message = "可预约人数至少为1")
    public Integer getCapacity()
    {
        return capacity;
    }

    public void setCapacity(Integer capacity)
    {
        this.capacity = capacity;
    }

    @NotNull(message = "已预约人数不能为空")
    @Min(value = 0, message = "已预约人数不能为负数")
    public Integer getBookedCount()
    {
        return bookedCount;
    }

    public void setBookedCount(Integer bookedCount)
    {
        this.bookedCount = bookedCount;
    }

    public BigDecimal getSlotFee()
    {
        return slotFee;
    }

    public void setSlotFee(BigDecimal slotFee)
    {
        this.slotFee = slotFee;
    }

    @NotBlank(message = "号源类型不能为空")
    public String getSlotType()
    {
        return slotType;
    }

    public void setSlotType(String slotType)
    {
        this.slotType = slotType;
    }

    @Size(min = 0, max = 64, message = "地点长度不能超过64个字符")
    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    @Size(min = 0, max = 32, message = "诊室号长度不能超过32个字符")
    public String getRoomNo()
    {
        return roomNo;
    }

    public void setRoomNo(String roomNo)
    {
        this.roomNo = roomNo;
    }

    @NotBlank(message = "号源状态不能为空")
    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    /**
     * 是否开放状态
     */
    public boolean isOpen()
    {
        return "OPEN".equals(this.status);
    }

    /**
     * 是否已满状态
     */
    public boolean isFull()
    {
        return "FULL".equals(this.status);
    }

    /**
     * 是否关闭状态
     */
    public boolean isClosed()
    {
        return "CLOSED".equals(this.status);
    }

    /**
     * 是否已取消状态
     */
    public boolean isCancelled()
    {
        return "CANCELLED".equals(this.status);
    }

    /**
     * 获取剩余可预约数量
     */
    public Integer getAvailableCount()
    {
        if (capacity != null && bookedCount != null)
        {
            return capacity - bookedCount;
        }
        return 0;
    }

    /**
     * 是否还有可预约名额
     */
    public boolean hasAvailableSlot()
    {
        return getAvailableCount() > 0 && isOpen();
    }

    /**
     * 是否为普通号
     */
    public boolean isNormalSlot()
    {
        return "NORMAL".equals(this.slotType);
    }

    /**
     * 是否为专家号
     */
    public boolean isExpertSlot()
    {
        return "EXPERT".equals(this.slotType);
    }

    /**
     * 是否为特需号
     */
    public boolean isSpecialSlot()
    {
        return "SPECIAL".equals(this.slotType);
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("doctorId", getDoctorId())
            .append("doctorName", getDoctorName())
            .append("departmentId", getDepartmentId())
            .append("departmentName", getDepartmentName())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("capacity", getCapacity())
            .append("bookedCount", getBookedCount())
            .append("slotFee", getSlotFee())
            .append("slotType", getSlotType())
            .append("location", getLocation())
            .append("roomNo", getRoomNo())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}