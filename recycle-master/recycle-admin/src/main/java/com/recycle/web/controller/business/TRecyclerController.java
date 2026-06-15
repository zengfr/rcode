package com.recycle.web.controller.business;

import com.recycle.business.domain.TRecycler;
import com.recycle.business.service.ITRecyclerService;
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
 * 回收员Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/recycler")
public class TRecyclerController extends BaseController
{
    private String prefix = "business/recycler";

    @Autowired
    private ITRecyclerService tRecyclerService;

    @RequiresPermissions("business:recycler:view")
    @GetMapping()
    public String recycler()
    {
        return prefix + "/recycler";
    }

    /**
     * 查询回收员列表
     */
    @RequiresPermissions("business:recycler:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TRecycler tRecycler)
    {
        startPage();
        List<TRecycler> list = tRecyclerService.selectTRecyclerList(tRecycler);
        return getDataTable(list);
    }

    /**
     * 导出回收员列表
     */
    @RequiresPermissions("business:recycler:export")
    @Log(title = "回收员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TRecycler tRecycler)
    {
        List<TRecycler> list = tRecyclerService.selectTRecyclerList(tRecycler);
        ExcelUtil<TRecycler> util = new ExcelUtil<TRecycler>(TRecycler.class);
        return util.exportExcel(list, "回收员数据");
    }

    /**
     * 新增回收员
     */
    @RequiresPermissions("business:recycler:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存回收员
     */
    @RequiresPermissions("business:recycler:add")
    @Log(title = "回收员", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TRecycler tRecycler)
    {
        return toAjax(tRecyclerService.insertTRecycler(tRecycler));
    }

    /**
     * 修改回收员
     */
    @RequiresPermissions("business:recycler:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TRecycler tRecycler = tRecyclerService.selectTRecyclerById(id);
        mmap.put("tRecycler", tRecycler);
        return prefix + "/edit";
    }

    /**
     * 修改保存回收员
     */
    @RequiresPermissions("business:recycler:edit")
    @Log(title = "回收员", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TRecycler tRecycler)
    {
        return toAjax(tRecyclerService.updateTRecycler(tRecycler));
    }

    /**
     * 删除回收员
     */
    @RequiresPermissions("business:recycler:remove")
    @Log(title = "回收员", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tRecyclerService.deleteTRecyclerByIds(ids));
    }
}
