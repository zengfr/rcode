package com.recycle.web.controller.business;

import com.recycle.business.domain.TFinanceFlow;
import com.recycle.business.service.ITFinanceFlowService;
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
 * 财务流水Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/financeFlow")
public class TFinanceFlowController extends BaseController
{
    private String prefix = "business/financeFlow";

    @Autowired
    private ITFinanceFlowService tFinanceFlowService;

    @RequiresPermissions("business:financeFlow:view")
    @GetMapping()
    public String financeFlow()
    {
        return prefix + "/financeFlow";
    }

    /**
     * 查询财务流水列表
     */
    @RequiresPermissions("business:financeFlow:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TFinanceFlow tFinanceFlow)
    {
        startPage();
        List<TFinanceFlow> list = tFinanceFlowService.selectTFinanceFlowList(tFinanceFlow);
        return getDataTable(list);
    }

    /**
     * 导出财务流水列表
     */
    @RequiresPermissions("business:financeFlow:export")
    @Log(title = "财务流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TFinanceFlow tFinanceFlow)
    {
        List<TFinanceFlow> list = tFinanceFlowService.selectTFinanceFlowList(tFinanceFlow);
        ExcelUtil<TFinanceFlow> util = new ExcelUtil<TFinanceFlow>(TFinanceFlow.class);
        return util.exportExcel(list, "财务流水数据");
    }

    /**
     * 新增财务流水
     */
    @RequiresPermissions("business:financeFlow:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存财务流水
     */
    @RequiresPermissions("business:financeFlow:add")
    @Log(title = "财务流水", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TFinanceFlow tFinanceFlow)
    {
        return toAjax(tFinanceFlowService.insertTFinanceFlow(tFinanceFlow));
    }

    /**
     * 修改财务流水
     */
    @RequiresPermissions("business:financeFlow:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TFinanceFlow tFinanceFlow = tFinanceFlowService.selectTFinanceFlowById(id);
        mmap.put("tFinanceFlow", tFinanceFlow);
        return prefix + "/edit";
    }

    /**
     * 修改保存财务流水
     */
    @RequiresPermissions("business:financeFlow:edit")
    @Log(title = "财务流水", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TFinanceFlow tFinanceFlow)
    {
        return toAjax(tFinanceFlowService.updateTFinanceFlow(tFinanceFlow));
    }

    /**
     * 删除财务流水
     */
    @RequiresPermissions("business:financeFlow:remove")
    @Log(title = "财务流水", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tFinanceFlowService.deleteTFinanceFlowByIds(ids));
    }
}
