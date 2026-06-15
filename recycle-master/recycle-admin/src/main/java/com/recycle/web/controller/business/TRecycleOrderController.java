package com.recycle.web.controller.business;

import com.recycle.business.domain.TRecycleOrder;
import com.recycle.business.service.ITRecycleOrderService;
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
 * 回收订单Controller
 * 
 * @author recycle
 * @date 2026-01-12
 */
@Controller
@RequestMapping("/business/recycleOrder")
public class TRecycleOrderController extends BaseController
{
    private String prefix = "business/recycleOrder";

    @Autowired
    private ITRecycleOrderService tRecycleOrderService;

    @RequiresPermissions("business:recycleOrder:view")
    @GetMapping("/{orderType}")
    public String recycleOrder(@PathVariable("orderType") String orderType, ModelMap mmap)
    {
        mmap.put("orderType",orderType);
        return prefix + "/recycleOrder";
    }

    /**
     * 查询回收订单列表
     */
    @RequiresPermissions("business:recycleOrder:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TRecycleOrder tRecycleOrder)
    {
        startPage();
        List<TRecycleOrder> list = tRecycleOrderService.selectTRecycleOrderList(tRecycleOrder);
        return getDataTable(list);
    }

    /**
     * 导出回收订单列表
     */
    @RequiresPermissions("business:recycleOrder:export")
    @Log(title = "回收订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TRecycleOrder tRecycleOrder)
    {
        List<TRecycleOrder> list = tRecycleOrderService.selectTRecycleOrderList(tRecycleOrder);
        ExcelUtil<TRecycleOrder> util = new ExcelUtil<TRecycleOrder>(TRecycleOrder.class);
        return util.exportExcel(list, "回收订单数据");
    }

    /**
     * 修改回收订单
     */
    @RequiresPermissions("business:recycleOrder:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TRecycleOrder tRecycleOrder = tRecycleOrderService.selectTRecycleOrderById(id);
        mmap.put("tRecycleOrder", tRecycleOrder);
        return prefix + "/edit";
    }

    /**
     * 修改保存回收订单
     */
    @RequiresPermissions("business:recycleOrder:edit")
    @Log(title = "回收订单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TRecycleOrder tRecycleOrder)
    {
        return toAjax(tRecycleOrderService.updateTRecycleOrder(tRecycleOrder));
    }

    /**
     * 删除回收订单
     */
    @RequiresPermissions("business:recycleOrder:remove")
    @Log(title = "回收订单", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tRecycleOrderService.deleteTRecycleOrderByIds(ids));
    }
}
