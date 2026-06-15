package com.recycle.web.core.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;


@Schema(description = "清运人员信息")
public class TTransportStaffParam
{

    @Schema(title = "清运人员ID")
    private Long id;

    @Schema(title = "关联用户ID")
    private Long userId;

    @Schema(title = "姓名")
    private String realName;

    @Schema(title = "手机号")
    private String phone;

    @Schema(title = "状态",description ="1正常 0禁用")
    private Long status;

    @Schema(title = "是否在线",description ="0否 1是")
    private Long isOnline;

    @Schema(title = "累计清运数")
    private Long totalTransportCount;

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

    public void setRealName(String realName) 
    {
        this.realName = realName;
    }

    public String getRealName() 
    {
        return realName;
    }

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setIsOnline(Long isOnline) 
    {
        this.isOnline = isOnline;
    }

    public Long getIsOnline() 
    {
        return isOnline;
    }

    public void setTotalTransportCount(Long totalTransportCount) 
    {
        this.totalTransportCount = totalTransportCount;
    }

    public Long getTotalTransportCount() 
    {
        return totalTransportCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("realName", getRealName())
            .append("phone", getPhone())
            .append("status", getStatus())
            .append("isOnline", getIsOnline())
            .append("totalTransportCount", getTotalTransportCount())
            .toString();
    }
}
