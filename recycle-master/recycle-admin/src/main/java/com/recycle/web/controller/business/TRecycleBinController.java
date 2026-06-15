package com.recycle.web.controller.business;

import com.recycle.business.domain.TRecycleBin;
import com.recycle.business.service.ITRecycleBinService;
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
 * 回收箱体Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/recycleBin")
public class TRecycleBinController extends BaseController
{
    private String prefix = "business/recycleBin";

    @Autowired
    private ITRecycleBinService tRecycleBinService;

    @RequiresPermissions("business:recycleBin:view")
    @GetMapping()
    public String recycleBin()
    {
        return prefix + "/recycleBin";
    }

    /**
     * 查询回收箱体列表
     */
    @RequiresPermissions("business:recycleBin:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TRecycleBin tRecycleBin)
    {
        startPage();
        List<TRecycleBin> list = tRecycleBinService.selectTRecycleBinList(tRecycleBin);
        return getDataTable(list);
    }

    /**
     * 导出回收箱体列表
     */
    @RequiresPermissions("business:recycleBin:export")
    @Log(title = "回收箱体", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TRecycleBin tRecycleBin)
    {
        List<TRecycleBin> list = tRecycleBinService.selectTRecycleBinList(tRecycleBin);
        ExcelUtil<TRecycleBin> util = new ExcelUtil<TRecycleBin>(TRecycleBin.class);
        return util.exportExcel(list, "回收箱体数据");
    }

    /**
     * 新增回收箱体
     */
    @RequiresPermissions("business:recycleBin:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存回收箱体
     */
    @RequiresPermissions("business:recycleBin:add")
    @Log(title = "回收箱体", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TRecycleBin tRecycleBin)
    {
        return toAjax(tRecycleBinService.insertTRecycleBin(tRecycleBin));
    }

    /**
     * 修改回收箱体
     */
    @RequiresPermissions("business:recycleBin:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TRecycleBin tRecycleBin = tRecycleBinService.selectTRecycleBinById(id);
        mmap.put("tRecycleBin", tRecycleBin);
        return prefix + "/edit";
    }

    /**
     * 修改保存回收箱体
     */
    @RequiresPermissions("business:recycleBin:edit")
    @Log(title = "回收箱体", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TRecycleBin tRecycleBin)
    {
        return toAjax(tRecycleBinService.updateTRecycleBin(tRecycleBin));
    }

    /**
     * 删除回收箱体
     */
    @RequiresPermissions("business:recycleBin:remove")
    @Log(title = "回收箱体", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tRecycleBinService.deleteTRecycleBinByIds(ids));
    }
}
