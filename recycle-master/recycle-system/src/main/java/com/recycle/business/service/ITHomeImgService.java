package com.recycle.business.service;

import com.recycle.business.domain.THomeImg;

import java.util.List;

/**
 * 首页图片Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITHomeImgService 
{
    /**
     * 查询首页图片
     * 
     * @param id 首页图片主键
     * @return 首页图片
     */
    public THomeImg selectTHomeImgById(Long id);

    /**
     * 查询首页图片列表
     * 
     * @param tHomeImg 首页图片
     * @return 首页图片集合
     */
    public List<THomeImg> selectTHomeImgList(THomeImg tHomeImg);

    /**
     * 新增首页图片
     * 
     * @param tHomeImg 首页图片
     * @return 结果
     */
    public int insertTHomeImg(THomeImg tHomeImg);

    /**
     * 修改首页图片
     * 
     * @param tHomeImg 首页图片
     * @return 结果
     */
    public int updateTHomeImg(THomeImg tHomeImg);

    /**
     * 批量删除首页图片
     * 
     * @param ids 需要删除的首页图片主键集合
     * @return 结果
     */
    public int deleteTHomeImgByIds(String ids);

    /**
     * 删除首页图片信息
     * 
     * @param id 首页图片主键
     * @return 结果
     */
    public int deleteTHomeImgById(Long id);
}
