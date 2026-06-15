package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 回收员对象 t_recycler
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TRecycler extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 回收员ID */
    private Long id;

    /** 关联用户ID */
    @Excel(name = "关联用户ID")
    private Long userId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String realName;

    /** 身份证 */
    @Excel(name = "身份证")
    private String idCard;

    /** 手机号 */
    @Excel(name = "手机号")
    private String phone;

    /** 银行名称 */
    @Excel(name = "银行名称")
    private String bankName;

    /** 银行账号 */
    @Excel(name = "银行账号")
    private String bankAccount;

    /** 申请说明 */
    @Excel(name = "申请说明")
    private String applyDesc;

    /** 状态：0待审核 1已通过 2已拒绝 3已取消 */
    @Excel(name = "状态：0待审核 1已通过 2已拒绝 3已取消")
    private String status;

    /** 申请时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyTime;

    /** 通过时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "通过时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date passTime;

    /** 累计回收数 */
    @Excel(name = "累计回收数")
    private Long totalRecycleCount;

    /** 累计佣金 */
    @Excel(name = "累计佣金")
    private BigDecimal totalCommission;

    /** 累计在线时长（小时） */
    @Excel(name = "累计在线时长", readConverterExp = "小=时")
    private Long totalOnlineHours;

    /** 是否在线 0否 1是 */
    @Excel(name = "是否在线 0否 1是")
    private Long isOnline;

    /** 最后上线时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "最后上线时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lastOnlineTime;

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

    public void setIdCard(String idCard) 
    {
        this.idCard = idCard;
    }

    public String getIdCard() 
    {
        return idCard;
    }

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setBankName(String bankName) 
    {
        this.bankName = bankName;
    }

    public String getBankName() 
    {
        return bankName;
    }

    public void setBankAccount(String bankAccount) 
    {
        this.bankAccount = bankAccount;
    }

    public String getBankAccount() 
    {
        return bankAccount;
    }

    public void setApplyDesc(String applyDesc) 
    {
        this.applyDesc = applyDesc;
    }

    public String getApplyDesc() 
    {
        return applyDesc;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public void setApplyTime(Date applyTime) 
    {
        this.applyTime = applyTime;
    }

    public Date getApplyTime() 
    {
        return applyTime;
    }

    public void setPassTime(Date passTime) 
    {
        this.passTime = passTime;
    }

    public Date getPassTime() 
    {
        return passTime;
    }

    public void setTotalRecycleCount(Long totalRecycleCount) 
    {
        this.totalRecycleCount = totalRecycleCount;
    }

    public Long getTotalRecycleCount() 
    {
        return totalRecycleCount;
    }

    public void setTotalCommission(BigDecimal totalCommission) 
    {
        this.totalCommission = totalCommission;
    }

    public BigDecimal getTotalCommission() 
    {
        return totalCommission;
    }

    public void setTotalOnlineHours(Long totalOnlineHours) 
    {
        this.totalOnlineHours = totalOnlineHours;
    }

    public Long getTotalOnlineHours() 
    {
        return totalOnlineHours;
    }

    public void setIsOnline(Long isOnline) 
    {
        this.isOnline = isOnline;
    }

    public Long getIsOnline() 
    {
        return isOnline;
    }

    public void setLastOnlineTime(Date lastOnlineTime) 
    {
        this.lastOnlineTime = lastOnlineTime;
    }

    public Date getLastOnlineTime() 
    {
        return lastOnlineTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("realName", getRealName())
            .append("idCard", getIdCard())
            .append("phone", getPhone())
            .append("bankName", getBankName())
            .append("bankAccount", getBankAccount())
            .append("applyDesc", getApplyDesc())
            .append("status", getStatus())
            .append("applyTime", getApplyTime())
            .append("passTime", getPassTime())
            .append("totalRecycleCount", getTotalRecycleCount())
            .append("totalCommission", getTotalCommission())
            .append("totalOnlineHours", getTotalOnlineHours())
            .append("isOnline", getIsOnline())
            .append("lastOnlineTime", getLastOnlineTime())
            .append("createTime", getCreateTime())
            .toString();
    }
}
