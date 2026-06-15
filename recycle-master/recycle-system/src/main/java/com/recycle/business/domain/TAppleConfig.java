package com.recycle.business.domain;

import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 小程序配置对象 t_apple_config
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TAppleConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 参数ID */
    private Long id;

    /** 参数键 */
    @Excel(name = "参数键")
    private String configKey;

    /** 参数值 */
    @Excel(name = "参数值")
    private String configValue;

    /** 参数描述 */
    @Excel(name = "参数描述")
    private String configDesc;

    /** 参数类型 */
    @Excel(name = "参数类型")
    private String configType;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setConfigKey(String configKey) 
    {
        this.configKey = configKey;
    }

    public String getConfigKey() 
    {
        return configKey;
    }

    public void setConfigValue(String configValue) 
    {
        this.configValue = configValue;
    }

    public String getConfigValue() 
    {
        return configValue;
    }

    public void setConfigDesc(String configDesc) 
    {
        this.configDesc = configDesc;
    }

    public String getConfigDesc() 
    {
        return configDesc;
    }

    public void setConfigType(String configType) 
    {
        this.configType = configType;
    }

    public String getConfigType() 
    {
        return configType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("configKey", getConfigKey())
            .append("configValue", getConfigValue())
            .append("configDesc", getConfigDesc())
            .append("configType", getConfigType())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
