package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import java.util.Date;


@Schema(description = "消息通知")
public class TNotificationParam
{

    @Schema(title = "通知ID")
    private Long id;

    @Schema(title = "用户ID")
    private Long userId;

    @Schema(title = "用户类型",description ="1普通用户 2商家 3回收员 4清运人员 5业务员")
    private Long userType;

    @Schema(title = "通知标题")
    private String title;

    @Schema(title = "通知内容")
    private String content;

    @Schema(title = "通知类型",description ="1订单通知 2系统通知 3活动通知")
    private Long notificationType;

    @Schema(title = "关联ID")
    private Long relatedId;

    @Schema(title = "是否已读",description ="0否 1是")
    private Long isRead;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "阅读时间")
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
            .toString();
    }
}
