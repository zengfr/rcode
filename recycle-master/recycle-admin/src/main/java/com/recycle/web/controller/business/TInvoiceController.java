package com.recycle.web.controller.business;

import com.recycle.business.domain.TInvoice;
import com.recycle.business.service.ITInvoiceService;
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
 * 发票信息Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/invoice")
public class TInvoiceController extends BaseController
{
    private String prefix = "business/invoice";

    @Autowired
    private ITInvoiceService tInvoiceService;

    @RequiresPermissions("business:invoice:view")
    @GetMapping()
    public String invoice()
    {
        return prefix + "/invoice";
    }

    /**
     * 查询发票信息列表
     */
    @RequiresPermissions("business:invoice:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TInvoice tInvoice)
    {
        startPage();
        List<TInvoice> list = tInvoiceService.selectTInvoiceList(tInvoice);
        return getDataTable(list);
    }

    /**
     * 导出发票信息列表
     */
    @RequiresPermissions("business:invoice:export")
    @Log(title = "发票信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TInvoice tInvoice)
    {
        List<TInvoice> list = tInvoiceService.selectTInvoiceList(tInvoice);
        ExcelUtil<TInvoice> util = new ExcelUtil<TInvoice>(TInvoice.class);
        return util.exportExcel(list, "发票信息数据");
    }

    /**
     * 新增发票信息
     */
    @RequiresPermissions("business:invoice:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存发票信息
     */
    @RequiresPermissions("business:invoice:add")
    @Log(title = "发票信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TInvoice tInvoice)
    {
        return toAjax(tInvoiceService.insertTInvoice(tInvoice));
    }

    /**
     * 修改发票信息
     */
    @RequiresPermissions("business:invoice:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TInvoice tInvoice = tInvoiceService.selectTInvoiceById(id);
        mmap.put("tInvoice", tInvoice);
        return prefix + "/edit";
    }

    /**
     * 修改保存发票信息
     */
    @RequiresPermissions("business:invoice:edit")
    @Log(title = "发票信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TInvoice tInvoice)
    {
        return toAjax(tInvoiceService.updateTInvoice(tInvoice));
    }

    /**
     * 删除发票信息
     */
    @RequiresPermissions("business:invoice:remove")
    @Log(title = "发票信息", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tInvoiceService.deleteTInvoiceByIds(ids));
    }
}
