package com.recycle.business.service.impl;

import com.recycle.business.domain.TRecycleOrder;
import com.recycle.business.mapper.TRecycleOrderMapper;
import com.recycle.business.service.ITRecycleOrderService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 回收订单Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-12
 */
@Service
public class TRecycleOrderServiceImpl implements ITRecycleOrderService 
{
    @Autowired
    private TRecycleOrderMapper tRecycleOrderMapper;

    /**
     * 查询回收订单
     * 
     * @param id 回收订单主键
     * @return 回收订单
     */
    @Override
    public TRecycleOrder selectTRecycleOrderById(Long id)
    {
        return tRecycleOrderMapper.selectTRecycleOrderById(id);
    }

    /**
     * 查询回收订单列表
     * 
     * @param tRecycleOrder 回收订单
     * @return 回收订单
     */
    @Override
    public List<TRecycleOrder> selectTRecycleOrderList(TRecycleOrder tRecycleOrder)
    {
        return tRecycleOrderMapper.selectTRecycleOrderList(tRecycleOrder);
    }

    /**
     * 新增回收订单
     * 
     * @param tRecycleOrder 回收订单
     * @return 结果
     */
    @Override
    public int insertTRecycleOrder(TRecycleOrder tRecycleOrder)
    {
        tRecycleOrder.setCreateTime(DateUtils.getNowDate());
        return tRecycleOrderMapper.insertTRecycleOrder(tRecycleOrder);
    }

    /**
     * 修改回收订单
     * 
     * @param tRecycleOrder 回收订单
     * @return 结果
     */
    @Override
    public int updateTRecycleOrder(TRecycleOrder tRecycleOrder)
    {
        return tRecycleOrderMapper.updateTRecycleOrder(tRecycleOrder);
    }

    /**
     * 批量删除回收订单
     * 
     * @param ids 需要删除的回收订单主键
     * @return 结果
     */
    @Override
    public int deleteTRecycleOrderByIds(String ids)
    {
        return tRecycleOrderMapper.deleteTRecycleOrderByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除回收订单信息
     * 
     * @param id 回收订单主键
     * @return 结果
     */
    @Override
    public int deleteTRecycleOrderById(Long id)
    {
        return tRecycleOrderMapper.deleteTRecycleOrderById(id);
    }
}
