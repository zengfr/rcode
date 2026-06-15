package com.recycle.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.recycle.common.annotation.Excel;

/**
 * 审核记录对象 t_review_log
 * 
 * @author recycle
 * @date 2026-04-05
 */
public class TReviewLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 审核类型 */
    @Excel(name = "审核类型")
    private String reviewType;

    /** 父id */
    @Excel(name = "父id")
    private Long parentId;

    /** 审核人Id */
    @Excel(name = "审核人Id")
    private Long reviewerId;

    /** 审核人 */
    @Excel(name = "审核人")
    private String reviewer;

    /** 审核意见 */
    @Excel(name = "审核意见")
    private String reviewComments;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date opertTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setReviewType(String reviewType) 
    {
        this.reviewType = reviewType;
    }

    public String getReviewType() 
    {
        return reviewType;
    }

    public void setParentId(Long parentId) 
    {
        this.parentId = parentId;
    }

    public Long getParentId() 
    {
        return parentId;
    }

    public void setReviewerId(Long reviewerId) 
    {
        this.reviewerId = reviewerId;
    }

    public Long getReviewerId() 
    {
        return reviewerId;
    }

    public void setReviewer(String reviewer) 
    {
        this.reviewer = reviewer;
    }

    public String getReviewer() 
    {
        return reviewer;
    }

    public void setReviewComments(String reviewComments) 
    {
        this.reviewComments = reviewComments;
    }

    public String getReviewComments() 
    {
        return reviewComments;
    }

    public void setOpertTime(Date opertTime) 
    {
        this.opertTime = opertTime;
    }

    public Date getOpertTime() 
    {
        return opertTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("reviewType", getReviewType())
            .append("parentId", getParentId())
            .append("reviewerId", getReviewerId())
            .append("reviewer", getReviewer())
            .append("reviewComments", getReviewComments())
            .append("opertTime", getOpertTime())
            .toString();
    }
}
