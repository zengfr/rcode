package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.business.domain.TStore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;
import java.math.BigDecimal;
import java.util.Date;

@Schema(description = "门店信息")
public class TStoreParam
{

    @Schema(title = "门店ID")
    private Long id;

    @Schema(title = "关联用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户ID不能为空")
    private Long userId;

    @Schema(title = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "门店名称不能为空")
    private String storeName;

    @Schema(title = "门店图片")
    private String storeImg;

    @Schema(title = "品牌")
    private String brandName;

    @Schema(title = "省")
    private String province;

    @Schema(title = "市")
    private String city;

    @Schema(title = "区")
    private String district;

    @Schema(title = "详细地址")
    private String address;

    @Schema(title = "纬度")
    private BigDecimal latitude;

    @Schema(title = "经度")
    private BigDecimal longitude;

    @Schema(title = "联系人")
    private String contactName;

    @Schema(title = "联系电话")
    private String contactPhone;

    @Schema(title = "营业执照图片")
    private String businessLicense;

    @Schema(title = "营业时间")
    private String businessHours;

    @Schema(title = "状态",description ="待审核 已通过 已拒绝 已解约")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(title = "申请时间")
    private Date applyTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(title = "通过时间")
    private Date passTime;

    @Schema(title = "是否直营")
    private String isSelfOperated;

    @Schema(title = "待报价数量")
    private Long pendingCount;

    @Schema(title = "现有车辆数")
    private Long currentVehicles;

    @Schema(title = "累计成交数")
    private Long totalDealCount;

    @Schema(title = "累计成交金额")
    private BigDecimal totalDealAmount;

    @Schema(title = "累计佣金")
    private BigDecimal totalCommission;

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

    public void setStoreName(String storeName) 
    {
        this.storeName = storeName;
    }

    public String getStoreName() 
    {
        return storeName;
    }

    public void setStoreImg(String storeImg) 
    {
        this.storeImg = storeImg;
    }

    public String getStoreImg() 
    {
        return storeImg;
    }

    public void setBrandName(String brandName)
    {
        this.brandName = brandName;
    }

    public String getBrandName()
    {
        return brandName;
    }

    public void setProvince(String province) 
    {
        this.province = province;
    }

    public String getProvince() 
    {
        return province;
    }

    public void setCity(String city) 
    {
        this.city = city;
    }

    public String getCity() 
    {
        return city;
    }

    public void setDistrict(String district) 
    {
        this.district = district;
    }

    public String getDistrict() 
    {
        return district;
    }

    public void setAddress(String address) 
    {
        this.address = address;
    }

    public String getAddress() 
    {
        return address;
    }

    public void setLatitude(BigDecimal latitude) 
    {
        this.latitude = latitude;
    }

    public BigDecimal getLatitude() 
    {
        return latitude;
    }

    public void setLongitude(BigDecimal longitude) 
    {
        this.longitude = longitude;
    }

    public BigDecimal getLongitude() 
    {
        return longitude;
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

    public void setBusinessLicense(String businessLicense) 
    {
        this.businessLicense = businessLicense;
    }

    public String getBusinessLicense() 
    {
        return businessLicense;
    }

    public void setBusinessHours(String businessHours) 
    {
        this.businessHours = businessHours;
    }

    public String getBusinessHours() 
    {
        return businessHours;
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

    public void setIsSelfOperated(String isSelfOperated)
    {
        this.isSelfOperated = isSelfOperated;
    }

    public String getIsSelfOperated()
    {
        return isSelfOperated;
    }

    public void setPendingCount(Long pendingCount) 
    {
        this.pendingCount = pendingCount;
    }

    public Long getPendingCount() 
    {
        return pendingCount;
    }

    public void setCurrentVehicles(Long currentVehicles) 
    {
        this.currentVehicles = currentVehicles;
    }

    public Long getCurrentVehicles() 
    {
        return currentVehicles;
    }

    public void setTotalDealCount(Long totalDealCount) 
    {
        this.totalDealCount = totalDealCount;
    }

    public Long getTotalDealCount() 
    {
        return totalDealCount;
    }

    public void setTotalDealAmount(BigDecimal totalDealAmount) 
    {
        this.totalDealAmount = totalDealAmount;
    }

    public BigDecimal getTotalDealAmount() 
    {
        return totalDealAmount;
    }

    public void setTotalCommission(BigDecimal totalCommission) 
    {
        this.totalCommission = totalCommission;
    }

    public BigDecimal getTotalCommission() 
    {
        return totalCommission;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("storeName", getStoreName())
            .append("storeImg", getStoreImg())
            .append("brandName", getBrandName())
            .append("province", getProvince())
            .append("city", getCity())
            .append("district", getDistrict())
            .append("address", getAddress())
            .append("latitude", getLatitude())
            .append("longitude", getLongitude())
            .append("contactName", getContactName())
            .append("contactPhone", getContactPhone())
            .append("businessLicense", getBusinessLicense())
            .append("businessHours", getBusinessHours())
            .append("status", getStatus())
            .append("applyTime", getApplyTime())
            .append("passTime", getPassTime())
            .append("isSelfOperated", getIsSelfOperated())
            .append("pendingCount", getPendingCount())
            .append("currentVehicles", getCurrentVehicles())
            .append("totalDealCount", getTotalDealCount())
            .append("totalDealAmount", getTotalDealAmount())
            .append("totalCommission", getTotalCommission())
            .toString();
    }

    public TStore toStore(TStoreParam storeParam){
        TStore store = new TStore();
        BeanUtils.copyProperties(storeParam,store);
        return store;
    }

    public TStoreParam toStoreParam(TStore store){
        TStoreParam storeParam = new TStoreParam();
        BeanUtils.copyProperties(store,storeParam);
        return storeParam;
    }
}
