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
 * 预约记录对象 appointment_record
 * 
 * @author ruoyi
 */
public class AppointmentRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    @Excel(name = "预约序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "预约编号")
    private Long id;

    /** 预约单号 */
    @Excel(name = "预约单号")
    private String appointmentNo;

    /** 排班/号源ID */
    private Long scheduleId;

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

    /** 就诊人ID */
    private Long customerAccountId;

    /** 就诊人姓名 */
    @Excel(name = "就诊人姓名")
    private String customerAccountName;


    /** 预约状态 */
    @Excel(name = "预约状态", readConverterExp = "BOOKED=已预约,CANCELLED=已取消,VISITED=已就诊,NO_SHOW=爽约")
    private String status;

    /** 支付状态 */
    @Excel(name = "支付状态", readConverterExp = "UNPAID=未支付,PAID=已支付,REFUNDED=已退款")
    private String paymentStatus;

    /** 挂号费 */
    @Excel(name = "挂号费")
    private BigDecimal appointmentFee;

    /** 取消时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "取消时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date cancelTime;

    /** 取消原因 */
    @Excel(name = "取消原因")
    private String cancelReason;

    /** 实际就诊时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "就诊时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date visitTime;

    /** 预约时间段 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "预约开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date appointmentStartTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "预约结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date appointmentEndTime;

    /** 预约手机号 */
    @Excel(name = "预约手机号")
    private String phoneNum;

    /** 诊室号 */
    @Excel(name = "诊室号")
    private String roomNo;

    @Xss(message = "预约手机号不能包含脚本字符")
    @Size(min = 0, max = 20, message = "预约手机号长度不能超过20个字符")
    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public AppointmentRecord()
    {

    }

    public AppointmentRecord(Long id)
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

    @Xss(message = "预约单号不能包含脚本字符")
    @Size(min = 0, max = 32, message = "预约单号长度不能超过32个字符")
    public String getAppointmentNo()
    {
        return appointmentNo;
    }

    public void setAppointmentNo(String appointmentNo)
    {
        this.appointmentNo = appointmentNo;
    }


    public Long getScheduleId()
    {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId)
    {
        this.scheduleId = scheduleId;
    }


    public Long getDoctorId()
    {
        return doctorId;
    }

    public void setDoctorId(Long doctorId)
    {
        this.doctorId = doctorId;
    }

    @Size(min = 0, max = 64, message = "医生姓名长度不能超过64个字符")
    public String getDoctorName()
    {
        return doctorName;
    }

    public void setDoctorName(String doctorName)
    {
        this.doctorName = doctorName;
    }

    public Long getDepartmentId()
    {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId)
    {
        this.departmentId = departmentId;
    }

    @Size(min = 0, max = 64, message = "科室名称长度不能超过64个字符")
    public String getDepartmentName()
    {
        return departmentName;
    }

    public void setDepartmentName(String departmentName)
    {
        this.departmentName = departmentName;
    }

    @NotNull(message = "就诊人ID不能为空")
    public Long getCustomerAccountId()
    {
        return customerAccountId;
    }

    public void setCustomerAccountId(Long customerAccountId)
    {
        this.customerAccountId = customerAccountId;
    }

    @Xss(message = "就诊人姓名不能包含脚本字符")
    @NotBlank(message = "就诊人姓名不能为空")
    @Size(min = 0, max = 32, message = "就诊人姓名长度不能超过32个字符")
    public String getCustomerAccountName()
    {
        return customerAccountName;
    }

    public void setCustomerAccountName(String customerAccountName)
    {
        this.customerAccountName = customerAccountName;
    }

    @NotBlank(message = "预约状态不能为空")
    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    @NotBlank(message = "支付状态不能为空")
    public String getPaymentStatus()
    {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus)
    {
        this.paymentStatus = paymentStatus;
    }

    public BigDecimal getAppointmentFee()
    {
        return appointmentFee;
    }

    public void setAppointmentFee(BigDecimal appointmentFee)
    {
        this.appointmentFee = appointmentFee;
    }

    public Date getCancelTime()
    {
        return cancelTime;
    }

    public void setCancelTime(Date cancelTime)
    {
        this.cancelTime = cancelTime;
    }

    @Size(min = 0, max = 255, message = "取消原因长度不能超过255个字符")
    public String getCancelReason()
    {
        return cancelReason;
    }

    public void setCancelReason(String cancelReason)
    {
        this.cancelReason = cancelReason;
    }

    public Date getVisitTime()
    {
        return visitTime;
    }

    public void setVisitTime(Date visitTime)
    {
        this.visitTime = visitTime;
    }

    public Date getAppointmentStartTime()
    {
        return appointmentStartTime;
    }

    public void setAppointmentStartTime(Date appointmentStartTime)
    {
        this.appointmentStartTime = appointmentStartTime;
    }

    public Date getAppointmentEndTime()
    {
        return appointmentEndTime;
    }

    public void setAppointmentEndTime(Date appointmentEndTime)
    {
        this.appointmentEndTime = appointmentEndTime;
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

    /**
     * 是否已预约状态
     */
    public boolean isBooked()
    {
        return "BOOKED".equals(this.status);
    }

    /**
     * 是否已取消状态
     */
    public boolean isCancelled()
    {
        return "CANCELLED".equals(this.status);
    }

    /**
     * 是否已就诊状态
     */
    public boolean isVisited()
    {
        return "VISITED".equals(this.status);
    }

    /**
     * 是否爽约状态
     */
    public boolean isNoShow()
    {
        return "NO_SHOW".equals(this.status);
    }

    /**
     * 是否已支付
     */
    public boolean isPaid()
    {
        return "PAID".equals(this.paymentStatus);
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("appointmentNo", getAppointmentNo())
            .append("scheduleId", getScheduleId())
            .append("doctorId", getDoctorId())
            .append("doctorName", getDoctorName())
            .append("departmentId", getDepartmentId())
            .append("departmentName", getDepartmentName())
            .append("customerAccountId", getCustomerAccountId())
            .append("customerAccountName", getCustomerAccountName())
            .append("status", getStatus())
            .append("paymentStatus", getPaymentStatus())
            .append("appointmentFee", getAppointmentFee())
            .append("cancelTime", getCancelTime())
            .append("cancelReason", getCancelReason())
            .append("visitTime", getVisitTime())
            .append("appointmentStartTime", getAppointmentStartTime())
            .append("appointmentEndTime", getAppointmentEndTime())
            .append("phoneNum", getPhoneNum())
            .append("roomNo", getRoomNo())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}