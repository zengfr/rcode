package com.recycle.business.mapper;

import com.recycle.business.domain.TSalesmanStore;

import java.util.List;

/**
 * 业务员-门店关联Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TSalesmanStoreMapper 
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
     * 删除业务员-门店关联
     * 
     * @param id 业务员-门店关联主键
     * @return 结果
     */
    public int deleteTSalesmanStoreById(Long id);

    /**
     * 批量删除业务员-门店关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTSalesmanStoreByIds(String[] ids);
}
