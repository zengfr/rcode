package com.recycle.business.mapper;

import com.recycle.business.domain.TNotification;

import java.util.List;

/**
 * 消息通知Mapper接口
 * 
 * @author recycle
 * @date 2026-01-09
 */
public interface TNotificationMapper 
{
    /**
     * 查询消息通知
     * 
     * @param id 消息通知主键
     * @return 消息通知
     */
    public TNotification selectTNotificationById(Long id);

    /**
     * 查询消息通知列表
     * 
     * @param tNotification 消息通知
     * @return 消息通知集合
     */
    public List<TNotification> selectTNotificationList(TNotification tNotification);

    /**
     * 新增消息通知
     * 
     * @param tNotification 消息通知
     * @return 结果
     */
    public int insertTNotification(TNotification tNotification);

    /**
     * 修改消息通知
     * 
     * @param tNotification 消息通知
     * @return 结果
     */
    public int updateTNotification(TNotification tNotification);

    /**
     * 删除消息通知
     * 
     * @param id 消息通知主键
     * @return 结果
     */
    public int deleteTNotificationById(Long id);

    /**
     * 批量删除消息通知
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTNotificationByIds(String[] ids);
}
