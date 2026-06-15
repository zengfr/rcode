package com.recycle.business.service.impl;

import com.recycle.business.domain.THomeConfig;
import com.recycle.business.mapper.THomeConfigMapper;
import com.recycle.business.service.ITHomeConfigService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 首页配置Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class THomeConfigServiceImpl implements ITHomeConfigService
{
    @Autowired
    private THomeConfigMapper tHomeConfigMapper;

    /**
     * 查询首页配置
     * 
     * @param id 首页配置主键
     * @return 首页配置
     */
    @Override
    public THomeConfig selectTHomeConfigById(Long id)
    {
        return tHomeConfigMapper.selectTHomeConfigById(id);
    }

    /**
     * 查询首页配置列表
     * 
     * @param tHomeConfig 首页配置
     * @return 首页配置
     */
    @Override
    public List<THomeConfig> selectTHomeConfigList(THomeConfig tHomeConfig)
    {
        return tHomeConfigMapper.selectTHomeConfigList(tHomeConfig);
    }

    /**
     * 新增首页配置
     * 
     * @param tHomeConfig 首页配置
     * @return 结果
     */
    @Override
    public int insertTHomeConfig(THomeConfig tHomeConfig)
    {
        tHomeConfig.setCreateTime(DateUtils.getNowDate());
        return tHomeConfigMapper.insertTHomeConfig(tHomeConfig);
    }

    /**
     * 修改首页配置
     * 
     * @param tHomeConfig 首页配置
     * @return 结果
     */
    @Override
    public int updateTHomeConfig(THomeConfig tHomeConfig)
    {
        tHomeConfig.setUpdateTime(DateUtils.getNowDate());
        return tHomeConfigMapper.updateTHomeConfig(tHomeConfig);
    }

    /**
     * 批量删除首页配置
     * 
     * @param ids 需要删除的首页配置主键
     * @return 结果
     */
    @Override
    public int deleteTHomeConfigByIds(String ids)
    {
        return tHomeConfigMapper.deleteTHomeConfigByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除首页配置信息
     * 
     * @param id 首页配置主键
     * @return 结果
     */
    @Override
    public int deleteTHomeConfigById(Long id)
    {
        return tHomeConfigMapper.deleteTHomeConfigById(id);
    }
}
