package com.recycle.business.service.impl;

import com.recycle.business.domain.TRecycler;
import com.recycle.business.mapper.TRecyclerMapper;
import com.recycle.business.service.ITRecyclerService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 回收员Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TRecyclerServiceImpl implements ITRecyclerService 
{
    @Autowired
    private TRecyclerMapper tRecyclerMapper;

    /**
     * 查询回收员
     * 
     * @param id 回收员主键
     * @return 回收员
     */
    @Override
    public TRecycler selectTRecyclerById(Long id)
    {
        return tRecyclerMapper.selectTRecyclerById(id);
    }

    @Override
    public TRecycler selectTRecyclerByUserId(Long userId)
    {
        return tRecyclerMapper.selectTRecyclerByUserId(userId);
    }

    /**
     * 查询回收员列表
     * 
     * @param tRecycler 回收员
     * @return 回收员
     */
    @Override
    public List<TRecycler> selectTRecyclerList(TRecycler tRecycler)
    {
        return tRecyclerMapper.selectTRecyclerList(tRecycler);
    }

    /**
     * 新增回收员
     * 
     * @param tRecycler 回收员
     * @return 结果
     */
    @Override
    public int insertTRecycler(TRecycler tRecycler)
    {
        tRecycler.setCreateTime(DateUtils.getNowDate());
        return tRecyclerMapper.insertTRecycler(tRecycler);
    }

    /**
     * 修改回收员
     * 
     * @param tRecycler 回收员
     * @return 结果
     */
    @Override
    public int updateTRecycler(TRecycler tRecycler)
    {
        return tRecyclerMapper.updateTRecycler(tRecycler);
    }

    /**
     * 批量删除回收员
     * 
     * @param ids 需要删除的回收员主键
     * @return 结果
     */
    @Override
    public int deleteTRecyclerByIds(String ids)
    {
        return tRecyclerMapper.deleteTRecyclerByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除回收员信息
     * 
     * @param id 回收员主键
     * @return 结果
     */
    @Override
    public int deleteTRecyclerById(Long id)
    {
        return tRecyclerMapper.deleteTRecyclerById(id);
    }
}
