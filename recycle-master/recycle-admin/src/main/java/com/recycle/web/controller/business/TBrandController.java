package com.recycle.web.controller.business;

import com.recycle.business.domain.TBrand;
import com.recycle.business.service.ITBrandService;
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
 * 品牌Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/brand")
public class TBrandController extends BaseController
{
    private String prefix = "business/brand";

    @Autowired
    private ITBrandService tBrandService;

    @RequiresPermissions("business:brand:view")
    @GetMapping()
    public String brand()
    {
        return prefix + "/brand";
    }

    /**
     * 查询品牌列表
     */
    @RequiresPermissions("business:brand:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TBrand tBrand)
    {
        startPage();
        List<TBrand> list = tBrandService.selectTBrandList(tBrand);
        return getDataTable(list);
    }

    /**
     * 导出品牌列表
     */
    @RequiresPermissions("business:brand:export")
    @Log(title = "品牌", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TBrand tBrand)
    {
        List<TBrand> list = tBrandService.selectTBrandList(tBrand);
        ExcelUtil<TBrand> util = new ExcelUtil<TBrand>(TBrand.class);
        return util.exportExcel(list, "品牌数据");
    }

    /**
     * 新增品牌
     */
    @RequiresPermissions("business:brand:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存品牌
     */
    @RequiresPermissions("business:brand:add")
    @Log(title = "品牌", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TBrand tBrand)
    {
        return toAjax(tBrandService.insertTBrand(tBrand));
    }

    /**
     * 修改品牌
     */
    @RequiresPermissions("business:brand:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TBrand tBrand = tBrandService.selectTBrandById(id);
        mmap.put("tBrand", tBrand);
        return prefix + "/edit";
    }

    /**
     * 修改保存品牌
     */
    @RequiresPermissions("business:brand:edit")
    @Log(title = "品牌", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TBrand tBrand)
    {
        return toAjax(tBrandService.updateTBrand(tBrand));
    }

    /**
     * 删除品牌
     */
    @RequiresPermissions("business:brand:remove")
    @Log(title = "品牌", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tBrandService.deleteTBrandByIds(ids));
    }

    @Log(title = "品牌_状态修改", businessType = BusinessType.UPDATE)
    @RequiresPermissions("business:brand:edit")
    @PostMapping("/changeStatus")
    @ResponseBody
    public AjaxResult changeStatus(TBrand tBrand)
    {
        return toAjax(tBrandService.updateTBrand(tBrand));
    }
}
