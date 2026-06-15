package com.recycle.web.core.domain;

import com.recycle.business.domain.THomeImg;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;


@Schema(description = "首页图片")
public class THomeImgParam
{

    @Schema(title = "id")
    private Long id;

    @Schema(title = "照片路径")
    private String imgName;

    @Schema(title = "照片路径")
    private String imgPath;

    @Schema(title = "图片类型")
    private String imgType;

    @Schema(title = "序号")
    private Long sort;

    @Schema(title = "状态",description ="0=正常,1=停用")
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setImgName(String imgName)
    {
        this.imgName = imgName;
    }

    public String getImgName()
    {
        return imgName;
    }
    public void setImgPath(String imgPath) 
    {
        this.imgPath = imgPath;
    }

    public String getImgPath() 
    {
        return imgPath;
    }
    public void setImgType(String imgType) 
    {
        this.imgType = imgType;
    }

    public String getImgType() 
    {
        return imgType;
    }
    public void setSort(Long sort) 
    {
        this.sort = sort;
    }

    public Long getSort() 
    {
        return sort;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("imgName", getImgName())
            .append("imgPath", getImgPath())
            .append("imgType", getImgType())
            .append("sort", getSort())
            .append("status", getStatus())
            .toString();
    }

    public THomeImg toHomeImg(THomeImgParam homeImgParam){
        THomeImg homeImg = new THomeImg();
        BeanUtils.copyProperties(homeImgParam,homeImg);
        return homeImg;
    }
    public THomeImgParam toHomeImgParam(THomeImg homeImg){
        THomeImgParam homeImgParam = new THomeImgParam();
        BeanUtils.copyProperties(homeImg,homeImgParam);
        return homeImgParam;
    }
}
