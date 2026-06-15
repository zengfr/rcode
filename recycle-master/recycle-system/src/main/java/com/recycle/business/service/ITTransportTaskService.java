package com.recycle.business.service;

import com.recycle.business.domain.TTransportTask;

import java.util.List;

/**
 * 清运任务Service接口
 * 
 * @author recycle
 * @date 2026-01-03
 */
public interface ITTransportTaskService 
{
    /**
     * 查询清运任务
     * 
     * @param id 清运任务主键
     * @return 清运任务
     */
    public TTransportTask selectTTransportTaskById(Long id);

    /**
     * 查询清运任务列表
     * 
     * @param tTransportTask 清运任务
     * @return 清运任务集合
     */
    public List<TTransportTask> selectTTransportTaskList(TTransportTask tTransportTask);

    /**
     * 新增清运任务
     * 
     * @param tTransportTask 清运任务
     * @return 结果
     */
    public int insertTTransportTask(TTransportTask tTransportTask);

    /**
     * 修改清运任务
     * 
     * @param tTransportTask 清运任务
     * @return 结果
     */
    public int updateTTransportTask(TTransportTask tTransportTask);

    /**
     * 批量删除清运任务
     * 
     * @param ids 需要删除的清运任务主键集合
     * @return 结果
     */
    public int deleteTTransportTaskByIds(String ids);

    /**
     * 删除清运任务信息
     * 
     * @param id 清运任务主键
     * @return 结果
     */
    public int deleteTTransportTaskById(Long id);
}
