package com.recycle.business.service.impl;

import com.recycle.business.domain.TTransportStaff;
import com.recycle.business.mapper.TTransportStaffMapper;
import com.recycle.business.service.ITTransportStaffService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 清运人员Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TTransportStaffServiceImpl implements ITTransportStaffService 
{
    @Autowired
    private TTransportStaffMapper tTransportStaffMapper;

    /**
     * 查询清运人员
     * 
     * @param id 清运人员主键
     * @return 清运人员
     */
    @Override
    public TTransportStaff selectTTransportStaffById(Long id)
    {
        return tTransportStaffMapper.selectTTransportStaffById(id);
    }

    @Override
    public TTransportStaff selectTTransportStaffByUserId(Long userId)
    {
        return tTransportStaffMapper.selectTTransportStaffByUserId(userId);
    }

    /**
     * 查询清运人员列表
     * 
     * @param tTransportStaff 清运人员
     * @return 清运人员
     */
    @Override
    public List<TTransportStaff> selectTTransportStaffList(TTransportStaff tTransportStaff)
    {
        return tTransportStaffMapper.selectTTransportStaffList(tTransportStaff);
    }

    /**
     * 新增清运人员
     * 
     * @param tTransportStaff 清运人员
     * @return 结果
     */
    @Override
    public int insertTTransportStaff(TTransportStaff tTransportStaff)
    {
        tTransportStaff.setCreateTime(DateUtils.getNowDate());
        return tTransportStaffMapper.insertTTransportStaff(tTransportStaff);
    }

    /**
     * 修改清运人员
     * 
     * @param tTransportStaff 清运人员
     * @return 结果
     */
    @Override
    public int updateTTransportStaff(TTransportStaff tTransportStaff)
    {
        return tTransportStaffMapper.updateTTransportStaff(tTransportStaff);
    }

    /**
     * 批量删除清运人员
     * 
     * @param ids 需要删除的清运人员主键
     * @return 结果
     */
    @Override
    public int deleteTTransportStaffByIds(String ids)
    {
        return tTransportStaffMapper.deleteTTransportStaffByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除清运人员信息
     * 
     * @param id 清运人员主键
     * @return 结果
     */
    @Override
    public int deleteTTransportStaffById(Long id)
    {
        return tTransportStaffMapper.deleteTTransportStaffById(id);
    }
}
