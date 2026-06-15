package com.recycle.web.controller.business;

import com.recycle.business.domain.TAppleConfig;
import com.recycle.business.service.ITAppleConfigService;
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
 * 小程序配置Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/appleConfig")
public class TAppleConfigController extends BaseController
{
    private String prefix = "business/appleConfig";

    @Autowired
    private ITAppleConfigService tAppleConfigService;

    @RequiresPermissions("business:appleConfig:view")
    @GetMapping()
    public String appleConfig()
    {
        return prefix + "/appleConfig";
    }

    /**
     * 查询小程序配置列表
     */
    @RequiresPermissions("business:appleConfig:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TAppleConfig tAppleConfig)
    {
        startPage();
        List<TAppleConfig> list = tAppleConfigService.selectTAppleConfigList(tAppleConfig);
        return getDataTable(list);
    }

    /**
     * 导出小程序配置列表
     */
    @RequiresPermissions("business:appleConfig:export")
    @Log(title = "小程序配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TAppleConfig tAppleConfig)
    {
        List<TAppleConfig> list = tAppleConfigService.selectTAppleConfigList(tAppleConfig);
        ExcelUtil<TAppleConfig> util = new ExcelUtil<TAppleConfig>(TAppleConfig.class);
        return util.exportExcel(list, "小程序配置数据");
    }

    /**
     * 新增小程序配置
     */
    @RequiresPermissions("business:appleConfig:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存小程序配置
     */
    @RequiresPermissions("business:appleConfig:add")
    @Log(title = "小程序配置", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TAppleConfig tAppleConfig)
    {
        return toAjax(tAppleConfigService.insertTAppleConfig(tAppleConfig));
    }

    /**
     * 修改小程序配置
     */
    @RequiresPermissions("business:appleConfig:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TAppleConfig tAppleConfig = tAppleConfigService.selectTAppleConfigById(id);
        mmap.put("tAppleConfig", tAppleConfig);
        return prefix + "/edit";
    }

    /**
     * 修改保存小程序配置
     */
    @RequiresPermissions("business:appleConfig:edit")
    @Log(title = "小程序配置", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TAppleConfig tAppleConfig)
    {
        return toAjax(tAppleConfigService.updateTAppleConfig(tAppleConfig));
    }

    /**
     * 删除小程序配置
     */
    @RequiresPermissions("business:appleConfig:remove")
    @Log(title = "小程序配置", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tAppleConfigService.deleteTAppleConfigByIds(ids));
    }
}
