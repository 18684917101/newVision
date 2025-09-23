package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Date;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.common.core.domain.entity.DoctorScheduleSlot;

/**
 * 医生排班号源表 数据层
 * 
 * @author ruoyi
 */
public interface DoctorScheduleSlotMapper
{
    /**
     * 根据条件分页查询医生排班号源列表
     * 
     * @param doctorScheduleSlot 医生排班号源信息
     * @return 医生排班号源信息集合信息
     */
    public List<DoctorScheduleSlot> selectDoctorScheduleSlotList(DoctorScheduleSlot doctorScheduleSlot);

    /**
     * 通过医生排班号源ID查询医生排班号源
     * 
     * @param id 医生排班号源ID
     * @return 医生排班号源对象信息
     */
    public DoctorScheduleSlot selectDoctorScheduleSlotById(Long id);

    /**
     * 根据医生ID查询号源列表
     * 
     * @param doctorId 医生ID
     * @return 号源信息集合
     */
    public List<DoctorScheduleSlot> selectDoctorScheduleSlotByDoctorId(Long doctorId);

    /**
     * 根据科室ID查询号源列表
     * 
     * @param departmentId 科室ID
     * @return 号源信息集合
     */
    public List<DoctorScheduleSlot> selectDoctorScheduleSlotByDeptId(Long departmentId);

    /**
     * 查询可用的号源列表（状态为OPEN且有剩余名额）
     * 
     * @param doctorScheduleSlot 查询条件
     * @return 可用号源信息集合
     */
    public List<DoctorScheduleSlot> selectAvailableSlots(DoctorScheduleSlot doctorScheduleSlot);

    /**
     * 根据时间范围查询号源列表
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 号源信息集合
     */
    public List<DoctorScheduleSlot> selectSlotsByTimeRange(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 新增医生排班号源信息
     * 
     * @param doctorScheduleSlot 医生排班号源信息
     * @return 结果
     */
    public int insertDoctorScheduleSlot(DoctorScheduleSlot doctorScheduleSlot);

    /**
     * 修改医生排班号源信息
     * 
     * @param doctorScheduleSlot 医生排班号源信息
     * @return 结果
     */
    public int updateDoctorScheduleSlot(DoctorScheduleSlot doctorScheduleSlot);

    /**
     * 通过医生排班号源ID删除医生排班号源
     * 
     * @param id 医生排班号源ID
     * @return 结果
     */
    public int deleteDoctorScheduleSlotById(Long id);

    /**
     * 批量删除医生排班号源信息
     * 
     * @param ids 需要删除的医生排班号源ID
     * @return 结果
     */
    public int deleteDoctorScheduleSlotByIds(Long[] ids);

    /**
     * 校验医生时间段是否冲突
     * 
     * @param doctorId 医生ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 结果
     */
    public DoctorScheduleSlot checkTimeConflict(@Param("doctorId") Long doctorId, @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 增加已预约数量
     * 
     * @param id 号源ID
     * @param count 增加数量
     * @return 结果
     */
    public int increaseBookedCount(@Param("id") Long id, @Param("count") Integer count);

    /**
     * 减少已预约数量
     * 
     * @param id 号源ID
     * @param count 减少数量
     * @return 结果
     */
    public int decreaseBookedCount(@Param("id") Long id, @Param("count") Integer count);

    /**
     * 更新号源状态
     * 
     * @param id 号源ID
     * @param status 状态
     * @param updateBy 更新者
     * @return 结果
     */
    public int updateSlotStatus(@Param("id") Long id, @Param("status") String status, @Param("updateBy") String updateBy);

    /**
     * 自动更新号源状态（根据已预约数量和容量）
     * 
     * @param id 号源ID
     * @return 结果
     */
    public int autoUpdateSlotStatus(Long id);
}