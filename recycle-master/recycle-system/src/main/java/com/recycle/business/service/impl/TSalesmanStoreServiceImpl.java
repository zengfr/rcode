package com.recycle.business.service.impl;

import com.recycle.business.domain.TSalesmanStore;
import com.recycle.business.mapper.TSalesmanStoreMapper;
import com.recycle.business.service.ITSalesmanStoreService;
import com.recycle.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务员-门店关联Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TSalesmanStoreServiceImpl implements ITSalesmanStoreService 
{
    @Autowired
    private TSalesmanStoreMapper tSalesmanStoreMapper;

    /**
     * 查询业务员-门店关联
     * 
     * @param id 业务员-门店关联主键
     * @return 业务员-门店关联
     */
    @Override
    public TSalesmanStore selectTSalesmanStoreById(Long id)
    {
        return tSalesmanStoreMapper.selectTSalesmanStoreById(id);
    }

    /**
     * 查询业务员-门店关联列表
     * 
     * @param tSalesmanStore 业务员-门店关联
     * @return 业务员-门店关联
     */
    @Override
    public List<TSalesmanStore> selectTSalesmanStoreList(TSalesmanStore tSalesmanStore)
    {
        return tSalesmanStoreMapper.selectTSalesmanStoreList(tSalesmanStore);
    }

    /**
     * 新增业务员-门店关联
     * 
     * @param tSalesmanStore 业务员-门店关联
     * @return 结果
     */
    @Override
    public int insertTSalesmanStore(TSalesmanStore tSalesmanStore)
    {
        return tSalesmanStoreMapper.insertTSalesmanStore(tSalesmanStore);
    }

    /**
     * 修改业务员-门店关联
     * 
     * @param tSalesmanStore 业务员-门店关联
     * @return 结果
     */
    @Override
    public int updateTSalesmanStore(TSalesmanStore tSalesmanStore)
    {
        return tSalesmanStoreMapper.updateTSalesmanStore(tSalesmanStore);
    }

    /**
     * 批量删除业务员-门店关联
     * 
     * @param ids 需要删除的业务员-门店关联主键
     * @return 结果
     */
    @Override
    public int deleteTSalesmanStoreByIds(String ids)
    {
        return tSalesmanStoreMapper.deleteTSalesmanStoreByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除业务员-门店关联信息
     * 
     * @param id 业务员-门店关联主键
     * @return 结果
     */
    @Override
    public int deleteTSalesmanStoreById(Long id)
    {
        return tSalesmanStoreMapper.deleteTSalesmanStoreById(id);
    }
}
