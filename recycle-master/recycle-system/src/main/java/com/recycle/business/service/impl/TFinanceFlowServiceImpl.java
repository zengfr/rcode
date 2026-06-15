package com.recycle.business.service.impl;

import com.recycle.business.domain.TFinanceFlow;
import com.recycle.business.mapper.TFinanceFlowMapper;
import com.recycle.business.service.ITFinanceFlowService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 财务流水Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TFinanceFlowServiceImpl implements ITFinanceFlowService 
{
    @Autowired
    private TFinanceFlowMapper tFinanceFlowMapper;

    /**
     * 查询财务流水
     * 
     * @param id 财务流水主键
     * @return 财务流水
     */
    @Override
    public TFinanceFlow selectTFinanceFlowById(Long id)
    {
        return tFinanceFlowMapper.selectTFinanceFlowById(id);
    }

    /**
     * 查询财务流水列表
     * 
     * @param tFinanceFlow 财务流水
     * @return 财务流水
     */
    @Override
    public List<TFinanceFlow> selectTFinanceFlowList(TFinanceFlow tFinanceFlow)
    {
        return tFinanceFlowMapper.selectTFinanceFlowList(tFinanceFlow);
    }

    /**
     * 新增财务流水
     * 
     * @param tFinanceFlow 财务流水
     * @return 结果
     */
    @Override
    public int insertTFinanceFlow(TFinanceFlow tFinanceFlow)
    {
        tFinanceFlow.setCreateTime(DateUtils.getNowDate());
        return tFinanceFlowMapper.insertTFinanceFlow(tFinanceFlow);
    }

    /**
     * 修改财务流水
     * 
     * @param tFinanceFlow 财务流水
     * @return 结果
     */
    @Override
    public int updateTFinanceFlow(TFinanceFlow tFinanceFlow)
    {
        return tFinanceFlowMapper.updateTFinanceFlow(tFinanceFlow);
    }

    /**
     * 批量删除财务流水
     * 
     * @param ids 需要删除的财务流水主键
     * @return 结果
     */
    @Override
    public int deleteTFinanceFlowByIds(String ids)
    {
        return tFinanceFlowMapper.deleteTFinanceFlowByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除财务流水信息
     * 
     * @param id 财务流水主键
     * @return 结果
     */
    @Override
    public int deleteTFinanceFlowById(Long id)
    {
        return tFinanceFlowMapper.deleteTFinanceFlowById(id);
    }
}
