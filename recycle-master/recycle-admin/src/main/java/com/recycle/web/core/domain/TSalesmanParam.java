package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.business.domain.TSalesman;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;
import java.math.BigDecimal;
import java.util.Date;


@Schema(description = "业务员信息")
public class TSalesmanParam
{

    @Schema(title = "业务员ID")
    private Long id;

    @Schema(title = "关联用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户ID不能为空")
    private Long userId;

    @Schema(title = "姓名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "姓名不能为空")
    private String realName;

    @Schema(title = "手机号")
    private String phone;

    @Schema(title = "状态",description ="1正常 0禁用")
    private Long status;

    /** 是否在线 0否 1是 */
    @Schema(title = "是否在线",description ="0否 1是")
    private Long isOnline;

    @Schema(title = "负责门店数量")
    private Long responsibleShopCount;

    @Schema(title = "累计佣金")
    private BigDecimal totalCommission;

    @Schema(title = "银行名称")
    private String bankName;

    @Schema(title = "银行账号")
    private String bankAccount;

    @Schema(title = "申请说明")
    private String applyDesc;

    @Schema(title = "状态",description ="待审核 已通过 已拒绝 已取消")
    private String applyStatus;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "申请时间")
    private Date applyTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "通过时间")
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
            .toString();
    }

    public TSalesman toSalesman(TSalesmanParam salesmanParam){
        TSalesman salesman = new TSalesman();
        BeanUtils.copyProperties(salesmanParam,salesman);
        return salesman;
    }

    public TSalesmanParam toSalesmanParam(TSalesman salesman){
        TSalesmanParam salesmanParam = new TSalesmanParam();
        BeanUtils.copyProperties(salesman,salesmanParam);
        return salesmanParam;
    }
}
