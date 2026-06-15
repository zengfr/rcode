package com.recycle.web.controller.business;

import com.recycle.business.domain.THomeConfig;
import com.recycle.business.domain.THomeImg;
import com.recycle.business.service.ITHomeConfigService;
import com.recycle.business.service.ITHomeImgService;
import com.recycle.common.annotation.Log;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.core.page.TableDataInfo;
import com.recycle.common.enums.BusinessType;
import com.recycle.common.utils.poi.ExcelUtil;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 首页配置Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/homeConfig")
public class THomeConfigController extends BaseController
{
    private String prefix = "business/homeConfig";

    @Autowired
    private ITHomeConfigService tHomeConfigService;

    @Autowired
    private ITHomeImgService tHomeImgService;

    @RequiresPermissions("business:homeConfig:view")
    @GetMapping()
    public String homeConfig(ModelMap mmap)
    {
        THomeImg tHomeImg = new THomeImg();
        tHomeImg.setStatus("0");
        List<THomeImg> list = tHomeImgService.selectTHomeImgList(tHomeImg);
        mmap.put("imgList",list);
        THomeConfig tHomeConfig = new THomeConfig();
        tHomeConfig.setStatus("0");
        List<THomeConfig> configList = tHomeConfigService.selectTHomeConfigList(tHomeConfig);
        mmap.put("configList",configList);
        return prefix + "/homeConfig";
    }

    /**
     * 查询首页配置列表
     */
    @RequiresPermissions("business:homeConfig:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(THomeConfig tHomeConfig)
    {
        startPage();
        List<THomeConfig> list = tHomeConfigService.selectTHomeConfigList(tHomeConfig);
        return getDataTable(list);
    }

    /**
     * 导出首页配置列表
     */
    @Log(title = "首页配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(THomeConfig tHomeConfig)
    {
        List<THomeConfig> list = tHomeConfigService.selectTHomeConfigList(tHomeConfig);
        ExcelUtil<THomeConfig> util = new ExcelUtil<THomeConfig>(THomeConfig.class);
        return util.exportExcel(list, "首页配置数据");
    }

    /**
     * 新增首页配置
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存首页配置
     */
    @Log(title = "首页配置", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(THomeConfig tHomeConfig)
    {
        return toAjax(tHomeConfigService.insertTHomeConfig(tHomeConfig));
    }

    /**
     * 修改首页配置
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        THomeConfig tHomeConfig = tHomeConfigService.selectTHomeConfigById(id);
        mmap.put("tHomeConfig", tHomeConfig);
        return prefix + "/edit";
    }

    /**
     * 修改保存首页配置
     */
    @Log(title = "首页配置", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(THomeConfig tHomeConfig)
    {
        tHomeConfig.setUpdateBy(getLoginName());
        return toAjax(tHomeConfigService.updateTHomeConfig(tHomeConfig));
    }

    /**
     * 删除首页配置
     */
    @Log(title = "首页配置", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tHomeConfigService.deleteTHomeConfigByIds(ids));
    }
}
