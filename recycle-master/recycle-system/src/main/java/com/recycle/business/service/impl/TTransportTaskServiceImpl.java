package com.recycle.business.service.impl;

import com.recycle.business.domain.TTransportTask;
import com.recycle.business.mapper.TTransportTaskMapper;
import com.recycle.business.service.ITTransportTaskService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 清运任务Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TTransportTaskServiceImpl implements ITTransportTaskService 
{
    @Autowired
    private TTransportTaskMapper tTransportTaskMapper;

    /**
     * 查询清运任务
     * 
     * @param id 清运任务主键
     * @return 清运任务
     */
    @Override
    public TTransportTask selectTTransportTaskById(Long id)
    {
        return tTransportTaskMapper.selectTTransportTaskById(id);
    }

    /**
     * 查询清运任务列表
     * 
     * @param tTransportTask 清运任务
     * @return 清运任务
     */
    @Override
    public List<TTransportTask> selectTTransportTaskList(TTransportTask tTransportTask)
    {
        return tTransportTaskMapper.selectTTransportTaskList(tTransportTask);
    }

    /**
     * 新增清运任务
     * 
     * @param tTransportTask 清运任务
     * @return 结果
     */
    @Override
    public int insertTTransportTask(TTransportTask tTransportTask)
    {
        tTransportTask.setCreateTime(DateUtils.getNowDate());
        return tTransportTaskMapper.insertTTransportTask(tTransportTask);
    }

    /**
     * 修改清运任务
     * 
     * @param tTransportTask 清运任务
     * @return 结果
     */
    @Override
    public int updateTTransportTask(TTransportTask tTransportTask)
    {
        return tTransportTaskMapper.updateTTransportTask(tTransportTask);
    }

    /**
     * 批量删除清运任务
     * 
     * @param ids 需要删除的清运任务主键
     * @return 结果
     */
    @Override
    public int deleteTTransportTaskByIds(String ids)
    {
        return tTransportTaskMapper.deleteTTransportTaskByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除清运任务信息
     * 
     * @param id 清运任务主键
     * @return 结果
     */
    @Override
    public int deleteTTransportTaskById(Long id)
    {
        return tTransportTaskMapper.deleteTTransportTaskById(id);
    }
}
