package com.recycle.web.controller.business;

import com.recycle.business.domain.TTransportTask;
import com.recycle.business.service.ITTransportTaskService;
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
 * 清运任务Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/transportTask")
public class TTransportTaskController extends BaseController
{
    private String prefix = "business/transportTask";

    @Autowired
    private ITTransportTaskService tTransportTaskService;

    @RequiresPermissions("business:transportTask:view")
    @GetMapping()
    public String transportTask()
    {
        return prefix + "/transportTask";
    }

    /**
     * 查询清运任务列表
     */
    @RequiresPermissions("business:transportTask:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TTransportTask tTransportTask)
    {
        startPage();
        List<TTransportTask> list = tTransportTaskService.selectTTransportTaskList(tTransportTask);
        return getDataTable(list);
    }

    /**
     * 导出清运任务列表
     */
    @RequiresPermissions("business:transportTask:export")
    @Log(title = "清运任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TTransportTask tTransportTask)
    {
        List<TTransportTask> list = tTransportTaskService.selectTTransportTaskList(tTransportTask);
        ExcelUtil<TTransportTask> util = new ExcelUtil<TTransportTask>(TTransportTask.class);
        return util.exportExcel(list, "清运任务数据");
    }

    /**
     * 新增清运任务
     */
    @RequiresPermissions("business:transportTask:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存清运任务
     */
    @RequiresPermissions("business:transportTask:add")
    @Log(title = "清运任务", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TTransportTask tTransportTask)
    {
        return toAjax(tTransportTaskService.insertTTransportTask(tTransportTask));
    }

    /**
     * 修改清运任务
     */
    @RequiresPermissions("business:transportTask:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TTransportTask tTransportTask = tTransportTaskService.selectTTransportTaskById(id);
        mmap.put("tTransportTask", tTransportTask);
        return prefix + "/edit";
    }

    /**
     * 修改保存清运任务
     */
    @RequiresPermissions("business:transportTask:edit")
    @Log(title = "清运任务", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TTransportTask tTransportTask)
    {
        return toAjax(tTransportTaskService.updateTTransportTask(tTransportTask));
    }

    /**
     * 删除清运任务
     */
    @RequiresPermissions("business:transportTask:remove")
    @Log(title = "清运任务", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tTransportTaskService.deleteTTransportTaskByIds(ids));
    }
}
