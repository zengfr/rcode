package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.business.domain.TOrderVehicle;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Schema(description = "电动车订单")
public class TOrderVehicleParam
{

    @Schema(title = "订单ID")
    private Long id;

    @Schema(title = "订单号")
    private String orderNo;

    @Schema(title = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户ID不能为空")
    private Long userId;

    @Schema(title = "门店ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "门店ID不能为空")
    private Long storeId;

    @Schema(title = "状态",description ="1待接单 2待上门 3待确认价格 4已成交 5待打款 6已完成 7已取消")
    private Long status;

    @Schema(title = "成交金额")
    private BigDecimal totalAmount;

    @Schema(title = "商家佣金")
    private BigDecimal shopCommission;

    @Schema(title = "回收员佣金")
    private BigDecimal recyclerCommission;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(title = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(title = "取消时间")
    private Date cancelTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(title = "完成时间")
    private Date completeTime;

    @Schema(title = "取消原因")
    private String cancelReason;

    @Schema(title = "车架号")
    private String frameNo;

    @Schema(title = "车辆类型",description ="6=电瓶/5电瓶等")
    private String vehicleType;

    @Schema(title = "电池类型", description ="铅酸/锂电" )
    private String batteryType;

    @Schema(title = "电池数量")
    private Long batteryCount;

    @Schema(title = "车辆照片")
    private String vehiclePhotos;

    @Schema(title = "门店报价")
    private BigDecimal offerPrice;

    @Schema(title = "实际打款金额")
    private BigDecimal payAmount;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "打款时间")
    private Date payTime;

    @Schema(title = "打款凭证")
    private String payVoucher;

    @Schema(title = "发票凭证")
    private String invoiceVoucher;

    @Schema(title = "是否已打款 0否 1是")
    private Long isPaid;

    @Schema(title = "商家佣金是否发放 0否 1是")
    private Long isShopCommissionPaid;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "商家佣金发放时间")
    private Date shopCommissionTime;

    @Schema(title = "回收员佣金是否发放 0否 1是")
    private Long isRecyclerCommissionPaid;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "回收员佣金发放时间")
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

    public void setCreateTime(Date createTime) 
    {
        this.createTime = createTime;
    }

    public Date getCreateTime() 
    {
        return createTime;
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

    public TOrderVehicle toOrderVehicle(TOrderVehicleParam orderVehicleParam){
        TOrderVehicle orderVehicle = new TOrderVehicle();
        BeanUtils.copyProperties(orderVehicleParam,orderVehicle);
        return orderVehicle;
    }

    public TOrderVehicleParam toOrderVehicleParam(TOrderVehicle orderVehicle){
        TOrderVehicleParam orderVehicleParam = new TOrderVehicleParam();
        BeanUtils.copyProperties(orderVehicle,orderVehicleParam);
        return orderVehicleParam;
    }

    public List<TOrderVehicleParam> toOrderVehicleParamList(List<TOrderVehicle> list){
        List<TOrderVehicleParam> resultList = new ArrayList<>();
        if(list != null && !list.isEmpty()){
            for(TOrderVehicle item : list){
                resultList.add(toOrderVehicleParam(item));
            }
        }
        return resultList;
    }
}
