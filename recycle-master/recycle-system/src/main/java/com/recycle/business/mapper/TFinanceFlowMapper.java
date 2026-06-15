package com.recycle.business.mapper;

import com.recycle.business.domain.TFinanceFlow;

import java.util.List;

/**
 * 财务流水Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TFinanceFlowMapper 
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
     * 删除财务流水
     * 
     * @param id 财务流水主键
     * @return 结果
     */
    public int deleteTFinanceFlowById(Long id);

    /**
     * 批量删除财务流水
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTFinanceFlowByIds(String[] ids);
}
