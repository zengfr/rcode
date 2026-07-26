package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 电动车订单对象 t_order_vehicle
 * 
 * @author recycle
 * @date 2026-01-12
 */
public class TOrderVehicle extends BaseEntity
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

    /** 门店ID */
    @Excel(name = "门店ID")
    private Long storeId;

    /** 状态：1待接单 2待上门 3待确认价格 4已成交 5待打款 6已完成 7已取消 */
    @Excel(name = "状态：1待接单 2待上门 3待确认价格 4已成交 5待打款 6已完成 7已取消")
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
    @Excel(name = "取消时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ssd")
    private Date cancelTime;

    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date completeTime;

    /** 取消原因 */
    @Excel(name = "取消原因")
    private String cancelReason;

    /** 车架号 */
    @Excel(name = "车架号")
    private String frameNo;

    /** 车辆类型（6电瓶/5电瓶等） */
    @Excel(name = "车辆类型", readConverterExp = "6=电瓶/5电瓶等")
    private String vehicleType;

    /** 电池类型（铅酸/锂电） */
    @Excel(name = "电池类型", readConverterExp = "铅=酸/锂电")
    private String batteryType;

    /** 电池数量 */
    @Excel(name = "电池数量")
    private Long batteryCount;

    /** 车辆照片JSON数组 */
    @Excel(name = "车辆照片JSON数组")
    private String vehiclePhotos;

    /** 门店报价 */
    @Excel(name = "门店报价")
    private BigDecimal offerPrice;

    /** 实际打款金额 */
    @Excel(name = "实际打款金额")
    private BigDecimal payAmount;

    /** 打款时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "打款时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date payTime;

    /** 打款凭证 */
    @Excel(name = "打款凭证")
    private String payVoucher;

    /** 发票凭证 */
    @Excel(name = "发票凭证")
    private String invoiceVoucher;

    /** 是否已打款 0否 1是 */
    @Excel(name = "是否已打款 0否 1是")
    private Long isPaid;

    /** 商家佣金是否发放 0否 1是 */
    @Excel(name = "商家佣金是否发放 0否 1是")
    private Long isShopCommissionPaid;

    /** 商家佣金发放时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "商家佣金发放时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date shopCommissionTime;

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

    public void setStoreId(Long storeId) 
    {
        this.storeId = storeId;
    }

    public Long getStoreId() 
    {
        return storeId;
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

    public void setFrameNo(String frameNo) 
    {
        this.frameNo = frameNo;
    }

    public String getFrameNo() 
    {
        return frameNo;
    }

    public void setVehicleType(String vehicleType) 
    {
        this.vehicleType = vehicleType;
    }

    public String getVehicleType() 
    {
        return vehicleType;
    }

    public void setBatteryType(String batteryType) 
    {
        this.batteryType = batteryType;
    }

    public String getBatteryType() 
    {
        return batteryType;
    }

    public void setBatteryCount(Long batteryCount) 
    {
        this.batteryCount = batteryCount;
    }

    public Long getBatteryCount() 
    {
        return batteryCount;
    }

    public void setVehiclePhotos(String vehiclePhotos) 
    {
        this.vehiclePhotos = vehiclePhotos;
    }

    public String getVehiclePhotos() 
    {
        return vehiclePhotos;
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

    public void setInvoiceVoucher(String invoiceVoucher) 
    {
        this.invoiceVoucher = invoiceVoucher;
    }

    public String getInvoiceVoucher() 
    {
        return invoiceVoucher;
    }

    public void setIsPaid(Long isPaid) 
    {
        this.isPaid = isPaid;
    }

    public Long getIsPaid() 
    {
        return isPaid;
    }

    public void setIsShopCommissionPaid(Long isShopCommissionPaid) 
    {
        this.isShopCommissionPaid = isShopCommissionPaid;
    }

    public Long getIsShopCommissionPaid() 
    {
        return isShopCommissionPaid;
    }

    public void setShopCommissionTime(Date shopCommissionTime) 
    {
        this.shopCommissionTime = shopCommissionTime;
    }

    public Date getShopCommissionTime() 
    {
        return shopCommissionTime;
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
            .append("storeId", getStoreId())
            .append("status", getStatus())
            .append("totalAmount", getTotalAmount())
            .append("shopCommission", getShopCommission())
            .append("recyclerCommission", getRecyclerCommission())
            .append("createTime", getCreateTime())
            .append("cancelTime", getCancelTime())
            .append("completeTime", getCompleteTime())
            .append("cancelReason", getCancelReason())
            .append("frameNo", getFrameNo())
            .append("vehicleType", getVehicleType())
            .append("batteryType", getBatteryType())
            .append("batteryCount", getBatteryCount())
            .append("vehiclePhotos", getVehiclePhotos())
            .append("offerPrice", getOfferPrice())
            .append("payAmount", getPayAmount())
            .append("payTime", getPayTime())
            .append("payVoucher", getPayVoucher())
            .append("invoiceVoucher", getInvoiceVoucher())
            .append("isPaid", getIsPaid())
            .append("isShopCommissionPaid", getIsShopCommissionPaid())
            .append("shopCommissionTime", getShopCommissionTime())
            .append("isRecyclerCommissionPaid", getIsRecyclerCommissionPaid())
            .append("recyclerCommissionTime", getRecyclerCommissionTime())
            .toString();
    }
}
