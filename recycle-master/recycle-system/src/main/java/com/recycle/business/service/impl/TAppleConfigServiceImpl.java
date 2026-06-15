package com.recycle.business.service.impl;

import com.recycle.business.domain.TAppleConfig;
import com.recycle.business.mapper.TAppleConfigMapper;
import com.recycle.business.service.ITAppleConfigService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 小程序配置Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TAppleConfigServiceImpl implements ITAppleConfigService 
{
    @Autowired
    private TAppleConfigMapper tAppleConfigMapper;

    /**
     * 查询小程序配置
     * 
     * @param id 小程序配置主键
     * @return 小程序配置
     */
    @Override
    public TAppleConfig selectTAppleConfigById(Long id)
    {
        return tAppleConfigMapper.selectTAppleConfigById(id);
    }

    /**
     * 查询小程序配置列表
     * 
     * @param tAppleConfig 小程序配置
     * @return 小程序配置
     */
    @Override
    public List<TAppleConfig> selectTAppleConfigList(TAppleConfig tAppleConfig)
    {
        return tAppleConfigMapper.selectTAppleConfigList(tAppleConfig);
    }

    /**
     * 新增小程序配置
     * 
     * @param tAppleConfig 小程序配置
     * @return 结果
     */
    @Override
    public int insertTAppleConfig(TAppleConfig tAppleConfig)
    {
        tAppleConfig.setCreateTime(DateUtils.getNowDate());
        return tAppleConfigMapper.insertTAppleConfig(tAppleConfig);
    }

    /**
     * 修改小程序配置
     * 
     * @param tAppleConfig 小程序配置
     * @return 结果
     */
    @Override
    public int updateTAppleConfig(TAppleConfig tAppleConfig)
    {
        tAppleConfig.setUpdateTime(DateUtils.getNowDate());
        return tAppleConfigMapper.updateTAppleConfig(tAppleConfig);
    }

    /**
     * 批量删除小程序配置
     * 
     * @param ids 需要删除的小程序配置主键
     * @return 结果
     */
    @Override
    public int deleteTAppleConfigByIds(String ids)
    {
        return tAppleConfigMapper.deleteTAppleConfigByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除小程序配置信息
     * 
     * @param id 小程序配置主键
     * @return 结果
     */
    @Override
    public int deleteTAppleConfigById(Long id)
    {
        return tAppleConfigMapper.deleteTAppleConfigById(id);
    }
}
