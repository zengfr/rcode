package com.recycle.business.service.impl;

import com.recycle.business.domain.TStore;
import com.recycle.business.mapper.TStoreMapper;
import com.recycle.business.service.ITStoreService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 门店信息Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TStoreServiceImpl implements ITStoreService 
{
    @Autowired
    private TStoreMapper tStoreMapper;

    /**
     * 查询门店信息
     * 
     * @param id 门店信息主键
     * @return 门店信息
     */
    @Override
    public TStore selectTStoreById(Long id)
    {
        return tStoreMapper.selectTStoreById(id);
    }

    @Override
    public TStore selectTStoreByUserId(Long userId)
    {
        return tStoreMapper.selectTStoreByUserId(userId);
    }

    @Override
    public TStore selectTStoreByOpenId(String gzhOpenId)
    {
        return tStoreMapper.selectTStoreByOpenId(gzhOpenId);
    }

    /**
     * 查询门店信息列表
     * 
     * @param tStore 门店信息
     * @return 门店信息
     */
    @Override
    public List<TStore> selectTStoreList(TStore tStore)
    {
        return tStoreMapper.selectTStoreList(tStore);
    }

    /**
     * 新增门店信息
     * 
     * @param tStore 门店信息
     * @return 结果
     */
    @Override
    public int insertTStore(TStore tStore)
    {
        tStore.setCreateTime(DateUtils.getNowDate());
        return tStoreMapper.insertTStore(tStore);
    }

    /**
     * 修改门店信息
     * 
     * @param tStore 门店信息
     * @return 结果
     */
    @Override
    public int updateTStore(TStore tStore)
    {
        return tStoreMapper.updateTStore(tStore);
    }

    /**
     * 批量删除门店信息
     * 
     * @param ids 需要删除的门店信息主键
     * @return 结果
     */
    @Override
    public int deleteTStoreByIds(String ids)
    {
        return tStoreMapper.deleteTStoreByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除门店信息信息
     * 
     * @param id 门店信息主键
     * @return 结果
     */
    @Override
    public int deleteTStoreById(Long id)
    {
        return tStoreMapper.deleteTStoreById(id);
    }
}
