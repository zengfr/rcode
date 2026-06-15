package com.recycle.business.service.impl;

import com.recycle.business.domain.TStoreActivity;
import com.recycle.business.mapper.TStoreActivityMapper;
import com.recycle.business.service.ITStoreActivityService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商家活动Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TStoreActivityServiceImpl implements ITStoreActivityService 
{
    @Autowired
    private TStoreActivityMapper tStoreActivityMapper;

    /**
     * 查询商家活动
     * 
     * @param id 商家活动主键
     * @return 商家活动
     */
    @Override
    public TStoreActivity selectTStoreActivityById(Long id)
    {
        return tStoreActivityMapper.selectTStoreActivityById(id);
    }

    /**
     * 查询商家活动列表
     * 
     * @param tStoreActivity 商家活动
     * @return 商家活动
     */
    @Override
    public List<TStoreActivity> selectTStoreActivityList(TStoreActivity tStoreActivity)
    {
        return tStoreActivityMapper.selectTStoreActivityList(tStoreActivity);
    }

    /**
     * 新增商家活动
     * 
     * @param tStoreActivity 商家活动
     * @return 结果
     */
    @Override
    public int insertTStoreActivity(TStoreActivity tStoreActivity)
    {
        tStoreActivity.setCreateTime(DateUtils.getNowDate());
        return tStoreActivityMapper.insertTStoreActivity(tStoreActivity);
    }

    /**
     * 修改商家活动
     * 
     * @param tStoreActivity 商家活动
     * @return 结果
     */
    @Override
    public int updateTStoreActivity(TStoreActivity tStoreActivity)
    {
        return tStoreActivityMapper.updateTStoreActivity(tStoreActivity);
    }

    /**
     * 批量删除商家活动
     * 
     * @param ids 需要删除的商家活动主键
     * @return 结果
     */
    @Override
    public int deleteTStoreActivityByIds(String ids)
    {
        return tStoreActivityMapper.deleteTStoreActivityByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除商家活动信息
     * 
     * @param id 商家活动主键
     * @return 结果
     */
    @Override
    public int deleteTStoreActivityById(Long id)
    {
        return tStoreActivityMapper.deleteTStoreActivityById(id);
    }
}
