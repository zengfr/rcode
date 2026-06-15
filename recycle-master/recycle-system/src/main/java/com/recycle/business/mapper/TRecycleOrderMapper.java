package com.recycle.business.mapper;

import com.recycle.business.domain.TRecycleOrder;

import java.util.List;

/**
 * 回收订单Mapper接口
 * 
 * @author recycle
 * @date 2026-01-12
 */
public interface TRecycleOrderMapper 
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
     * 删除回收订单
     * 
     * @param id 回收订单主键
     * @return 结果
     */
    public int deleteTRecycleOrderById(Long id);

    /**
     * 批量删除回收订单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTRecycleOrderByIds(String[] ids);
}
