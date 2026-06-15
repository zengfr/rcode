package com.recycle.web.controller.business;

import java.util.List;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.recycle.common.annotation.Log;
import com.recycle.common.enums.BusinessType;
import com.recycle.business.domain.TReviewLog;
import com.recycle.business.service.ITReviewLogService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.poi.ExcelUtil;
import com.recycle.common.core.page.TableDataInfo;

/**
 * 审核记录Controller
 * 
 * @author recycle
 * @date 2026-04-05
 */
@Controller
@RequestMapping("/business/TReviewLog")
public class TReviewLogController extends BaseController
{
    private String prefix = "business/TReviewLog";

    @Autowired
    private ITReviewLogService tReviewLogService;

    @RequiresPermissions("business:TReviewLog:view")
    @GetMapping()
    public String TReviewLog()
    {
        return prefix + "/TReviewLog";
    }

    /**
     * 查询审核记录列表
     */
    @RequiresPermissions("business:TReviewLog:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TReviewLog tReviewLog)
    {
        startPage();
        List<TReviewLog> list = tReviewLogService.selectTReviewLogList(tReviewLog);
        return getDataTable(list);
    }

    /**
     * 导出审核记录列表
     */
    @RequiresPermissions("business:TReviewLog:export")
    @Log(title = "审核记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TReviewLog tReviewLog)
    {
        List<TReviewLog> list = tReviewLogService.selectTReviewLogList(tReviewLog);
        ExcelUtil<TReviewLog> util = new ExcelUtil<TReviewLog>(TReviewLog.class);
        return util.exportExcel(list, "审核记录数据");
    }

    /**
     * 新增审核记录
     */
    @RequiresPermissions("business:TReviewLog:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存审核记录
     */
    @RequiresPermissions("business:TReviewLog:add")
    @Log(title = "审核记录", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TReviewLog tReviewLog)
    {
        return toAjax(tReviewLogService.insertTReviewLog(tReviewLog));
    }

    /**
     * 修改审核记录
     */
    @RequiresPermissions("business:TReviewLog:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TReviewLog tReviewLog = tReviewLogService.selectTReviewLogById(id);
        mmap.put("tReviewLog", tReviewLog);
        return prefix + "/edit";
    }

    /**
     * 修改保存审核记录
     */
    @RequiresPermissions("business:TReviewLog:edit")
    @Log(title = "审核记录", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TReviewLog tReviewLog)
    {
        return toAjax(tReviewLogService.updateTReviewLog(tReviewLog));
    }

    /**
     * 删除审核记录
     */
    @RequiresPermissions("business:TReviewLog:remove")
    @Log(title = "审核记录", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tReviewLogService.deleteTReviewLogByIds(ids));
    }
}
