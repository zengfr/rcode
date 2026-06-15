package com.recycle.business.service;

import com.recycle.business.domain.TBrand;

import java.util.List;

/**
 * 品牌Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITBrandService 
{
    /**
     * 查询品牌
     * 
     * @param id 品牌主键
     * @return 品牌
     */
    public TBrand selectTBrandById(Long id);

    /**
     * 查询品牌列表
     * 
     * @param tBrand 品牌
     * @return 品牌集合
     */
    public List<TBrand> selectTBrandList(TBrand tBrand);

    /**
     * 新增品牌
     * 
     * @param tBrand 品牌
     * @return 结果
     */
    public int insertTBrand(TBrand tBrand);

    /**
     * 修改品牌
     * 
     * @param tBrand 品牌
     * @return 结果
     */
    public int updateTBrand(TBrand tBrand);

    /**
     * 批量删除品牌
     * 
     * @param ids 需要删除的品牌主键集合
     * @return 结果
     */
    public int deleteTBrandByIds(String ids);

    /**
     * 删除品牌信息
     * 
     * @param id 品牌主键
     * @return 结果
     */
    public int deleteTBrandById(Long id);
}
