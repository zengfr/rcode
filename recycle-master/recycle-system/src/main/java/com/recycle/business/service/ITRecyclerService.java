package com.recycle.business.service;

import com.recycle.business.domain.TRecycler;

import java.util.List;

/**
 * 回收员Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITRecyclerService 
{
    /**
     * 查询回收员
     * 
     * @param id 回收员主键
     * @return 回收员
     */
    public TRecycler selectTRecyclerById(Long id);

    public TRecycler selectTRecyclerByUserId(Long userId);

    /**
     * 查询回收员列表
     * 
     * @param tRecycler 回收员
     * @return 回收员集合
     */
    public List<TRecycler> selectTRecyclerList(TRecycler tRecycler);

    /**
     * 新增回收员
     * 
     * @param tRecycler 回收员
     * @return 结果
     */
    public int insertTRecycler(TRecycler tRecycler);

    /**
     * 修改回收员
     * 
     * @param tRecycler 回收员
     * @return 结果
     */
    public int updateTRecycler(TRecycler tRecycler);

    /**
     * 批量删除回收员
     * 
     * @param ids 需要删除的回收员主键集合
     * @return 结果
     */
    public int deleteTRecyclerByIds(String ids);

    /**
     * 删除回收员信息
     * 
     * @param id 回收员主键
     * @return 结果
     */
    public int deleteTRecyclerById(Long id);
}
