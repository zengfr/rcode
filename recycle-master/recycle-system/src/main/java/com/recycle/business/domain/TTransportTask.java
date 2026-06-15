package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 清运任务对象 t_transport_task
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TTransportTask extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 任务ID */
    private Long id;

    /** 任务编号 */
    @Excel(name = "任务编号")
    private String taskNo;

    /** 门店ID */
    @Excel(name = "门店ID")
    private Long storeId;

    /** 清运人员ID */
    @Excel(name = "清运人员ID")
    private Long transportStaffId;

    /** 车辆数量 */
    @Excel(name = "车辆数量")
    private Long vehicleCount;

    /** 电瓶数量 */
    @Excel(name = "电瓶数量")
    private Long batteryCount;

    /** 状态：1待清运 2清运中 3已清运 */
    @Excel(name = "状态：1待清运 2清运中 3已清运")
    private Long status;

    /** 计划清运时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "计划清运时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date scheduledTime;

    /** 实际清运时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "实际清运时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date actualTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setTaskNo(String taskNo) 
    {
        this.taskNo = taskNo;
    }

    public String getTaskNo() 
    {
        return taskNo;
    }

    public void setStoreId(Long storeId) 
    {
        this.storeId = storeId;
    }

    public Long getStoreId() 
    {
        return storeId;
    }

    public void setTransportStaffId(Long transportStaffId) 
    {
        this.transportStaffId = transportStaffId;
    }

    public Long getTransportStaffId() 
    {
        return transportStaffId;
    }

    public void setVehicleCount(Long vehicleCount) 
    {
        this.vehicleCount = vehicleCount;
    }

    public Long getVehicleCount() 
    {
        return vehicleCount;
    }

    public void setBatteryCount(Long batteryCount) 
    {
        this.batteryCount = batteryCount;
    }

    public Long getBatteryCount() 
    {
        return batteryCount;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("taskNo", getTaskNo())
            .append("storeId", getStoreId())
            .append("transportStaffId", getTransportStaffId())
            .append("vehicleCount", getVehicleCount())
            .append("batteryCount", getBatteryCount())
            .append("status", getStatus())
            .append("scheduledTime", getScheduledTime())
            .append("actualTime", getActualTime())
            .append("createTime", getCreateTime())
            .toString();
    }
}
