package com.recycle.business.service.impl;

import com.recycle.business.domain.TStoreActivityApply;
import com.recycle.business.mapper.TStoreActivityApplyMapper;
import com.recycle.business.service.ITStoreActivityApplyService;
import com.recycle.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商家报名Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TStoreActivityApplyServiceImpl implements ITStoreActivityApplyService 
{
    @Autowired
    private TStoreActivityApplyMapper tStoreActivityApplyMapper;

    /**
     * 查询商家报名
     * 
     * @param id 商家报名主键
     * @return 商家报名
     */
    @Override
    public TStoreActivityApply selectTStoreActivityApplyById(Long id)
    {
        return tStoreActivityApplyMapper.selectTStoreActivityApplyById(id);
    }

    /**
     * 查询商家报名列表
     * 
     * @param tStoreActivityApply 商家报名
     * @return 商家报名
     */
    @Override
    public List<TStoreActivityApply> selectTStoreActivityApplyList(TStoreActivityApply tStoreActivityApply)
    {
        return tStoreActivityApplyMapper.selectTStoreActivityApplyList(tStoreActivityApply);
    }

    /**
     * 新增商家报名
     * 
     * @param tStoreActivityApply 商家报名
     * @return 结果
     */
    @Override
    public int insertTStoreActivityApply(TStoreActivityApply tStoreActivityApply)
    {
        return tStoreActivityApplyMapper.insertTStoreActivityApply(tStoreActivityApply);
    }

    /**
     * 修改商家报名
     * 
     * @param tStoreActivityApply 商家报名
     * @return 结果
     */
    @Override
    public int updateTStoreActivityApply(TStoreActivityApply tStoreActivityApply)
    {
        return tStoreActivityApplyMapper.updateTStoreActivityApply(tStoreActivityApply);
    }

    /**
     * 批量删除商家报名
     * 
     * @param ids 需要删除的商家报名主键
     * @return 结果
     */
    @Override
    public int deleteTStoreActivityApplyByIds(String ids)
    {
        return tStoreActivityApplyMapper.deleteTStoreActivityApplyByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除商家报名信息
     * 
     * @param id 商家报名主键
     * @return 结果
     */
    @Override
    public int deleteTStoreActivityApplyById(Long id)
    {
        return tStoreActivityApplyMapper.deleteTStoreActivityApplyById(id);
    }
}
