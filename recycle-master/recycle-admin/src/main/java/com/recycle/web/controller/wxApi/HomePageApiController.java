package com.recycle.web.controller.wxApi;

import com.alibaba.fastjson.JSONObject;
import com.recycle.business.domain.THomeConfig;
import com.recycle.business.domain.THomeImg;
import com.recycle.business.service.ITHomeConfigService;
import com.recycle.business.service.ITHomeImgService;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.web.core.domain.THomeConfigParam;
import com.recycle.web.core.domain.THomeImgParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

import static nl.basjes.parse.useragent.analyze.NumberRangeVisitor.getList;

@Tag(name = "首页配置相关接口", description = "首页相关配置接口")
@Controller
@RequestMapping("/r2Api/home")
public class HomePageApiController {

    @Autowired
    private ITHomeImgService tHomeImgService;

    @Autowired
    private ITHomeConfigService tHomeConfigService;

    @Operation(summary = "查询首页图片")
    @GetMapping("/config")
    @ResponseBody
    public AjaxResult getHomePageConfig(THomeImgParam homeImgParam) {
        JSONObject jsonObject = new JSONObject();
        homeImgParam.setStatus("0");

        List<THomeImg> imgList = tHomeImgService.selectTHomeImgList(homeImgParam.toHomeImg(homeImgParam));
        jsonObject.put("imgList",imgList);
        THomeConfig tHomeConfig = new THomeConfig();
        tHomeConfig.setStatus("0");

        List<THomeConfig> configList = tHomeConfigService.selectTHomeConfigList(tHomeConfig);
        List<THomeConfigParam> homeConfigList = new ArrayList<>();
        for (THomeConfig hc :configList){
            THomeConfigParam homeConfigParam = new THomeConfigParam();
            homeConfigList.add(homeConfigParam.toHomeConfigParam(hc));
        }

        jsonObject.put("configList",homeConfigList);
        return AjaxResult.success("查询成功",jsonObject);
    }


    @Operation(summary = "根据id查询配置详情")
    @GetMapping("/getHomeConfig/{id}")
    @ResponseBody
    public THomeConfigParam getHomeConfig(@PathVariable("id") Long id) {
        THomeConfig homeConfig = tHomeConfigService.selectTHomeConfigById(id);
        THomeConfigParam homeConfigParam = new THomeConfigParam();
        return homeConfigParam.toHomeConfigParam(homeConfig);
    }


}
