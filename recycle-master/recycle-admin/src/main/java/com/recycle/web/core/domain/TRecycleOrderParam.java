package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.business.domain.TRecycleOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Schema(description = "回收订单")
public class TRecycleOrderParam
{

    @Schema(title = "回收ID")
    private Long id;

    @Schema(title = "订单号")
    private String orderNo;

    @Schema(title = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户ID不能为空")
    private Long userId;

    @Schema(title = "订单类型",description ="1废品 2旧设备 3报废机动车 4清旧货物")
    private Long orderType;

    @Schema(title = "回收类型",description ="废品类型/设备类")
    private String recycleType;

    @Schema(title = "回收员ID")
    private Long recyclerId;

    @Schema(title = "状态",description ="1待接单 2待上门 3已完成 4已取消")
    private Long status;

    @Schema(title = "成交金额")
    private BigDecimal totalAmount;

    @Schema(title = "商家佣金")
    private BigDecimal shopCommission;

    @Schema(title = "回收员佣金")
    private BigDecimal recyclerCommission;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "取消时间")
    private Date cancelTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "完成时间")
    private Date completeTime;

    @Schema(title = "取消原因")
    private String cancelReason;

    @Schema(title = "回收类别")
    private String recycleCategory;

    @Schema(title = "回收描述")
    private String recycleDesc;

    @Schema(title = "回收前照片")
    private String photosBefore;

    @Schema(title = "回收后照片")
    private String photosAfter;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "预约上门时间")
    private Date scheduledTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "实际上门时间")
    private Date actualTime;

    @Schema(title = "回收员报价")
    private BigDecimal offerPrice;

    @Schema(title = "打款金额")
    private BigDecimal payAmount;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "打款时间")
    private Date payTime;

    @Schema(title = "打款凭证")
    private String payVoucher;

    @Schema(title = "是否已打款",description ="0否 1是")
    private Long isPaid;

    @Schema(title = "回收员佣金是否发放",description ="0否 1是")
    private Long isRecyclerCommissionPaid;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "回收员佣金发放时间")
    private Date recyclerCommissionTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "创建时间")
    private Date createTime;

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

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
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

    public TRecycleOrder toRecycleOrder(TRecycleOrderParam recycleOrderParam){
        TRecycleOrder recycleOrder = new TRecycleOrder();
        BeanUtils.copyProperties(recycleOrderParam,recycleOrder);
        return recycleOrder;
    }

    public TRecycleOrderParam toRecycleOrderParam(TRecycleOrder recycleOrder){
        TRecycleOrderParam recycleOrderParam = new TRecycleOrderParam();
        BeanUtils.copyProperties(recycleOrder,recycleOrderParam);
        return recycleOrderParam;
    }

    public List<TRecycleOrderParam> toRecycleOrderParamList(List<TRecycleOrder> list){
        List<TRecycleOrderParam> resultList = new ArrayList<>();
        if(list != null && !list.isEmpty()){
            for(TRecycleOrder item : list){
                resultList.add(toRecycleOrderParam(item));
            }
        }
        return resultList;
    }
}
