package com.recycle.web.controller.business;

import com.recycle.business.domain.TTransportStaff;
import com.recycle.business.service.ITTransportStaffService;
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
 * 清运人员Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/transportStaff")
public class TTransportStaffController extends BaseController
{
    private String prefix = "business/transportStaff";

    @Autowired
    private ITTransportStaffService tTransportStaffService;

    @RequiresPermissions("business:transportStaff:view")
    @GetMapping()
    public String transportStaff()
    {
        return prefix + "/transportStaff";
    }

    /**
     * 查询清运人员列表
     */
    @RequiresPermissions("business:transportStaff:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TTransportStaff tTransportStaff)
    {
        startPage();
        List<TTransportStaff> list = tTransportStaffService.selectTTransportStaffList(tTransportStaff);
        return getDataTable(list);
    }

    /**
     * 导出清运人员列表
     */
    @RequiresPermissions("business:transportStaff:export")
    @Log(title = "清运人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TTransportStaff tTransportStaff)
    {
        List<TTransportStaff> list = tTransportStaffService.selectTTransportStaffList(tTransportStaff);
        ExcelUtil<TTransportStaff> util = new ExcelUtil<TTransportStaff>(TTransportStaff.class);
        return util.exportExcel(list, "清运人员数据");
    }

    /**
     * 新增清运人员
     */
    @RequiresPermissions("business:transportStaff:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存清运人员
     */
    @RequiresPermissions("business:transportStaff:add")
    @Log(title = "清运人员", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TTransportStaff tTransportStaff)
    {
        return toAjax(tTransportStaffService.insertTTransportStaff(tTransportStaff));
    }

    /**
     * 修改清运人员
     */
    @RequiresPermissions("business:transportStaff:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TTransportStaff tTransportStaff = tTransportStaffService.selectTTransportStaffById(id);
        mmap.put("tTransportStaff", tTransportStaff);
        return prefix + "/edit";
    }

    /**
     * 修改保存清运人员
     */
    @RequiresPermissions("business:transportStaff:edit")
    @Log(title = "清运人员", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TTransportStaff tTransportStaff)
    {
        return toAjax(tTransportStaffService.updateTTransportStaff(tTransportStaff));
    }

    /**
     * 删除清运人员
     */
    @RequiresPermissions("business:transportStaff:remove")
    @Log(title = "清运人员", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tTransportStaffService.deleteTTransportStaffByIds(ids));
    }
}
