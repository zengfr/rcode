package com.recycle.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.recycle.business.mapper.TReviewLogMapper;
import com.recycle.business.domain.TReviewLog;
import com.recycle.business.service.ITReviewLogService;
import com.recycle.common.core.text.Convert;

/**
 * 审核记录Service业务层处理
 * 
 * @author recycle
 * @date 2026-04-05
 */
@Service
public class TReviewLogServiceImpl implements ITReviewLogService 
{
    @Autowired
    private TReviewLogMapper tReviewLogMapper;

    /**
     * 查询审核记录
     * 
     * @param id 审核记录主键
     * @return 审核记录
     */
    @Override
    public TReviewLog selectTReviewLogById(Long id)
    {
        return tReviewLogMapper.selectTReviewLogById(id);
    }

    /**
     * 查询审核记录列表
     * 
     * @param tReviewLog 审核记录
     * @return 审核记录
     */
    @Override
    public List<TReviewLog> selectTReviewLogList(TReviewLog tReviewLog)
    {
        return tReviewLogMapper.selectTReviewLogList(tReviewLog);
    }

    /**
     * 新增审核记录
     * 
     * @param tReviewLog 审核记录
     * @return 结果
     */
    @Override
    public int insertTReviewLog(TReviewLog tReviewLog)
    {
        return tReviewLogMapper.insertTReviewLog(tReviewLog);
    }

    /**
     * 修改审核记录
     * 
     * @param tReviewLog 审核记录
     * @return 结果
     */
    @Override
    public int updateTReviewLog(TReviewLog tReviewLog)
    {
        return tReviewLogMapper.updateTReviewLog(tReviewLog);
    }

    /**
     * 批量删除审核记录
     * 
     * @param ids 需要删除的审核记录主键
     * @return 结果
     */
    @Override
    public int deleteTReviewLogByIds(String ids)
    {
        return tReviewLogMapper.deleteTReviewLogByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除审核记录信息
     * 
     * @param id 审核记录主键
     * @return 结果
     */
    @Override
    public int deleteTReviewLogById(Long id)
    {
        return tReviewLogMapper.deleteTReviewLogById(id);
    }
}
