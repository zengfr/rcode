package com.recycle.business.mapper;

import com.recycle.business.domain.TTransportStaff;

import java.util.List;

/**
 * 清运人员Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TTransportStaffMapper 
{
    /**
     * 查询清运人员
     * 
     * @param id 清运人员主键
     * @return 清运人员
     */
    public TTransportStaff selectTTransportStaffById(Long id);

    public TTransportStaff selectTTransportStaffByUserId(Long userId);

    /**
     * 查询清运人员列表
     * 
     * @param tTransportStaff 清运人员
     * @return 清运人员集合
     */
    public List<TTransportStaff> selectTTransportStaffList(TTransportStaff tTransportStaff);

    /**
     * 新增清运人员
     * 
     * @param tTransportStaff 清运人员
     * @return 结果
     */
    public int insertTTransportStaff(TTransportStaff tTransportStaff);

    /**
     * 修改清运人员
     * 
     * @param tTransportStaff 清运人员
     * @return 结果
     */
    public int updateTTransportStaff(TTransportStaff tTransportStaff);

    /**
     * 删除清运人员
     * 
     * @param id 清运人员主键
     * @return 结果
     */
    public int deleteTTransportStaffById(Long id);

    /**
     * 批量删除清运人员
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTTransportStaffByIds(String[] ids);
}
