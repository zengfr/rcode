package com.recycle.web.controller.business;

import com.recycle.business.domain.TNotification;
import com.recycle.business.service.ITNotificationService;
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
 * 消息通知Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/notification")
public class TNotificationController extends BaseController
{
    private String prefix = "business/notification";

    @Autowired
    private ITNotificationService tNotificationService;

    @RequiresPermissions("business:notification:view")
    @GetMapping()
    public String notification()
    {
        return prefix + "/notification";
    }

    /**
     * 查询消息通知列表
     */
    @RequiresPermissions("business:notification:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TNotification tNotification)
    {
        startPage();
        List<TNotification> list = tNotificationService.selectTNotificationList(tNotification);
        return getDataTable(list);
    }

    /**
     * 导出消息通知列表
     */
    @RequiresPermissions("business:notification:export")
    @Log(title = "消息通知", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TNotification tNotification)
    {
        List<TNotification> list = tNotificationService.selectTNotificationList(tNotification);
        ExcelUtil<TNotification> util = new ExcelUtil<TNotification>(TNotification.class);
        return util.exportExcel(list, "消息通知数据");
    }

    /**
     * 新增消息通知
     */
    @RequiresPermissions("business:notification:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存消息通知
     */
    @RequiresPermissions("business:notification:add")
    @Log(title = "消息通知", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TNotification tNotification)
    {
        return toAjax(tNotificationService.insertTNotification(tNotification));
    }

    /**
     * 修改消息通知
     */
    @RequiresPermissions("business:notification:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TNotification tNotification = tNotificationService.selectTNotificationById(id);
        mmap.put("tNotification", tNotification);
        return prefix + "/edit";
    }

    /**
     * 修改保存消息通知
     */
    @RequiresPermissions("business:notification:edit")
    @Log(title = "消息通知", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TNotification tNotification)
    {
        return toAjax(tNotificationService.updateTNotification(tNotification));
    }

    /**
     * 删除消息通知
     */
    @RequiresPermissions("business:notification:remove")
    @Log(title = "消息通知", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tNotificationService.deleteTNotificationByIds(ids));
    }
}
