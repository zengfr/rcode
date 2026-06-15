package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import java.math.BigDecimal;
import java.util.Date;


@Schema(description = "发票信息")
public class TInvoiceParam
{

    @Schema(title = "发票ID")
    private Long id;

    @Schema(title = "用户ID")
    private Long userId;

    @Schema(title = "订单ID")
    private Long orderId;

    @Schema(title = "发票类型",description ="1普通发票 2增值税发票")
    private Long invoiceType;

    @Schema(title = "发票抬头")
    private String invoiceTitle;


    @Schema(title = "税号")
    private String taxNumber;

    @Schema(title = "发票金额")
    private BigDecimal invoiceAmount;

    @Schema(title = "发票文件")
    private String invoiceFile;

    @Schema(title = "状态",description ="0待开票 1已开票")
    private Long status;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "开票时间")
    private Date issueTime;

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

    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }

    public void setInvoiceType(Long invoiceType) 
    {
        this.invoiceType = invoiceType;
    }

    public Long getInvoiceType() 
    {
        return invoiceType;
    }

    public void setInvoiceTitle(String invoiceTitle) 
    {
        this.invoiceTitle = invoiceTitle;
    }

    public String getInvoiceTitle() 
    {
        return invoiceTitle;
    }

    public void setTaxNumber(String taxNumber) 
    {
        this.taxNumber = taxNumber;
    }

    public String getTaxNumber() 
    {
        return taxNumber;
    }

    public void setInvoiceAmount(BigDecimal invoiceAmount) 
    {
        this.invoiceAmount = invoiceAmount;
    }

    public BigDecimal getInvoiceAmount() 
    {
        return invoiceAmount;
    }

    public void setInvoiceFile(String invoiceFile) 
    {
        this.invoiceFile = invoiceFile;
    }

    public String getInvoiceFile() 
    {
        return invoiceFile;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setIssueTime(Date issueTime) 
    {
        this.issueTime = issueTime;
    }

    public Date getIssueTime() 
    {
        return issueTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("orderId", getOrderId())
            .append("invoiceType", getInvoiceType())
            .append("invoiceTitle", getInvoiceTitle())
            .append("taxNumber", getTaxNumber())
            .append("invoiceAmount", getInvoiceAmount())
            .append("invoiceFile", getInvoiceFile())
            .append("status", getStatus())
            .append("issueTime", getIssueTime())
            .toString();
    }
}
