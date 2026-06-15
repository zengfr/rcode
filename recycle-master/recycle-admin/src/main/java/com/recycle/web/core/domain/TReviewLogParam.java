package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.business.domain.TReviewLog;
import com.recycle.common.utils.bean.BeanUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

@Schema(description = "审核记录")
public class TReviewLogParam
{
    private static final long serialVersionUID = 1L;

    @Schema(title = "审核ID")
    private Long id;

    @Schema(title = "审核类型")
    private String reviewType;

    @Schema(title = "父ID")
    private Long parentId;

    @Schema(title = "审核人Id")
    private Long reviewerId;

    @Schema(title = "审核人")
    private String reviewer;

    @Schema(title = "审核意见")
    private String reviewComments;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "操作时间")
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

    public void setParentId(Long storeId)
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
            .append("ParentId", getParentId())
            .append("reviewerId", getReviewerId())
            .append("reviewer", getReviewer())
            .append("reviewComments", getReviewComments())
            .append("opertTime", getOpertTime())
            .toString();
    }

    public TReviewLog getReviewLog(TReviewLogParam storeReviewParam) {
        TReviewLog reviewLog = new TReviewLog();
        // cl: 源对象, homeConfigParam: 目标对象
        BeanUtils.copyProperties(storeReviewParam,reviewLog);
        return reviewLog;
    }
}
