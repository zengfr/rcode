package com.recycle.business.service;

import com.recycle.business.domain.THomeConfig;

import java.util.List;

/**
 * 首页配置Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITHomeConfigService 
{
    /**
     * 查询首页配置
     * 
     * @param id 首页配置主键
     * @return 首页配置
     */
    public THomeConfig selectTHomeConfigById(Long id);

    /**
     * 查询首页配置列表
     * 
     * @param tHomeConfig 首页配置
     * @return 首页配置集合
     */
    public List<THomeConfig> selectTHomeConfigList(THomeConfig tHomeConfig);

    /**
     * 新增首页配置
     * 
     * @param tHomeConfig 首页配置
     * @return 结果
     */
    public int insertTHomeConfig(THomeConfig tHomeConfig);

    /**
     * 修改首页配置
     * 
     * @param tHomeConfig 首页配置
     * @return 结果
     */
    public int updateTHomeConfig(THomeConfig tHomeConfig);

    /**
     * 批量删除首页配置
     * 
     * @param ids 需要删除的首页配置主键集合
     * @return 结果
     */
    public int deleteTHomeConfigByIds(String ids);

    /**
     * 删除首页配置信息
     * 
     * @param id 首页配置主键
     * @return 结果
     */
    public int deleteTHomeConfigById(Long id);
}
