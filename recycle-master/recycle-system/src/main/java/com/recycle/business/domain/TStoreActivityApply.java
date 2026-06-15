package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 商家报名对象 t_store_activity_apply
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TStoreActivityApply extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 报名ID */
    private Long id;

    /** 活动ID */
    @Excel(name = "活动ID")
    private Long activityId;

    /** 商家ID */
    @Excel(name = "商家ID")
    private Long storeId;

    /** 联系人 */
    @Excel(name = "联系人")
    private String contactName;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String contactPhone;

    /** 报名时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "报名时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyTime;

    /** 支付状态：0未支付 1已支付 */
    @Excel(name = "支付状态：0未支付 1已支付")
    private Long paymentStatus;

    /** 支付时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "支付时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentTime;

    /** 支付订单号 */
    @Excel(name = "支付订单号")
    private String paymentOrderNo;

    /** 是否退款 0否 1是 */
    @Excel(name = "是否退款 0否 1是")
    private Long isRefund;

    /** 退款时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "退款时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date refundTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setActivityId(Long activityId) 
    {
        this.activityId = activityId;
    }

    public Long getActivityId() 
    {
        return activityId;
    }

    public void setStoreId(Long storeId) 
    {
        this.storeId = storeId;
    }

    public Long getStoreId() 
    {
        return storeId;
    }

    public void setContactName(String contactName) 
    {
        this.contactName = contactName;
    }

    public String getContactName() 
    {
        return contactName;
    }

    public void setContactPhone(String contactPhone) 
    {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() 
    {
        return contactPhone;
    }

    public void setApplyTime(Date applyTime) 
    {
        this.applyTime = applyTime;
    }

    public Date getApplyTime() 
    {
        return applyTime;
    }

    public void setPaymentStatus(Long paymentStatus) 
    {
        this.paymentStatus = paymentStatus;
    }

    public Long getPaymentStatus() 
    {
        return paymentStatus;
    }

    public void setPaymentTime(Date paymentTime) 
    {
        this.paymentTime = paymentTime;
    }

    public Date getPaymentTime() 
    {
        return paymentTime;
    }

    public void setPaymentOrderNo(String paymentOrderNo) 
    {
        this.paymentOrderNo = paymentOrderNo;
    }

    public String getPaymentOrderNo() 
    {
        return paymentOrderNo;
    }

    public void setIsRefund(Long isRefund) 
    {
        this.isRefund = isRefund;
    }

    public Long getIsRefund() 
    {
        return isRefund;
    }

    public void setRefundTime(Date refundTime) 
    {
        this.refundTime = refundTime;
    }

    public Date getRefundTime() 
    {
        return refundTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("activityId", getActivityId())
            .append("storeId", getStoreId())
            .append("contactName", getContactName())
            .append("contactPhone", getContactPhone())
            .append("applyTime", getApplyTime())
            .append("paymentStatus", getPaymentStatus())
            .append("paymentTime", getPaymentTime())
            .append("paymentOrderNo", getPaymentOrderNo())
            .append("isRefund", getIsRefund())
            .append("refundTime", getRefundTime())
            .toString();
    }
}
