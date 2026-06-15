package com.recycle.web.controller.business;

import com.recycle.business.domain.TStore;
import com.recycle.business.service.ITStoreService;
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
 * 门店信息Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/store")
public class TStoreController extends BaseController
{
    private String prefix = "business/store";

    @Autowired
    private ITStoreService tStoreService;

    @RequiresPermissions("business:store:view")
    @GetMapping()
    public String store()
    {
        return prefix + "/store";
    }

    /**
     * 查询门店信息列表
     */
    @RequiresPermissions("business:store:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TStore tStore)
    {
        startPage();
        List<TStore> list = tStoreService.selectTStoreList(tStore);
        return getDataTable(list);
    }

    /**
     * 导出门店信息列表
     */
    @RequiresPermissions("business:store:export")
    @Log(title = "门店信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TStore tStore)
    {
        List<TStore> list = tStoreService.selectTStoreList(tStore);
        ExcelUtil<TStore> util = new ExcelUtil<TStore>(TStore.class);
        return util.exportExcel(list, "门店信息数据");
    }

    /**
     * 新增门店信息
     */
    @RequiresPermissions("business:store:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存门店信息
     */
    @RequiresPermissions("business:store:add")
    @Log(title = "门店信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TStore tStore)
    {
        return toAjax(tStoreService.insertTStore(tStore));
    }

    /**
     * 修改门店信息
     */
    @RequiresPermissions("business:store:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TStore tStore = tStoreService.selectTStoreById(id);
        mmap.put("tStore", tStore);
        return prefix + "/edit";
    }

    /**
     * 修改保存门店信息
     */
    @RequiresPermissions("business:store:edit")
    @Log(title = "门店信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TStore tStore)
    {
        return toAjax(tStoreService.updateTStore(tStore));
    }

    /**
     * 删除门店信息
     */
    @RequiresPermissions("business:store:remove")
    @Log(title = "门店信息", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tStoreService.deleteTStoreByIds(ids));
    }
}
