package com.recycle.web.controller.business;

import com.recycle.business.domain.TSalesman;
import com.recycle.business.service.ITSalesmanService;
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
 * 业务员Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/salesman")
public class TSalesmanController extends BaseController
{
    private String prefix = "business/salesman";

    @Autowired
    private ITSalesmanService tSalesmanService;

    @RequiresPermissions("business:salesman:view")
    @GetMapping()
    public String salesman()
    {
        return prefix + "/salesman";
    }

    /**
     * 查询业务员列表
     */
    @RequiresPermissions("business:salesman:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TSalesman tSalesman)
    {
        startPage();
        List<TSalesman> list = tSalesmanService.selectTSalesmanList(tSalesman);
        return getDataTable(list);
    }

    /**
     * 导出业务员列表
     */
    @RequiresPermissions("business:salesman:export")
    @Log(title = "业务员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TSalesman tSalesman)
    {
        List<TSalesman> list = tSalesmanService.selectTSalesmanList(tSalesman);
        ExcelUtil<TSalesman> util = new ExcelUtil<TSalesman>(TSalesman.class);
        return util.exportExcel(list, "业务员数据");
    }

    /**
     * 新增业务员
     */
    @RequiresPermissions("business:salesman:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存业务员
     */
    @RequiresPermissions("business:salesman:add")
    @Log(title = "业务员", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TSalesman tSalesman)
    {
        return toAjax(tSalesmanService.insertTSalesman(tSalesman));
    }

    /**
     * 修改业务员
     */
    @RequiresPermissions("business:salesman:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TSalesman tSalesman = tSalesmanService.selectTSalesmanById(id);
        mmap.put("tSalesman", tSalesman);
        return prefix + "/edit";
    }

    /**
     * 修改保存业务员
     */
    @RequiresPermissions("business:salesman:edit")
    @Log(title = "业务员", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TSalesman tSalesman)
    {
        return toAjax(tSalesmanService.updateTSalesman(tSalesman));
    }

    /**
     * 删除业务员
     */
    @RequiresPermissions("business:salesman:remove")
    @Log(title = "业务员", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tSalesmanService.deleteTSalesmanByIds(ids));
    }
}
