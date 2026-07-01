package com.recycle.business.service;

import com.recycle.business.domain.TTransportStaff;

import java.util.List;

/**
 * 清运人员Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITTransportStaffService 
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
     * 批量删除清运人员
     * 
     * @param ids 需要删除的清运人员主键集合
     * @return 结果
     */
    public int deleteTTransportStaffByIds(String ids);

    /**
     * 删除清运人员信息
     * 
     * @param id 清运人员主键
     * @return 结果
     */
    public int deleteTTransportStaffById(Long id);
}
