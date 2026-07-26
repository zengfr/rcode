package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 回收订单对象 t_recycle_order
 * 
 * @author recycle
 * @date 2026-01-12
 */
public class TRecycleOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Long id;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderNo;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 订单类型：1废品 2旧设备 3报废机动车4清旧货物 */
    @Excel(name = "订单类型：1废品 2旧设备 3报废机动车4清旧货物")
    private Long orderType;

    /** 回收类型（废品类型/设备类型等） */
    @Excel(name = "回收类型", readConverterExp = "废=品类型/设备类型等")
    private String recycleType;

    /** 回收员ID（废品/设备用） */
    @Excel(name = "回收员ID", readConverterExp = "废=品/设备用")
    private Long recyclerId;

    /** 状态：1待接单 2待上门 3已完成 4已取消（回收订单仅4个状态） */
    @Excel(name = "状态：1待接单 2待上门 3已完成 4已取消")
    private Long status;

    /** 成交金额 */
    @Excel(name = "成交金额")
    private BigDecimal totalAmount;

    /** 商家佣金 */
    @Excel(name = "商家佣金")
    private BigDecimal shopCommission;

    /** 回收员佣金 */
    @Excel(name = "回收员佣金")
    private BigDecimal recyclerCommission;

    /** 取消时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "取消时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date cancelTime;

    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date completeTime;

    /** 取消原因 */
    @Excel(name = "取消原因")
    private String cancelReason;

    /** 回收类别 */
    @Excel(name = "回收类别")
    private String recycleCategory;

    /** 回收描述 */
    @Excel(name = "回收描述")
    private String recycleDesc;

    /** 回收前照片 */
    @Excel(name = "回收前照片")
    private String photosBefore;

    /** 回收后照片 */
    @Excel(name = "回收后照片")
    private String photosAfter;

    /** 预约上门时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "预约上门时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date scheduledTime;

    /** 实际上门时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "实际上门时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date actualTime;

    /** 回收员报价 */
    @Excel(name = "回收员报价")
    private BigDecimal offerPrice;

    /** 打款金额 */
    @Excel(name = "打款金额")
    private BigDecimal payAmount;

    /** 打款时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "打款时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date payTime;

    /** 打款凭证 */
    @Excel(name = "打款凭证")
    private String payVoucher;

    /** 是否已打款 0否 1是 */
    @Excel(name = "是否已打款 0否 1是")
    private Long isPaid;

    /** 回收员佣金是否发放 0否 1是 */
    @Excel(name = "回收员佣金是否发放 0否 1是")
    private Long isRecyclerCommissionPaid;

    /** 回收员佣金发放时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "回收员佣金发放时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recyclerCommissionTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setOrderNo(String orderNo) 
    {
        this.orderNo = orderNo;
    }

    public String getOrderNo() 
    {
        return orderNo;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setOrderType(Long orderType) 
    {
        this.orderType = orderType;
    }

    public Long getOrderType() 
    {
        return orderType;
    }

    public void setRecycleType(String recycleType) 
    {
        this.recycleType = recycleType;
    }

    public String getRecycleType() 
    {
        return recycleType;
    }

    public void setRecyclerId(Long recyclerId) 
    {
        this.recyclerId = recyclerId;
    }

    public Long getRecyclerId() 
    {
        return recyclerId;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }

    public void setShopCommission(BigDecimal shopCommission) 
    {
        this.shopCommission = shopCommission;
    }

    public BigDecimal getShopCommission() 
    {
        return shopCommission;
    }

    public void setRecyclerCommission(BigDecimal recyclerCommission) 
    {
        this.recyclerCommission = recyclerCommission;
    }

    public BigDecimal getRecyclerCommission() 
    {
        return recyclerCommission;
    }

    public void setCancelTime(Date cancelTime) 
    {
        this.cancelTime = cancelTime;
    }

    public Date getCancelTime() 
    {
        return cancelTime;
    }

    public void setCompleteTime(Date completeTime) 
    {
        this.completeTime = completeTime;
    }

    public Date getCompleteTime() 
    {
        return completeTime;
    }

    public void setCancelReason(String cancelReason) 
    {
        this.cancelReason = cancelReason;
    }

    public String getCancelReason() 
    {
        return cancelReason;
    }

    public void setRecycleCategory(String recycleCategory) 
    {
        this.recycleCategory = recycleCategory;
    }

    public String getRecycleCategory() 
    {
        return recycleCategory;
    }

    public void setRecycleDesc(String recycleDesc) 
    {
        this.recycleDesc = recycleDesc;
    }

    public String getRecycleDesc() 
    {
        return recycleDesc;
    }

    public void setPhotosBefore(String photosBefore) 
    {
        this.photosBefore = photosBefore;
    }

    public String getPhotosBefore() 
    {
        return photosBefore;
    }

    public void setPhotosAfter(String photosAfter) 
    {
        this.photosAfter = photosAfter;
    }

    public String getPhotosAfter() 
    {
        return photosAfter;
    }

    public void setScheduledTime(Date scheduledTime) 
    {
        this.scheduledTime = scheduledTime;
    }

    public Date getScheduledTime() 
    {
        return scheduledTime;
    }

    public void setActualTime(Date actualTime) 
    {
        this.actualTime = actualTime;
    }

    public Date getActualTime() 
    {
        return actualTime;
    }

    public void setOfferPrice(BigDecimal offerPrice) 
    {
        this.offerPrice = offerPrice;
    }

    public BigDecimal getOfferPrice() 
    {
        return offerPrice;
    }

    public void setPayAmount(BigDecimal payAmount) 
    {
        this.payAmount = payAmount;
    }

    public BigDecimal getPayAmount() 
    {
        return payAmount;
    }

    public void setPayTime(Date payTime) 
    {
        this.payTime = payTime;
    }

    public Date getPayTime() 
    {
        return payTime;
    }

    public void setPayVoucher(String payVoucher) 
    {
        this.payVoucher = payVoucher;
    }

    public String getPayVoucher() 
    {
        return payVoucher;
    }

    public void setIsPaid(Long isPaid) 
    {
        this.isPaid = isPaid;
    }

    public Long getIsPaid() 
    {
        return isPaid;
    }

    public void setIsRecyclerCommissionPaid(Long isRecyclerCommissionPaid) 
    {
        this.isRecyclerCommissionPaid = isRecyclerCommissionPaid;
    }

    public Long getIsRecyclerCommissionPaid() 
    {
        return isRecyclerCommissionPaid;
    }

    public void setRecyclerCommissionTime(Date recyclerCommissionTime) 
    {
        this.recyclerCommissionTime = recyclerCommissionTime;
    }

    public Date getRecyclerCommissionTime() 
    {
        return recyclerCommissionTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderNo", getOrderNo())
            .append("userId", getUserId())
            .append("orderType", getOrderType())
            .append("recycleType", getRecycleType())
            .append("recyclerId", getRecyclerId())
            .append("status", getStatus())
            .append("totalAmount", getTotalAmount())
            .append("shopCommission", getShopCommission())
            .append("recyclerCommission", getRecyclerCommission())
            .append("createTime", getCreateTime())
            .append("cancelTime", getCancelTime())
            .append("completeTime", getCompleteTime())
            .append("cancelReason", getCancelReason())
            .append("recycleCategory", getRecycleCategory())
            .append("recycleDesc", getRecycleDesc())
            .append("photosBefore", getPhotosBefore())
            .append("photosAfter", getPhotosAfter())
            .append("scheduledTime", getScheduledTime())
            .append("actualTime", getActualTime())
            .append("offerPrice", getOfferPrice())
            .append("payAmount", getPayAmount())
            .append("payTime", getPayTime())
            .append("payVoucher", getPayVoucher())
            .append("isPaid", getIsPaid())
            .append("isRecyclerCommissionPaid", getIsRecyclerCommissionPaid())
            .append("recyclerCommissionTime", getRecyclerCommissionTime())
            .toString();
    }
}
