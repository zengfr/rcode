package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 回收箱体对象 t_recycle_bin
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TRecycleBin extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 箱体ID */
    private Long id;

    /** 箱体编号 */
    @Excel(name = "箱体编号")
    private String binNo;

    /** 箱体名称 */
    @Excel(name = "箱体名称")
    private String binName;

    /** 箱体类型：1废纸 2废金属 3废塑料 4其他 */
    @Excel(name = "箱体类型：1废纸 2废金属 3废塑料 4其他")
    private Long binType;

    /** 省 */
    @Excel(name = "省")
    private String province;

    /** 市 */
    @Excel(name = "市")
    private String city;

    /** 区 */
    @Excel(name = "区")
    private String district;

    /** 详细地址 */
    @Excel(name = "详细地址")
    private String address;

    /** 纬度 */
    @Excel(name = "纬度")
    private BigDecimal latitude;

    /** 经度 */
    @Excel(name = "经度")
    private BigDecimal longitude;

    /** 状态：1正常 0维护 2已满 */
    @Excel(name = "状态：1正常 0维护 2已满")
    private Long status;

    /** 容量（千克） */
    @Excel(name = "容量", readConverterExp = "千=克")
    private BigDecimal capacity;

    /** 当前负载（千克） */
    @Excel(name = "当前负载", readConverterExp = "千=克")
    private BigDecimal currentLoad;

    /** 上次收集时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "上次收集时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lastCollectionTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBinNo(String binNo) 
    {
        this.binNo = binNo;
    }

    public String getBinNo() 
    {
        return binNo;
    }

    public void setBinName(String binName) 
    {
        this.binName = binName;
    }

    public String getBinName() 
    {
        return binName;
    }

    public void setBinType(Long binType) 
    {
        this.binType = binType;
    }

    public Long getBinType() 
    {
        return binType;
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

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setCapacity(BigDecimal capacity) 
    {
        this.capacity = capacity;
    }

    public BigDecimal getCapacity() 
    {
        return capacity;
    }

    public void setCurrentLoad(BigDecimal currentLoad) 
    {
        this.currentLoad = currentLoad;
    }

    public BigDecimal getCurrentLoad() 
    {
        return currentLoad;
    }

    public void setLastCollectionTime(Date lastCollectionTime) 
    {
        this.lastCollectionTime = lastCollectionTime;
    }

    public Date getLastCollectionTime() 
    {
        return lastCollectionTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("binNo", getBinNo())
            .append("binName", getBinName())
            .append("binType", getBinType())
            .append("province", getProvince())
            .append("city", getCity())
            .append("district", getDistrict())
            .append("address", getAddress())
            .append("latitude", getLatitude())
            .append("longitude", getLongitude())
            .append("status", getStatus())
            .append("capacity", getCapacity())
            .append("currentLoad", getCurrentLoad())
            .append("lastCollectionTime", getLastCollectionTime())
            .append("createTime", getCreateTime())
            .toString();
    }
}
