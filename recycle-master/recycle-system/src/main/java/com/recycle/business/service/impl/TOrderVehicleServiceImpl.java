package com.recycle.business.service.impl;

import com.recycle.business.domain.TOrderVehicle;
import com.recycle.business.mapper.TOrderVehicleMapper;
import com.recycle.business.service.ITOrderVehicleService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 电动车订单Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-12
 */
@Service
public class TOrderVehicleServiceImpl implements ITOrderVehicleService 
{
    @Autowired
    private TOrderVehicleMapper tOrderVehicleMapper;

    /**
     * 查询电动车订单
     * 
     * @param id 电动车订单主键
     * @return 电动车订单
     */
    @Override
    public TOrderVehicle selectTOrderVehicleById(Long id)
    {
        return tOrderVehicleMapper.selectTOrderVehicleById(id);
    }

    /**
     * 查询电动车订单列表
     * 
     * @param tOrderVehicle 电动车订单
     * @return 电动车订单
     */
    @Override
    public List<TOrderVehicle> selectTOrderVehicleList(TOrderVehicle tOrderVehicle)
    {
        return tOrderVehicleMapper.selectTOrderVehicleList(tOrderVehicle);
    }

    /**
     * 新增电动车订单
     * 
     * @param tOrderVehicle 电动车订单
     * @return 结果
     */
    @Override
    public int insertTOrderVehicle(TOrderVehicle tOrderVehicle)
    {
        tOrderVehicle.setCreateTime(DateUtils.getNowDate());
        return tOrderVehicleMapper.insertTOrderVehicle(tOrderVehicle);
    }

    /**
     * 修改电动车订单
     * 
     * @param tOrderVehicle 电动车订单
     * @return 结果
     */
    @Override
    public int updateTOrderVehicle(TOrderVehicle tOrderVehicle)
    {
        return tOrderVehicleMapper.updateTOrderVehicle(tOrderVehicle);
    }

    /**
     * 批量删除电动车订单
     * 
     * @param ids 需要删除的电动车订单主键
     * @return 结果
     */
    @Override
    public int deleteTOrderVehicleByIds(String ids)
    {
        return tOrderVehicleMapper.deleteTOrderVehicleByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除电动车订单信息
     * 
     * @param id 电动车订单主键
     * @return 结果
     */
    @Override
    public int deleteTOrderVehicleById(Long id)
    {
        return tOrderVehicleMapper.deleteTOrderVehicleById(id);
    }
}
