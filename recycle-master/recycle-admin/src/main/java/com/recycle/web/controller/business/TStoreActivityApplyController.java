package com.recycle.web.controller.business;

import com.recycle.business.domain.TStoreActivityApply;
import com.recycle.business.service.ITStoreActivityApplyService;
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
 * 商家报名Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/storeActivityApply")
public class TStoreActivityApplyController extends BaseController
{
    private String prefix = "business/storeActivityApply";

    @Autowired
    private ITStoreActivityApplyService tStoreActivityApplyService;

    @RequiresPermissions("business:storeActivityApply:view")
    @GetMapping()
    public String storeActivityApply()
    {
        return prefix + "/storeActivityApply";
    }

    /**
     * 查询商家报名列表
     */
    @RequiresPermissions("business:storeActivityApply:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TStoreActivityApply tStoreActivityApply)
    {
        startPage();
        List<TStoreActivityApply> list = tStoreActivityApplyService.selectTStoreActivityApplyList(tStoreActivityApply);
        return getDataTable(list);
    }

    /**
     * 导出商家报名列表
     */
    @RequiresPermissions("business:storeActivityApply:export")
    @Log(title = "商家报名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TStoreActivityApply tStoreActivityApply)
    {
        List<TStoreActivityApply> list = tStoreActivityApplyService.selectTStoreActivityApplyList(tStoreActivityApply);
        ExcelUtil<TStoreActivityApply> util = new ExcelUtil<TStoreActivityApply>(TStoreActivityApply.class);
        return util.exportExcel(list, "商家报名数据");
    }

    /**
     * 新增商家报名
     */
    @RequiresPermissions("business:storeActivityApply:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存商家报名
     */
    @RequiresPermissions("business:storeActivityApply:add")
    @Log(title = "商家报名", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TStoreActivityApply tStoreActivityApply)
    {
        return toAjax(tStoreActivityApplyService.insertTStoreActivityApply(tStoreActivityApply));
    }

    /**
     * 修改商家报名
     */
    @RequiresPermissions("business:storeActivityApply:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TStoreActivityApply tStoreActivityApply = tStoreActivityApplyService.selectTStoreActivityApplyById(id);
        mmap.put("tStoreActivityApply", tStoreActivityApply);
        return prefix + "/edit";
    }

    /**
     * 修改保存商家报名
     */
    @RequiresPermissions("business:storeActivityApply:edit")
    @Log(title = "商家报名", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TStoreActivityApply tStoreActivityApply)
    {
        return toAjax(tStoreActivityApplyService.updateTStoreActivityApply(tStoreActivityApply));
    }

    /**
     * 删除商家报名
     */
    @RequiresPermissions("business:storeActivityApply:remove")
    @Log(title = "商家报名", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tStoreActivityApplyService.deleteTStoreActivityApplyByIds(ids));
    }
}
