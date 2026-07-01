package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 业务员对象 t_salesman
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TSalesman extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 业务员ID */
    private Long id;

    /** 关联用户ID */
    @Excel(name = "关联用户ID")
    private Long userId;

    @Excel(name = "姓名")
    private String realName;

    @Excel(name = "手机号")
    private String phone;

    @Excel(name = "状态：1正常 0禁用")
    private Long status;

    /** 是否在线 0否 1是 */
    @Excel(name = "是否在线 0否 1是")
    private Long isOnline;

    @Excel(name = "负责门店数量")
    private Long responsibleShopCount;

    @Excel(name = "累计佣金")
    private BigDecimal totalCommission;

    @Excel(name = "银行名称")
    private String bankName;

    @Excel(name = "银行账号")
    private String bankAccount;

    @Excel(name = "申请说明")
    private String applyDesc;

    @Excel(name = "状态：待审核 已通过 已拒绝 已取消")
    private String applyStatus;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "通过时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date passTime;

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

    public void setResponsibleShopCount(Long responsibleShopCount) 
    {
        this.responsibleShopCount = responsibleShopCount;
    }

    public Long getResponsibleShopCount() 
    {
        return responsibleShopCount;
    }

    public void setTotalCommission(BigDecimal totalCommission) 
    {
        this.totalCommission = totalCommission;
    }

    public BigDecimal getTotalCommission() 
    {
        return totalCommission;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getApplyDesc() {
        return applyDesc;
    }

    public void setApplyDesc(String applyDesc) {
        this.applyDesc = applyDesc;
    }

    public String getApplyStatus() {
        return applyStatus;
    }

    public void setApplyStatus(String applyStatus) {
        this.applyStatus = applyStatus;
    }

    public Date getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(Date applyTime) {
        this.applyTime = applyTime;
    }

    public Date getPassTime() {
        return passTime;
    }

    public void setPassTime(Date passTime) {
        this.passTime = passTime;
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
            .append("responsibleShopCount", getResponsibleShopCount())
            .append("totalCommission", getTotalCommission())
            .append("bankName", getBankName())
            .append("bankAccount", getBankAccount())
            .append("applyDesc", getApplyDesc())
            .append("applyStatus", getApplyStatus())
            .append("applyTime", getApplyTime())
            .append("passTime", getPassTime())
            .append("createTime", getCreateTime())
            .toString();
    }
}
