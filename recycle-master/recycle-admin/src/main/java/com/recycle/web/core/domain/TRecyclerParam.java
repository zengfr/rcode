package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.business.domain.TRecycler;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.util.Date;

@Schema(description = "回收员信息")
public class TRecyclerParam
{
    @Schema(title = "回收员ID")
    private Long id;

    @Schema(title = "关联用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户ID不能为空")
    private Long userId;

    @Schema(title = "姓名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "姓名不能为空")
    private String realName;

    @Schema(title = "身份证")
    private String idCard;

    @Schema(title = "手机号")
    private String phone;

    @Schema(title = "银行名称")
    private String bankName;

    @Schema(title = "银行账号")
    private String bankAccount;

    @Schema(title = "申请说明")
    private String applyDesc;

    @Schema(title = "状态",description ="待审核 已通过 已拒绝 已取消")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "申请时间")
    private Date applyTime;

    /** 通过时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "通过时间")
    private Date passTime;

    @Schema(title = "累计回收数")
    private Long totalRecycleCount;

    @Schema(title = "累计佣金")
    private BigDecimal totalCommission;

    @Schema(title = "累计在线时长")
    private Long totalOnlineHours;

    @Schema(title = "是否在线 0否 1是")
    private Long isOnline;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "最后上线时间")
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
            .toString();
    }

    public TRecycler toRecycler(TRecyclerParam recyclerParam){
        TRecycler recycler = new TRecycler();
        BeanUtils.copyProperties(recyclerParam,recycler);
        return recycler;
    }
    public TRecyclerParam toRecyclerParam(TRecycler recycler){
        TRecyclerParam recyclerParam = new TRecyclerParam();
        BeanUtils.copyProperties(recycler,recyclerParam);
        return recyclerParam;
    }
}
