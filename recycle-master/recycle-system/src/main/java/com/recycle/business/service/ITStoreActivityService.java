package com.recycle.business.service;

import com.recycle.business.domain.TStoreActivity;

import java.util.List;

/**
 * 商家活动Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITStoreActivityService 
{
    /**
     * 查询商家活动
     * 
     * @param id 商家活动主键
     * @return 商家活动
     */
    public TStoreActivity selectTStoreActivityById(Long id);

    /**
     * 查询商家活动列表
     * 
     * @param tStoreActivity 商家活动
     * @return 商家活动集合
     */
    public List<TStoreActivity> selectTStoreActivityList(TStoreActivity tStoreActivity);

    /**
     * 新增商家活动
     * 
     * @param tStoreActivity 商家活动
     * @return 结果
     */
    public int insertTStoreActivity(TStoreActivity tStoreActivity);

    /**
     * 修改商家活动
     * 
     * @param tStoreActivity 商家活动
     * @return 结果
     */
    public int updateTStoreActivity(TStoreActivity tStoreActivity);

    /**
     * 批量删除商家活动
     * 
     * @param ids 需要删除的商家活动主键集合
     * @return 结果
     */
    public int deleteTStoreActivityByIds(String ids);

    /**
     * 删除商家活动信息
     * 
     * @param id 商家活动主键
     * @return 结果
     */
    public int deleteTStoreActivityById(Long id);
}
