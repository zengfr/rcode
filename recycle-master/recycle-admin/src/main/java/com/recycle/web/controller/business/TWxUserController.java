package com.recycle.web.controller.business;

import com.recycle.business.domain.TWxUser;
import com.recycle.business.service.ITWxUserService;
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
 * 微信用户Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/wxUser")
public class TWxUserController extends BaseController
{
    private String prefix = "business/wxUser";

    @Autowired
    private ITWxUserService tWxUserService;

    @RequiresPermissions("business:wxUser:view")
    @GetMapping()
    public String wxUser()
    {
        return prefix + "/wxUser";
    }

    /**
     * 查询微信用户列表
     */
    @RequiresPermissions("business:wxUser:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TWxUser tWxUser)
    {
        startPage();
        List<TWxUser> list = tWxUserService.selectTWxUserList(tWxUser);
        return getDataTable(list);
    }

    /**
     * 导出微信用户列表
     */
    @RequiresPermissions("business:wxUser:export")
    @Log(title = "微信用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TWxUser tWxUser)
    {
        List<TWxUser> list = tWxUserService.selectTWxUserList(tWxUser);
        ExcelUtil<TWxUser> util = new ExcelUtil<TWxUser>(TWxUser.class);
        return util.exportExcel(list, "微信用户数据");
    }

    /**
     * 修改微信用户
     */
    @RequiresPermissions("business:wxUser:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TWxUser tWxUser = tWxUserService.selectTWxUserById(id);
        mmap.put("tWxUser", tWxUser);
        return prefix + "/edit";
    }

    /**
     * 修改保存微信用户
     */
    @RequiresPermissions("business:wxUser:edit")
    @Log(title = "微信用户", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TWxUser tWxUser)
    {
        return toAjax(tWxUserService.updateTWxUser(tWxUser));
    }

    /**
     * 删除微信用户
     */
    @RequiresPermissions("business:wxUser:remove")
    @Log(title = "微信用户", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tWxUserService.deleteTWxUserByIds(ids));
    }


    @Log(title = "微信用户_状态修改", businessType = BusinessType.UPDATE)
    @RequiresPermissions("business:wxUser:edit")
    @PostMapping("/changeStatus")
    @ResponseBody
    public AjaxResult changeStatus(TWxUser tWxUser)
    {
        return toAjax(tWxUserService.updateTWxUser(tWxUser));
    }

}
