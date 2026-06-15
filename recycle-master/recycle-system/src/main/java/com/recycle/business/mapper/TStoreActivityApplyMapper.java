package com.recycle.business.mapper;

import com.recycle.business.domain.TStoreActivityApply;

import java.util.List;

/**
 * 商家报名Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TStoreActivityApplyMapper 
{
    /**
     * 查询商家报名
     * 
     * @param id 商家报名主键
     * @return 商家报名
     */
    public TStoreActivityApply selectTStoreActivityApplyById(Long id);

    /**
     * 查询商家报名列表
     * 
     * @param tStoreActivityApply 商家报名
     * @return 商家报名集合
     */
    public List<TStoreActivityApply> selectTStoreActivityApplyList(TStoreActivityApply tStoreActivityApply);

    /**
     * 新增商家报名
     * 
     * @param tStoreActivityApply 商家报名
     * @return 结果
     */
    public int insertTStoreActivityApply(TStoreActivityApply tStoreActivityApply);

    /**
     * 修改商家报名
     * 
     * @param tStoreActivityApply 商家报名
     * @return 结果
     */
    public int updateTStoreActivityApply(TStoreActivityApply tStoreActivityApply);

    /**
     * 删除商家报名
     * 
     * @param id 商家报名主键
     * @return 结果
     */
    public int deleteTStoreActivityApplyById(Long id);

    /**
     * 批量删除商家报名
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTStoreActivityApplyByIds(String[] ids);
}
