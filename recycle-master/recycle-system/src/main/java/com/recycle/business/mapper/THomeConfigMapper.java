package com.recycle.business.mapper;

import com.recycle.business.domain.THomeConfig;
import java.util.List;

/**
 * 首页配置Mapper接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface THomeConfigMapper 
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
     * 删除首页配置
     * 
     * @param id 首页配置主键
     * @return 结果
     */
    public int deleteTHomeConfigById(Long id);

    /**
     * 批量删除首页配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTHomeConfigByIds(String[] ids);
}
