package com.recycle.business.service.impl;

import com.recycle.business.domain.TRecycleBin;
import com.recycle.business.mapper.TRecycleBinMapper;
import com.recycle.business.service.ITRecycleBinService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 回收箱体Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TRecycleBinServiceImpl implements ITRecycleBinService 
{
    @Autowired
    private TRecycleBinMapper tRecycleBinMapper;

    /**
     * 查询回收箱体
     * 
     * @param id 回收箱体主键
     * @return 回收箱体
     */
    @Override
    public TRecycleBin selectTRecycleBinById(Long id)
    {
        return tRecycleBinMapper.selectTRecycleBinById(id);
    }

    /**
     * 查询回收箱体列表
     * 
     * @param tRecycleBin 回收箱体
     * @return 回收箱体
     */
    @Override
    public List<TRecycleBin> selectTRecycleBinList(TRecycleBin tRecycleBin)
    {
        return tRecycleBinMapper.selectTRecycleBinList(tRecycleBin);
    }

    /**
     * 新增回收箱体
     * 
     * @param tRecycleBin 回收箱体
     * @return 结果
     */
    @Override
    public int insertTRecycleBin(TRecycleBin tRecycleBin)
    {
        tRecycleBin.setCreateTime(DateUtils.getNowDate());
        return tRecycleBinMapper.insertTRecycleBin(tRecycleBin);
    }

    /**
     * 修改回收箱体
     * 
     * @param tRecycleBin 回收箱体
     * @return 结果
     */
    @Override
    public int updateTRecycleBin(TRecycleBin tRecycleBin)
    {
        return tRecycleBinMapper.updateTRecycleBin(tRecycleBin);
    }

    /**
     * 批量删除回收箱体
     * 
     * @param ids 需要删除的回收箱体主键
     * @return 结果
     */
    @Override
    public int deleteTRecycleBinByIds(String ids)
    {
        return tRecycleBinMapper.deleteTRecycleBinByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除回收箱体信息
     * 
     * @param id 回收箱体主键
     * @return 结果
     */
    @Override
    public int deleteTRecycleBinById(Long id)
    {
        return tRecycleBinMapper.deleteTRecycleBinById(id);
    }
}
