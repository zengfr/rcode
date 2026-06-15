package com.recycle.business.service;

import java.util.List;
import com.recycle.business.domain.TReviewLog;

/**
 * 审核记录Service接口
 * 
 * @author recycle
 * @date 2026-04-05
 */
public interface ITReviewLogService 
{
    /**
     * 查询审核记录
     * 
     * @param id 审核记录主键
     * @return 审核记录
     */
    public TReviewLog selectTReviewLogById(Long id);

    /**
     * 查询审核记录列表
     * 
     * @param tReviewLog 审核记录
     * @return 审核记录集合
     */
    public List<TReviewLog> selectTReviewLogList(TReviewLog tReviewLog);

    /**
     * 新增审核记录
     * 
     * @param tReviewLog 审核记录
     * @return 结果
     */
    public int insertTReviewLog(TReviewLog tReviewLog);

    /**
     * 修改审核记录
     * 
     * @param tReviewLog 审核记录
     * @return 结果
     */
    public int updateTReviewLog(TReviewLog tReviewLog);

    /**
     * 批量删除审核记录
     * 
     * @param ids 需要删除的审核记录主键集合
     * @return 结果
     */
    public int deleteTReviewLogByIds(String ids);

    /**
     * 删除审核记录信息
     * 
     * @param id 审核记录主键
     * @return 结果
     */
    public int deleteTReviewLogById(Long id);
}
