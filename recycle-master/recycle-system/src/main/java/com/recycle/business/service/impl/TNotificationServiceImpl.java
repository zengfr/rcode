package com.recycle.business.service.impl;

import com.recycle.business.domain.TNotification;
import com.recycle.business.mapper.TNotificationMapper;
import com.recycle.business.service.ITNotificationService;
import com.recycle.common.core.text.Convert;
import com.recycle.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 消息通知Service业务层处理
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Service
public class TNotificationServiceImpl implements ITNotificationService 
{
    @Autowired
    private TNotificationMapper tNotificationMapper;

    /**
     * 查询消息通知
     * 
     * @param id 消息通知主键
     * @return 消息通知
     */
    @Override
    public TNotification selectTNotificationById(Long id)
    {
        return tNotificationMapper.selectTNotificationById(id);
    }

    /**
     * 查询消息通知列表
     * 
     * @param tNotification 消息通知
     * @return 消息通知
     */
    @Override
    public List<TNotification> selectTNotificationList(TNotification tNotification)
    {
        return tNotificationMapper.selectTNotificationList(tNotification);
    }

    /**
     * 新增消息通知
     * 
     * @param tNotification 消息通知
     * @return 结果
     */
    @Override
    public int insertTNotification(TNotification tNotification)
    {
        tNotification.setCreateTime(DateUtils.getNowDate());
        return tNotificationMapper.insertTNotification(tNotification);
    }

    /**
     * 修改消息通知
     * 
     * @param tNotification 消息通知
     * @return 结果
     */
    @Override
    public int updateTNotification(TNotification tNotification)
    {
        return tNotificationMapper.updateTNotification(tNotification);
    }

    /**
     * 批量删除消息通知
     * 
     * @param ids 需要删除的消息通知主键
     * @return 结果
     */
    @Override
    public int deleteTNotificationByIds(String ids)
    {
        return tNotificationMapper.deleteTNotificationByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除消息通知信息
     * 
     * @param id 消息通知主键
     * @return 结果
     */
    @Override
    public int deleteTNotificationById(Long id)
    {
        return tNotificationMapper.deleteTNotificationById(id);
    }
}
