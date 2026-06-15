package com.recycle.business.service;

import com.recycle.business.domain.TRecycleOrder;

import java.util.List;

/**
 * 回收订单Service接口
 * 
 * @author recycle
 * @date 2026-01-12
 */
public interface ITRecycleOrderService 
{
    /**
     * 查询回收订单
     * 
     * @param id 回收订单主键
     * @return 回收订单
     */
    public TRecycleOrder selectTRecycleOrderById(Long id);

    /**
     * 查询回收订单列表
     * 
     * @param tRecycleOrder 回收订单
     * @return 回收订单集合
     */
    public List<TRecycleOrder> selectTRecycleOrderList(TRecycleOrder tRecycleOrder);

    /**
     * 新增回收订单
     * 
     * @param tRecycleOrder 回收订单
     * @return 结果
     */
    public int insertTRecycleOrder(TRecycleOrder tRecycleOrder);

    /**
     * 修改回收订单
     * 
     * @param tRecycleOrder 回收订单
     * @return 结果
     */
    public int updateTRecycleOrder(TRecycleOrder tRecycleOrder);

    /**
     * 批量删除回收订单
     * 
     * @param ids 需要删除的回收订单主键集合
     * @return 结果
     */
    public int deleteTRecycleOrderByIds(String ids);

    /**
     * 删除回收订单信息
     * 
     * @param id 回收订单主键
     * @return 结果
     */
    public int deleteTRecycleOrderById(Long id);
}
