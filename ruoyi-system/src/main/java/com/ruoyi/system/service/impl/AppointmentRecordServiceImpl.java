package com.ruoyi.system.service.impl;

import java.util.List;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.domain.entity.AppointmentRecord;
import com.ruoyi.common.core.domain.entity.DoctorScheduleSlot;
import com.ruoyi.system.mapper.AppointmentRecordMapper;
import com.ruoyi.system.mapper.DoctorScheduleSlotMapper;
import com.ruoyi.system.service.IAppointmentRecordService;

/**
 * 预约记录 业务层处理
 * 
 * @author ruoyi
 */
@Service
public class AppointmentRecordServiceImpl implements IAppointmentRecordService
{
    @Autowired
    private AppointmentRecordMapper appointmentRecordMapper;

    @Autowired
    private DoctorScheduleSlotMapper doctorScheduleSlotMapper;

    /**
     * 根据条件分页查询预约记录列表
     * 
     * @param appointmentRecord 预约记录信息
     * @return 预约记录信息集合信息
     */
    @Override
    public List<AppointmentRecord> selectAppointmentRecordList(AppointmentRecord appointmentRecord)
    {
        return appointmentRecordMapper.selectAppointmentRecordList(appointmentRecord);
    }

    /**
     * 通过预约记录ID查询预约记录
     * 
     * @param id 预约记录ID
     * @return 预约记录对象信息
     */
    @Override
    public AppointmentRecord selectAppointmentRecordById(Long id)
    {
        return appointmentRecordMapper.selectAppointmentRecordById(id);
    }

    /**
     * 通过预约单号查询预约记录
     * 
     * @param appointmentNo 预约单号
     * @return 预约记录对象信息
     */
    @Override
    public AppointmentRecord selectAppointmentRecordByNo(String appointmentNo)
    {
        return appointmentRecordMapper.selectAppointmentRecordByNo(appointmentNo);
    }

    /**
     * 根据就诊人ID查询预约记录列表
     * 
     * @param customerAccountId 就诊人ID
     * @return 预约记录信息集合
     */
    @Override
    public List<AppointmentRecord> selectAppointmentRecordByCustomerId(Long customerAccountId)
    {
        return appointmentRecordMapper.selectAppointmentRecordByCustomerId(customerAccountId);
    }

    /**
     * 根据就诊人ID列表查询预约记录列表
     * 
     * @param customerAccountIds 就诊人ID列表
     * @return 预约记录信息集合
     */
    @Override
    public List<AppointmentRecord> selectAppointmentRecordByCustomerIds(List<Long> customerAccountIds)
    {
        if (customerAccountIds == null || customerAccountIds.isEmpty()) 
        {
            return Collections.emptyList();
        }
        return appointmentRecordMapper.selectAppointmentRecordByCustomerIds(customerAccountIds);
    }

    /**
     * 根据号源ID查询预约记录列表
     * 
     * @param scheduleId 号源ID
     * @return 预约记录信息集合
     */
    @Override
    public List<AppointmentRecord> selectAppointmentRecordByScheduleId(Long scheduleId)
    {
        return appointmentRecordMapper.selectAppointmentRecordByScheduleId(scheduleId);
    }

    /**
     * 根据医生ID查询预约记录列表
     * 
     * @param doctorId 医生ID
     * @return 预约记录信息集合
     */
    @Override
    public List<AppointmentRecord> selectAppointmentRecordByDoctorId(Long doctorId)
    {
        return appointmentRecordMapper.selectAppointmentRecordByDoctorId(doctorId);
    }

    /**
     * 校验就诊人在该号源是否已预约
     * 
     * @param scheduleId 号源ID
     * @param customerAccountId 就诊人ID
     * @return 结果 true-已预约 false-未预约
     */
    @Override
    public boolean checkAppointmentExists(Long scheduleId, Long customerAccountId)
    {
        AppointmentRecord record = appointmentRecordMapper.checkAppointmentExists(scheduleId, customerAccountId);
        return record != null;
    }

    /**
     * 新增预约记录信息（预约挂号）
     * 
     * @param appointmentRecord 预约记录信息
     * @return 结果
     */
    @Override
    @Transactional
    public int insertAppointmentRecord(AppointmentRecord appointmentRecord)
    {
        // 校验号源是否存在且可预约
        DoctorScheduleSlot slot = doctorScheduleSlotMapper.selectDoctorScheduleSlotById(appointmentRecord.getScheduleId());
        if (slot == null)
        {
            throw new RuntimeException("号源不存在");
        }
        if (!"OPEN".equals(slot.getStatus()))
        {
            throw new RuntimeException("该号源不可预约");
        }
        if (slot.getBookedCount() >= slot.getCapacity())
        {
            throw new RuntimeException("该号源已满");
        }

        // 校验是否重复预约
        if (checkAppointmentExists(appointmentRecord.getScheduleId(), appointmentRecord.getCustomerAccountId()))
        {
            throw new RuntimeException("您已预约过该号源，请勿重复预约");
        }

        // 生成预约单号
        if (StringUtils.isEmpty(appointmentRecord.getAppointmentNo()))
        {
            appointmentRecord.setAppointmentNo(generateAppointmentNo());
        }

        // 设置预约相关信息
        appointmentRecord.setDoctorId(slot.getDoctorId());
        appointmentRecord.setDepartmentId(slot.getDepartmentId());
        appointmentRecord.setAppointmentFee(slot.getSlotFee());
        appointmentRecord.setCreateTime(DateUtils.getNowDate());

        // 插入预约记录
        int result = appointmentRecordMapper.insertAppointmentRecord(appointmentRecord);
        if (result > 0)
        {
            // 增加号源预约数量
            doctorScheduleSlotMapper.increaseBookedCount(appointmentRecord.getScheduleId(), 1);
            // 自动更新号源状态
            doctorScheduleSlotMapper.autoUpdateSlotStatus(appointmentRecord.getScheduleId());
        }
        return result;
    }

    /**
     * 修改预约记录信息
     * 
     * @param appointmentRecord 预约记录信息
     * @return 结果
     */
    @Override
    public int updateAppointmentRecord(AppointmentRecord appointmentRecord)
    {
        appointmentRecord.setUpdateTime(DateUtils.getNowDate());
        return appointmentRecordMapper.updateAppointmentRecord(appointmentRecord);
    }

    /**
     * 取消预约
     * 
     * @param id 预约记录ID
     * @param cancelReason 取消原因
     * @param updateBy 更新者
     * @return 结果
     */
    @Override
    @Transactional
    public int cancelAppointment(Long id, String cancelReason, String updateBy)
    {
        AppointmentRecord record = appointmentRecordMapper.selectAppointmentRecordById(id);
        if (record == null)
        {
            throw new RuntimeException("预约记录不存在");
        }

        if (record.isCancelled())
        {
            throw new RuntimeException("预约已取消，无需重复操作");
        }

        if (record.isVisited())
        {
            throw new RuntimeException("已就诊的预约无法取消");
        }

        // 取消预约
        int result = appointmentRecordMapper.cancelAppointmentRecord(id, cancelReason, updateBy);
        if (result > 0)
        {
            // 减少号源预约数量
            doctorScheduleSlotMapper.decreaseBookedCount(record.getScheduleId(), 1);
            // 自动更新号源状态
            doctorScheduleSlotMapper.autoUpdateSlotStatus(record.getScheduleId());
        }
        return result;
    }

    /**
     * 更新预约记录状态
     * 
     * @param id 预约记录ID
     * @param status 状态
     * @param updateBy 更新者
     * @return 结果
     */
    @Override
    public int updateAppointmentStatus(Long id, String status, String updateBy)
    {
        return appointmentRecordMapper.updateAppointmentStatus(id, status, updateBy);
    }

    /**
     * 更新支付状态
     * 
     * @param id 预约记录ID
     * @param paymentStatus 支付状态
     * @param updateBy 更新者
     * @return 结果
     */
    @Override
    public int updatePaymentStatus(Long id, String paymentStatus, String updateBy)
    {
        return appointmentRecordMapper.updatePaymentStatus(id, paymentStatus, updateBy);
    }

    /**
     * 通过预约记录ID删除预约记录
     * 
     * @param id 预约记录ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteAppointmentRecordById(Long id)
    {
        AppointmentRecord record = appointmentRecordMapper.selectAppointmentRecordById(id);
        if (record != null && record.isBooked())
        {
            // 如果是已预约状态，需要减少号源预约数量
            doctorScheduleSlotMapper.decreaseBookedCount(record.getScheduleId(), 1);
            doctorScheduleSlotMapper.autoUpdateSlotStatus(record.getScheduleId());
        }
        return appointmentRecordMapper.deleteAppointmentRecordById(id);
    }

    /**
     * 批量删除预约记录信息
     * 
     * @param ids 需要删除的预约记录ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteAppointmentRecordByIds(Long[] ids)
    {
        for (Long id : ids)
        {
            deleteAppointmentRecordById(id);
        }
        return ids.length;
    }

    /**
     * 生成预约单号
     * 
     * @return 预约单号
     */
    @Override
    public String generateAppointmentNo()
    {
        return appointmentRecordMapper.generateAppointmentNo();
    }
}