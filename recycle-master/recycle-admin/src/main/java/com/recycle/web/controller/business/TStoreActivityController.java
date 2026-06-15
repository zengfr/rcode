package com.recycle.web.controller.business;

import com.recycle.business.domain.TStoreActivity;
import com.recycle.business.service.ITStoreActivityService;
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
 * 商家活动Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/storeActivity")
public class TStoreActivityController extends BaseController
{
    private String prefix = "business/storeActivity";

    @Autowired
    private ITStoreActivityService tStoreActivityService;

    @RequiresPermissions("business:storeActivity:view")
    @GetMapping()
    public String storeActivity()
    {
        return prefix + "/storeActivity";
    }

    /**
     * 查询商家活动列表
     */
    @RequiresPermissions("business:storeActivity:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TStoreActivity tStoreActivity)
    {
        startPage();
        List<TStoreActivity> list = tStoreActivityService.selectTStoreActivityList(tStoreActivity);
        return getDataTable(list);
    }

    /**
     * 导出商家活动列表
     */
    @RequiresPermissions("business:storeActivity:export")
    @Log(title = "商家活动", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TStoreActivity tStoreActivity)
    {
        List<TStoreActivity> list = tStoreActivityService.selectTStoreActivityList(tStoreActivity);
        ExcelUtil<TStoreActivity> util = new ExcelUtil<TStoreActivity>(TStoreActivity.class);
        return util.exportExcel(list, "商家活动数据");
    }

    /**
     * 新增商家活动
     */
    @RequiresPermissions("business:storeActivity:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存商家活动
     */
    @RequiresPermissions("business:storeActivity:add")
    @Log(title = "商家活动", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TStoreActivity tStoreActivity)
    {
        return toAjax(tStoreActivityService.insertTStoreActivity(tStoreActivity));
    }

    /**
     * 修改商家活动
     */
    @RequiresPermissions("business:storeActivity:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TStoreActivity tStoreActivity = tStoreActivityService.selectTStoreActivityById(id);
        mmap.put("tStoreActivity", tStoreActivity);
        return prefix + "/edit";
    }

    /**
     * 修改保存商家活动
     */
    @RequiresPermissions("business:storeActivity:edit")
    @Log(title = "商家活动", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TStoreActivity tStoreActivity)
    {
        return toAjax(tStoreActivityService.updateTStoreActivity(tStoreActivity));
    }

    /**
     * 删除商家活动
     */
    @RequiresPermissions("business:storeActivity:remove")
    @Log(title = "商家活动", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tStoreActivityService.deleteTStoreActivityByIds(ids));
    }
}
