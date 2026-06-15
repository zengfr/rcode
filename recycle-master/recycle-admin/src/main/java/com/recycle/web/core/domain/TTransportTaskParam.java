package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import java.util.Date;


@Schema(description = " 清运任务")
public class TTransportTaskParam
{

    @Schema(title = "任务ID")
    private Long id;

    @Schema(title = "任务编号")
    private String taskNo;

    @Schema(title = "门店ID")
    private Long storeId;

    @Schema(title = "清运人员ID")
    private Long transportStaffId;

    @Schema(title = "车辆数量")
    private Long vehicleCount;

    @Schema(title = "电瓶数量")
    private Long batteryCount;

    @Schema(title = "状态",description = " 1待清运 2清运中 3已清运")
    private Long status;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "计划清运时间")
    private Date scheduledTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "实际清运时间")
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
