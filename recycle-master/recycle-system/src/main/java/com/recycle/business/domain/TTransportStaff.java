package com.recycle.business.domain;

import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 清运人员对象 t_transport_staff
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TTransportStaff extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 清运人员ID */
    private Long id;

    /** 关联用户ID */
    @Excel(name = "关联用户ID")
    private Long userId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String realName;

    /** 手机号 */
    @Excel(name = "手机号")
    private String phone;

    /** 状态：1正常 0禁用 */
    @Excel(name = "状态：1正常 0禁用")
    private Long status;

    /** 是否在线 0否 1是 */
    @Excel(name = "是否在线 0否 1是")
    private Long isOnline;

    /** 累计清运数 */
    @Excel(name = "累计清运数")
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
            .append("createTime", getCreateTime())
            .toString();
    }
}
