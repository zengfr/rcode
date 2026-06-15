package com.recycle.business.mapper;

import com.recycle.business.domain.TAppleConfig;

import java.util.List;

/**
 * 小程序配置Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TAppleConfigMapper 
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
     * 删除小程序配置
     * 
     * @param id 小程序配置主键
     * @return 结果
     */
    public int deleteTAppleConfigById(Long id);

    /**
     * 批量删除小程序配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTAppleConfigByIds(String[] ids);
}
