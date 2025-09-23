package com.ruoyi.system.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.core.domain.entity.DoctorScheduleSlot;
import com.ruoyi.system.mapper.DoctorScheduleSlotMapper;
import com.ruoyi.system.service.IDoctorScheduleSlotService;

/**
 * 医生排班号源 业务层处理
 * 
 * @author ruoyi
 */
@Service
public class DoctorScheduleSlotServiceImpl implements IDoctorScheduleSlotService
{
    @Autowired
    private DoctorScheduleSlotMapper doctorScheduleSlotMapper;

    /**
     * 根据条件分页查询医生排班号源列表
     * 
     * @param doctorScheduleSlot 医生排班号源信息
     * @return 医生排班号源信息集合信息
     */
    @Override
    public List<DoctorScheduleSlot> selectDoctorScheduleSlotList(DoctorScheduleSlot doctorScheduleSlot)
    {
        return doctorScheduleSlotMapper.selectDoctorScheduleSlotList(doctorScheduleSlot);
    }

    /**
     * 通过医生排班号源ID查询医生排班号源
     * 
     * @param id 医生排班号源ID
     * @return 医生排班号源对象信息
     */
    @Override
    public DoctorScheduleSlot selectDoctorScheduleSlotById(Long id)
    {
        return doctorScheduleSlotMapper.selectDoctorScheduleSlotById(id);
    }

    /**
     * 根据医生ID查询号源列表
     * 
     * @param doctorId 医生ID
     * @return 号源信息集合
     */
    @Override
    public List<DoctorScheduleSlot> selectDoctorScheduleSlotByDoctorId(Long doctorId)
    {
        return doctorScheduleSlotMapper.selectDoctorScheduleSlotByDoctorId(doctorId);
    }

    /**
     * 根据科室ID查询号源列表
     * 
     * @param departmentId 科室ID
     * @return 号源信息集合
     */
    @Override
    public List<DoctorScheduleSlot> selectDoctorScheduleSlotByDeptId(Long departmentId)
    {
        return doctorScheduleSlotMapper.selectDoctorScheduleSlotByDeptId(departmentId);
    }

    /**
     * 查询可用的号源列表（状态为OPEN且有剩余名额）
     * 
     * @param doctorScheduleSlot 查询条件
     * @return 可用号源信息集合
     */
    @Override
    public List<DoctorScheduleSlot> selectAvailableSlots(DoctorScheduleSlot doctorScheduleSlot)
    {
        return doctorScheduleSlotMapper.selectAvailableSlots(doctorScheduleSlot);
    }

    /**
     * 根据时间范围查询号源列表
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 号源信息集合
     */
    @Override
    public List<DoctorScheduleSlot> selectSlotsByTimeRange(Date startTime, Date endTime)
    {
        return doctorScheduleSlotMapper.selectSlotsByTimeRange(startTime, endTime);
    }

    /**
     * 校验医生时间段是否冲突
     * 
     * @param doctorId 医生ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 结果 true-有冲突 false-无冲突
     */
    @Override
    public boolean checkTimeConflict(Long doctorId, Date startTime, Date endTime)
    {
        DoctorScheduleSlot conflictSlot = doctorScheduleSlotMapper.checkTimeConflict(doctorId, startTime, endTime);
        return conflictSlot != null;
    }

    /**
     * 新增医生排班号源信息
     * 
     * @param doctorScheduleSlot 医生排班号源信息
     * @return 结果
     */
    @Override
    public int insertDoctorScheduleSlot(DoctorScheduleSlot doctorScheduleSlot)
    {
        // 校验时间冲突
        if (checkTimeConflict(doctorScheduleSlot.getDoctorId(), 
                            doctorScheduleSlot.getStartTime(), 
                            doctorScheduleSlot.getEndTime()))
        {
            throw new RuntimeException("该医生在此时间段已有排班，请检查时间冲突");
        }

        // 设置默认值
        if (doctorScheduleSlot.getBookedCount() == null)
        {
            doctorScheduleSlot.setBookedCount(0);
        }
        if (doctorScheduleSlot.getStatus() == null)
        {
            doctorScheduleSlot.setStatus("OPEN");
        }

        doctorScheduleSlot.setCreateTime(DateUtils.getNowDate());
        return doctorScheduleSlotMapper.insertDoctorScheduleSlot(doctorScheduleSlot);
    }

    /**
     * 修改医生排班号源信息
     * 
     * @param doctorScheduleSlot 医生排班号源信息
     * @return 结果
     */
    @Override
    public int updateDoctorScheduleSlot(DoctorScheduleSlot doctorScheduleSlot)
    {
        // 如果修改了时间，需要校验时间冲突
        if (doctorScheduleSlot.getStartTime() != null && doctorScheduleSlot.getEndTime() != null)
        {
            DoctorScheduleSlot existingSlot = doctorScheduleSlotMapper.selectDoctorScheduleSlotById(doctorScheduleSlot.getId());
            if (existingSlot != null && 
                (!existingSlot.getStartTime().equals(doctorScheduleSlot.getStartTime()) ||
                 !existingSlot.getEndTime().equals(doctorScheduleSlot.getEndTime())))
            {
                if (checkTimeConflict(doctorScheduleSlot.getDoctorId(), 
                                    doctorScheduleSlot.getStartTime(), 
                                    doctorScheduleSlot.getEndTime()))
                {
                    throw new RuntimeException("该医生在此时间段已有排班，请检查时间冲突");
                }
            }
        }

        doctorScheduleSlot.setUpdateTime(DateUtils.getNowDate());
        return doctorScheduleSlotMapper.updateDoctorScheduleSlot(doctorScheduleSlot);
    }

    /**
     * 增加已预约数量
     * 
     * @param id 号源ID
     * @param count 增加数量
     * @return 结果
     */
    @Override
    public int increaseBookedCount(Long id, Integer count)
    {
        return doctorScheduleSlotMapper.increaseBookedCount(id, count);
    }

    /**
     * 减少已预约数量
     * 
     * @param id 号源ID
     * @param count 减少数量
     * @return 结果
     */
    @Override
    public int decreaseBookedCount(Long id, Integer count)
    {
        return doctorScheduleSlotMapper.decreaseBookedCount(id, count);
    }

    /**
     * 更新号源状态
     * 
     * @param id 号源ID
     * @param status 状态
     * @param updateBy 更新者
     * @return 结果
     */
    @Override
    public int updateSlotStatus(Long id, String status, String updateBy)
    {
        return doctorScheduleSlotMapper.updateSlotStatus(id, status, updateBy);
    }

    /**
     * 自动更新号源状态（根据已预约数量和容量）
     * 
     * @param id 号源ID
     * @return 结果
     */
    @Override
    public int autoUpdateSlotStatus(Long id)
    {
        return doctorScheduleSlotMapper.autoUpdateSlotStatus(id);
    }

    /**
     * 通过医生排班号源ID删除医生排班号源
     * 
     * @param id 医生排班号源ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteDoctorScheduleSlotById(Long id)
    {
        // 检查是否有预约记录
        DoctorScheduleSlot slot = doctorScheduleSlotMapper.selectDoctorScheduleSlotById(id);
        if (slot != null && slot.getBookedCount() > 0)
        {
            throw new RuntimeException("该号源已有预约记录，无法删除");
        }
        return doctorScheduleSlotMapper.deleteDoctorScheduleSlotById(id);
    }

    /**
     * 批量删除医生排班号源信息
     * 
     * @param ids 需要删除的医生排班号源ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteDoctorScheduleSlotByIds(Long[] ids)
    {
        for (Long id : ids)
        {
            deleteDoctorScheduleSlotById(id);
        }
        return ids.length;
    }
}