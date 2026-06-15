package com.recycle.business.service;

import com.recycle.business.domain.TAppleConfig;

import java.util.List;

/**
 * 小程序配置Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITAppleConfigService 
{
    /**
     * 查询小程序配置
     * 
     * @param id 小程序配置主键
     * @return 小程序配置
     */
    public TAppleConfig selectTAppleConfigById(Long id);

    /**
     * 查询小程序配置列表
     * 
     * @param tAppleConfig 小程序配置
     * @return 小程序配置集合
     */
    public List<TAppleConfig> selectTAppleConfigList(TAppleConfig tAppleConfig);

    /**
     * 新增小程序配置
     * 
     * @param tAppleConfig 小程序配置
     * @return 结果
     */
    public int insertTAppleConfig(TAppleConfig tAppleConfig);

    /**
     * 修改小程序配置
     * 
     * @param tAppleConfig 小程序配置
     * @return 结果
     */
    public int updateTAppleConfig(TAppleConfig tAppleConfig);

    /**
     * 批量删除小程序配置
     * 
     * @param ids 需要删除的小程序配置主键集合
     * @return 结果
     */
    public int deleteTAppleConfigByIds(String ids);

    /**
     * 删除小程序配置信息
     * 
     * @param id 小程序配置主键
     * @return 结果
     */
    public int deleteTAppleConfigById(Long id);
}
