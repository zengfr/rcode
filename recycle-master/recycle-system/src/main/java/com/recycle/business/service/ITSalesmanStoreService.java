package com.recycle.business.service;

import com.recycle.business.domain.TSalesmanStore;

import java.util.List;

/**
 * 业务员-门店关联Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITSalesmanStoreService 
{
    /**
     * 查询业务员-门店关联
     * 
     * @param id 业务员-门店关联主键
     * @return 业务员-门店关联
     */
    public TSalesmanStore selectTSalesmanStoreById(Long id);

    /**
     * 查询业务员-门店关联列表
     * 
     * @param tSalesmanStore 业务员-门店关联
     * @return 业务员-门店关联集合
     */
    public List<TSalesmanStore> selectTSalesmanStoreList(TSalesmanStore tSalesmanStore);

    /**
     * 新增业务员-门店关联
     * 
     * @param tSalesmanStore 业务员-门店关联
     * @return 结果
     */
    public int insertTSalesmanStore(TSalesmanStore tSalesmanStore);

    /**
     * 修改业务员-门店关联
     * 
     * @param tSalesmanStore 业务员-门店关联
     * @return 结果
     */
    public int updateTSalesmanStore(TSalesmanStore tSalesmanStore);

    /**
     * 批量删除业务员-门店关联
     * 
     * @param ids 需要删除的业务员-门店关联主键集合
     * @return 结果
     */
    public int deleteTSalesmanStoreByIds(String ids);

    /**
     * 删除业务员-门店关联信息
     * 
     * @param id 业务员-门店关联主键
     * @return 结果
     */
    public int deleteTSalesmanStoreById(Long id);
}
