package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 门店信息对象 t_store
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TStore extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 门店ID */
    private Long id;

    private Long userId;

    @Excel(name = "门店名称")
    private String storeName;

    @Excel(name = "公众号openid")
    private String gzhOpenId;

    /** 门店图片 */
    private String storeImg;

    @Excel(name = "品牌")
    private String brandName;

    @Excel(name = "省")
    private String province;

    @Excel(name = "市")
    private String city;

    @Excel(name = "区")
    private String district;

    @Excel(name = "详细地址")
    private String address;

    @Excel(name = "纬度")
    private BigDecimal latitude;

    @Excel(name = "经度")
    private BigDecimal longitude;

    @Excel(name = "联系人")
    private String contactName;

    @Excel(name = "联系电话")
    private String contactPhone;

    @Excel(name = "营业执照图片")
    private String businessLicense;

    @Excel(name = "营业时间")
    private String businessHours;

    /** 状态：待审核 已通过 已拒绝 已解约 */
    @Excel(name = "状态")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "通过时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date passTime;

    @Excel(name = "是否直营")
    private String isSelfOperated;

    @Excel(name = "待报价数量")
    private Long pendingCount;

    @Excel(name = "现有车辆数")
    private Long currentVehicles;

    @Excel(name = "累计成交数")
    private Long totalDealCount;

    @Excel(name = "累计成交金额")
    private BigDecimal totalDealAmount;

    @Excel(name = "累计佣金")
    private BigDecimal totalCommission;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public String getGzhOpenId() {
        return gzhOpenId;
    }

    public void setGzhOpenId(String gzhOpenId) {
        this.gzhOpenId = gzhOpenId;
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
            .append("gzhOpenId", getGzhOpenId())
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
            .append("createTime", getCreateTime())
            .toString();
    }
}
