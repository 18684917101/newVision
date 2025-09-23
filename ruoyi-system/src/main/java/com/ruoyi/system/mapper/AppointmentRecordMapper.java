package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.common.core.domain.entity.AppointmentRecord;

/**
 * 预约记录表 数据层
 * 
 * @author ruoyi
 */
public interface AppointmentRecordMapper
{
    /**
     * 根据条件分页查询预约记录列表
     * 
     * @param appointmentRecord 预约记录信息
     * @return 预约记录信息集合信息
     */
    public List<AppointmentRecord> selectAppointmentRecordList(AppointmentRecord appointmentRecord);

    /**
     * 通过预约记录ID查询预约记录
     * 
     * @param id 预约记录ID
     * @return 预约记录对象信息
     */
    public AppointmentRecord selectAppointmentRecordById(Long id);

    /**
     * 通过预约单号查询预约记录
     * 
     * @param appointmentNo 预约单号
     * @return 预约记录对象信息
     */
    public AppointmentRecord selectAppointmentRecordByNo(String appointmentNo);

    /**
     * 根据就诊人ID查询预约记录列表
     * 
     * @param customerAccountId 就诊人ID
     * @return 预约记录信息集合
     */
    public List<AppointmentRecord> selectAppointmentRecordByCustomerId(Long customerAccountId);

    /**
     * 根据就诊人ID列表查询预约记录列表
     * 
     * @param customerAccountIds 就诊人ID列表
     * @return 预约记录信息集合
     */
    public List<AppointmentRecord> selectAppointmentRecordByCustomerIds(@Param("customerAccountIds") List<Long> customerAccountIds);

    /**
     * 根据号源ID查询预约记录列表
     * 
     * @param scheduleId 号源ID
     * @return 预约记录信息集合
     */
    public List<AppointmentRecord> selectAppointmentRecordByScheduleId(Long scheduleId);

    /**
     * 根据医生ID查询预约记录列表
     * 
     * @param doctorId 医生ID
     * @return 预约记录信息集合
     */
    public List<AppointmentRecord> selectAppointmentRecordByDoctorId(Long doctorId);

    /**
     * 新增预约记录信息
     * 
     * @param appointmentRecord 预约记录信息
     * @return 结果
     */
    public int insertAppointmentRecord(AppointmentRecord appointmentRecord);

    /**
     * 修改预约记录信息
     * 
     * @param appointmentRecord 预约记录信息
     * @return 结果
     */
    public int updateAppointmentRecord(AppointmentRecord appointmentRecord);

    /**
     * 通过预约记录ID删除预约记录
     * 
     * @param id 预约记录ID
     * @return 结果
     */
    public int deleteAppointmentRecordById(Long id);

    /**
     * 批量删除预约记录信息
     * 
     * @param ids 需要删除的预约记录ID
     * @return 结果
     */
    public int deleteAppointmentRecordByIds(Long[] ids);

    /**
     * 校验就诊人在该号源是否已预约
     * 
     * @param scheduleId 号源ID
     * @param customerAccountId 就诊人ID
     * @return 结果
     */
    public AppointmentRecord checkAppointmentExists(@Param("scheduleId") Long scheduleId, @Param("customerAccountId") Long customerAccountId);

    /**
     * 生成预约单号
     * 
     * @return 预约单号
     */
    public String generateAppointmentNo();

    /**
     * 取消预约记录
     * 
     * @param id 预约记录ID
     * @param cancelReason 取消原因
     * @param updateBy 更新者
     * @return 结果
     */
    public int cancelAppointmentRecord(@Param("id") Long id, @Param("cancelReason") String cancelReason, @Param("updateBy") String updateBy);

    /**
     * 更新预约记录状态
     * 
     * @param id 预约记录ID
     * @param status 状态
     * @param updateBy 更新者
     * @return 结果
     */
    public int updateAppointmentStatus(@Param("id") Long id, @Param("status") String status, @Param("updateBy") String updateBy);

    /**
     * 更新支付状态
     * 
     * @param id 预约记录ID
     * @param paymentStatus 支付状态
     * @param updateBy 更新者
     * @return 结果
     */
    public int updatePaymentStatus(@Param("id") Long id, @Param("paymentStatus") String paymentStatus, @Param("updateBy") String updateBy);
}