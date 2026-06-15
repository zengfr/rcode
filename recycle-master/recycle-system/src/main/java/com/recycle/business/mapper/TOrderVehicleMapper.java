package com.recycle.business.mapper;

import com.recycle.business.domain.TOrderVehicle;

import java.util.List;

/**
 * 电动车订单Mapper接口
 * 
 * @author recycle
 * @date 2026-01-12
 */
public interface TOrderVehicleMapper 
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
     * 删除电动车订单
     * 
     * @param id 电动车订单主键
     * @return 结果
     */
    public int deleteTOrderVehicleById(Long id);

    /**
     * 批量删除电动车订单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTOrderVehicleByIds(String[] ids);
}
