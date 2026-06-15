package com.recycle.business.service;

import com.recycle.business.domain.TStore;

import java.util.List;

/**
 * 门店信息Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITStoreService 
{
    /**
     * 查询门店信息
     * 
     * @param id 门店信息主键
     * @return 门店信息
     */
    public TStore selectTStoreById(Long id);

    public TStore selectTStoreByUserId(Long userId);

    public TStore selectTStoreByOpenId(String gzhOpenId);

    /**
     * 查询门店信息列表
     * 
     * @param tStore 门店信息
     * @return 门店信息集合
     */
    public List<TStore> selectTStoreList(TStore tStore);

    /**
     * 新增门店信息
     * 
     * @param tStore 门店信息
     * @return 结果
     */
    public int insertTStore(TStore tStore);

    /**
     * 修改门店信息
     * 
     * @param tStore 门店信息
     * @return 结果
     */
    public int updateTStore(TStore tStore);

    /**
     * 批量删除门店信息
     * 
     * @param ids 需要删除的门店信息主键集合
     * @return 结果
     */
    public int deleteTStoreByIds(String ids);

    /**
     * 删除门店信息信息
     * 
     * @param id 门店信息主键
     * @return 结果
     */
    public int deleteTStoreById(Long id);
}
