package com.recycle.web.controller.business;

import com.recycle.business.domain.TOrderVehicle;
import com.recycle.business.service.ITOrderVehicleService;
import com.recycle.common.annotation.Log;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.core.page.TableDataInfo;
import com.recycle.common.enums.BusinessType;
import com.recycle.common.utils.DateUtils;
import com.recycle.common.utils.poi.ExcelUtil;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 电动车订单Controller
 * 
 * @author recycle
 * @date 2026-01-12
 */
@Controller
@RequestMapping("/business/orderVehicle")
public class TOrderVehicleController extends BaseController
{
    private String prefix = "business/orderVehicle";

    @Autowired
    private ITOrderVehicleService tOrderVehicleService;

    @RequiresPermissions("business:orderVehicle:view")
    @GetMapping()
    public String orderVehicle()
    {
        return prefix + "/orderVehicle";
    }

    /**
     * 查询电动车订单列表
     */
    @RequiresPermissions("business:orderVehicle:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TOrderVehicle tOrderVehicle)
    {
        startPage();
        List<TOrderVehicle> list = tOrderVehicleService.selectTOrderVehicleList(tOrderVehicle);
        return getDataTable(list);
    }

    /**
     * 导出电动车订单列表
     */
    @RequiresPermissions("business:orderVehicle:export")
    @Log(title = "电动车订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TOrderVehicle tOrderVehicle)
    {
        List<TOrderVehicle> list = tOrderVehicleService.selectTOrderVehicleList(tOrderVehicle);
        ExcelUtil<TOrderVehicle> util = new ExcelUtil<TOrderVehicle>(TOrderVehicle.class);
        return util.exportExcel(list, "电动车订单数据");
    }

    /**
     * 修改电动车订单
     */
    @RequiresPermissions("business:orderVehicle:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TOrderVehicle tOrderVehicle = tOrderVehicleService.selectTOrderVehicleById(id);
        mmap.put("tOrderVehicle", tOrderVehicle);
        return prefix + "/edit";
    }

    /**
     * 修改保存电动车订单
     */
    @RequiresPermissions("business:orderVehicle:edit")
    @Log(title = "电动车订单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TOrderVehicle tOrderVehicle)
    {
        return toAjax(tOrderVehicleService.updateTOrderVehicle(tOrderVehicle));
    }

    /**
     * 平台确认打款（status 5→6）
     */
    @RequiresPermissions("business:orderVehicle:pay")
    @Log(title = "电动车订单", businessType = BusinessType.UPDATE)
    @PostMapping("/confirmPay")
    @ResponseBody
    public AjaxResult confirmPay(Long id)
    {
        TOrderVehicle order = tOrderVehicleService.selectTOrderVehicleById(id);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (order.getStatus() != 5L) {
            return AjaxResult.error("仅待打款状态的订单可操作");
        }

        TOrderVehicle update = new TOrderVehicle();
        update.setId(id);
        update.setStatus(6L);
        update.setIsPaid(1L);
        update.setPayTime(DateUtils.getNowDate());
        update.setCompleteTime(DateUtils.getNowDate());
        return toAjax(tOrderVehicleService.updateTOrderVehicle(update));
    }

    /**
     * 删除电动车订单
     */
    @RequiresPermissions("business:orderVehicle:remove")
    @Log(title = "电动车订单", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tOrderVehicleService.deleteTOrderVehicleByIds(ids));
    }
}
