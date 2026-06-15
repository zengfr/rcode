package com.recycle.business.service;

import com.recycle.business.domain.TRecycleBin;

import java.util.List;

/**
 * 回收箱体Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITRecycleBinService 
{
    /**
     * 查询回收箱体
     * 
     * @param id 回收箱体主键
     * @return 回收箱体
     */
    public TRecycleBin selectTRecycleBinById(Long id);

    /**
     * 查询回收箱体列表
     * 
     * @param tRecycleBin 回收箱体
     * @return 回收箱体集合
     */
    public List<TRecycleBin> selectTRecycleBinList(TRecycleBin tRecycleBin);

    /**
     * 新增回收箱体
     * 
     * @param tRecycleBin 回收箱体
     * @return 结果
     */
    public int insertTRecycleBin(TRecycleBin tRecycleBin);

    /**
     * 修改回收箱体
     * 
     * @param tRecycleBin 回收箱体
     * @return 结果
     */
    public int updateTRecycleBin(TRecycleBin tRecycleBin);

    /**
     * 批量删除回收箱体
     * 
     * @param ids 需要删除的回收箱体主键集合
     * @return 结果
     */
    public int deleteTRecycleBinByIds(String ids);

    /**
     * 删除回收箱体信息
     * 
     * @param id 回收箱体主键
     * @return 结果
     */
    public int deleteTRecycleBinById(Long id);
}
