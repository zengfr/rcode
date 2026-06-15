package com.recycle.business.service;

import com.recycle.business.domain.TFinanceFlow;

import java.util.List;

/**
 * 财务流水Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITFinanceFlowService 
{
    /**
     * 查询财务流水
     * 
     * @param id 财务流水主键
     * @return 财务流水
     */
    public TFinanceFlow selectTFinanceFlowById(Long id);

    /**
     * 查询财务流水列表
     * 
     * @param tFinanceFlow 财务流水
     * @return 财务流水集合
     */
    public List<TFinanceFlow> selectTFinanceFlowList(TFinanceFlow tFinanceFlow);

    /**
     * 新增财务流水
     * 
     * @param tFinanceFlow 财务流水
     * @return 结果
     */
    public int insertTFinanceFlow(TFinanceFlow tFinanceFlow);

    /**
     * 修改财务流水
     * 
     * @param tFinanceFlow 财务流水
     * @return 结果
     */
    public int updateTFinanceFlow(TFinanceFlow tFinanceFlow);

    /**
     * 批量删除财务流水
     * 
     * @param ids 需要删除的财务流水主键集合
     * @return 结果
     */
    public int deleteTFinanceFlowByIds(String ids);

    /**
     * 删除财务流水信息
     * 
     * @param id 财务流水主键
     * @return 结果
     */
    public int deleteTFinanceFlowById(Long id);
}
