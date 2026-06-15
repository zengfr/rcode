package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 消息通知对象 t_notification
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TNotification extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 通知ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 用户类型：1普通用户 2商家 3回收员 4清运人员 5业务员 */
    @Excel(name = "用户类型：1普通用户 2商家 3回收员 4清运人员 5业务员")
    private Long userType;

    /** 通知标题 */
    @Excel(name = "通知标题")
    private String title;

    /** 通知内容 */
    @Excel(name = "通知内容")
    private String content;

    /** 通知类型：1订单通知 2系统通知 3活动通知 */
    @Excel(name = "通知类型：1订单通知 2系统通知 3活动通知")
    private Long notificationType;

    /** 关联ID（如订单ID） */
    @Excel(name = "关联ID", readConverterExp = "如=订单ID")
    private Long relatedId;

    /** 是否已读 0否 1是 */
    @Excel(name = "是否已读 0否 1是")
    private Long isRead;

    /** 阅读时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "阅读时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date readTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setUserType(Long userType) 
    {
        this.userType = userType;
    }

    public Long getUserType() 
    {
        return userType;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setNotificationType(Long notificationType) 
    {
        this.notificationType = notificationType;
    }

    public Long getNotificationType() 
    {
        return notificationType;
    }

    public void setRelatedId(Long relatedId) 
    {
        this.relatedId = relatedId;
    }

    public Long getRelatedId() 
    {
        return relatedId;
    }

    public void setIsRead(Long isRead) 
    {
        this.isRead = isRead;
    }

    public Long getIsRead() 
    {
        return isRead;
    }

    public void setReadTime(Date readTime) 
    {
        this.readTime = readTime;
    }

    public Date getReadTime() 
    {
        return readTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("userType", getUserType())
            .append("title", getTitle())
            .append("content", getContent())
            .append("notificationType", getNotificationType())
            .append("relatedId", getRelatedId())
            .append("isRead", getIsRead())
            .append("readTime", getReadTime())
            .append("createTime", getCreateTime())
            .toString();
    }
}
