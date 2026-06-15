package com.recycle.web.core.domain;

import com.recycle.business.domain.THomeConfig;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;

@Schema(description = "首页配置")
public class THomeConfigParam
{
    public THomeConfigParam() {
    }

    public THomeConfigParam(THomeConfig homeConfig){
        // homeConfig: 源对象, homeConfigParam: 目标对象
        BeanUtils.copyProperties(homeConfig, this);
    }

    @Schema(title = "ID")
    private Long id;

    @Schema(title = "名称")
    private String configName;

    @Schema(title = "类别")
    private String configType;

    @Schema(title = "照片路径")
    private String imgPath;

    @Schema(title = "打开方式：0内嵌，1外链")
    private String target;

    @Schema(title = "页面路径")
    private String pageUrl;

    @Schema(title = "页面内容")
    private String content;

    @Schema(title = "序号")
    private Long sort;

    @Schema(title = "状态",description ="0正常,1停用")
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setConfigName(String configName) 
    {
        this.configName = configName;
    }

    public String getConfigName() 
    {
        return configName;
    }
    public void setConfigType(String configType) 
    {
        this.configType = configType;
    }

    public String getConfigType() 
    {
        return configType;
    }
    public void setImgPath(String imgPath) 
    {
        this.imgPath = imgPath;
    }

    public String getImgPath() 
    {
        return imgPath;
    }
    public void setTarget(String target) 
    {
        this.target = target;
    }

    public String getTarget() 
    {
        return target;
    }
    public void setPageUrl(String pageUrl) 
    {
        this.pageUrl = pageUrl;
    }

    public String getPageUrl() 
    {
        return pageUrl;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setSort(Long sort) 
    {
        this.sort = sort;
    }

    public Long getSort() 
    {
        return sort;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("configName", getConfigName())
            .append("configType", getConfigType())
            .append("imgPath", getImgPath())
            .append("target", getTarget())
            .append("pageUrl", getPageUrl())
            .append("content", getContent())
            .append("sort", getSort())
            .append("status", getStatus())
            .toString();
    }

    public THomeConfig toHomeConfig(THomeConfigParam homeConfigParam){
        THomeConfig homeConfig = new THomeConfig();
        BeanUtils.copyProperties(homeConfigParam, homeConfig);
        return homeConfig;
    }
    public THomeConfigParam toHomeConfigParam(THomeConfig homeConfig){
        THomeConfigParam homeConfigParam = new THomeConfigParam();
        BeanUtils.copyProperties(homeConfig, homeConfigParam);
        return homeConfigParam;
    }
}
