package com.recycle.business.service;

import com.recycle.business.domain.TSalesman;

import java.util.List;

/**
 * 业务员Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITSalesmanService 
{
    /**
     * 查询业务员
     * 
     * @param id 业务员主键
     * @return 业务员
     */
    public TSalesman selectTSalesmanById(Long id);

    public TSalesman selectTSalesmanByUserId(Long userId);

    /**
     * 查询业务员列表
     * 
     * @param tSalesman 业务员
     * @return 业务员集合
     */
    public List<TSalesman> selectTSalesmanList(TSalesman tSalesman);

    /**
     * 新增业务员
     * 
     * @param tSalesman 业务员
     * @return 结果
     */
    public int insertTSalesman(TSalesman tSalesman);

    /**
     * 修改业务员
     * 
     * @param tSalesman 业务员
     * @return 结果
     */
    public int updateTSalesman(TSalesman tSalesman);

    /**
     * 批量删除业务员
     * 
     * @param ids 需要删除的业务员主键集合
     * @return 结果
     */
    public int deleteTSalesmanByIds(String ids);

    /**
     * 删除业务员信息
     * 
     * @param id 业务员主键
     * @return 结果
     */
    public int deleteTSalesmanById(Long id);
}
