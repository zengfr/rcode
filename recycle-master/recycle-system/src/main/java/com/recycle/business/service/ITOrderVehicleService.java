package com.recycle.business.service;

import com.recycle.business.domain.TOrderVehicle;

import java.util.List;

/**
 * 电动车订单Service接口
 * 
 * @author recycle
 * @date 2026-01-12
 */
public interface ITOrderVehicleService 
{
    /**
     * 查询电动车订单
     * 
     * @param id 电动车订单主键
     * @return 电动车订单
     */
    public TOrderVehicle selectTOrderVehicleById(Long id);

    /**
     * 查询电动车订单列表
     * 
     * @param tOrderVehicle 电动车订单
     * @return 电动车订单集合
     */
    public List<TOrderVehicle> selectTOrderVehicleList(TOrderVehicle tOrderVehicle);

    /**
     * 新增电动车订单
     * 
     * @param tOrderVehicle 电动车订单
     * @return 结果
     */
    public int insertTOrderVehicle(TOrderVehicle tOrderVehicle);

    /**
     * 修改电动车订单
     * 
     * @param tOrderVehicle 电动车订单
     * @return 结果
     */
    public int updateTOrderVehicle(TOrderVehicle tOrderVehicle);

    /**
     * 批量删除电动车订单
     * 
     * @param ids 需要删除的电动车订单主键集合
     * @return 结果
     */
    public int deleteTOrderVehicleByIds(String ids);

    /**
     * 删除电动车订单信息
     * 
     * @param id 电动车订单主键
     * @return 结果
     */
    public int deleteTOrderVehicleById(Long id);
}
