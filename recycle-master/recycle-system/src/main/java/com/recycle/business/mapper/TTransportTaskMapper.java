package com.recycle.business.mapper;

import com.recycle.business.domain.TTransportTask;

import java.util.List;

/**
 * 清运任务Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TTransportTaskMapper 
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
     * 删除清运任务
     * 
     * @param id 清运任务主键
     * @return 结果
     */
    public int deleteTTransportTaskById(Long id);

    /**
     * 批量删除清运任务
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTTransportTaskByIds(String[] ids);
}
