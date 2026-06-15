package com.recycle.business.service.impl;

import com.recycle.business.domain.THomeImg;
import com.recycle.business.mapper.THomeImgMapper;
import com.recycle.business.service.ITHomeImgService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 首页图片Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class THomeImgServiceImpl implements ITHomeImgService
{
    @Autowired
    private THomeImgMapper tHomeImgMapper;

    /**
     * 查询首页图片
     * 
     * @param id 首页图片主键
     * @return 首页图片
     */
    @Override
    public THomeImg selectTHomeImgById(Long id)
    {
        return tHomeImgMapper.selectTHomeImgById(id);
    }

    /**
     * 查询首页图片列表
     * 
     * @param tHomeImg 首页图片
     * @return 首页图片
     */
    @Override
    public List<THomeImg> selectTHomeImgList(THomeImg tHomeImg)
    {
        return tHomeImgMapper.selectTHomeImgList(tHomeImg);
    }

    /**
     * 新增首页图片
     * 
     * @param tHomeImg 首页图片
     * @return 结果
     */
    @Override
    public int insertTHomeImg(THomeImg tHomeImg)
    {
        tHomeImg.setCreateTime(DateUtils.getNowDate());
        return tHomeImgMapper.insertTHomeImg(tHomeImg);
    }

    /**
     * 修改首页图片
     * 
     * @param tHomeImg 首页图片
     * @return 结果
     */
    @Override
    public int updateTHomeImg(THomeImg tHomeImg)
    {
        tHomeImg.setUpdateTime(DateUtils.getNowDate());
        return tHomeImgMapper.updateTHomeImg(tHomeImg);
    }

    /**
     * 批量删除首页图片
     * 
     * @param ids 需要删除的首页图片主键
     * @return 结果
     */
    @Override
    public int deleteTHomeImgByIds(String ids)
    {
        return tHomeImgMapper.deleteTHomeImgByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除首页图片信息
     * 
     * @param id 首页图片主键
     * @return 结果
     */
    @Override
    public int deleteTHomeImgById(Long id)
    {
        return tHomeImgMapper.deleteTHomeImgById(id);
    }
}
