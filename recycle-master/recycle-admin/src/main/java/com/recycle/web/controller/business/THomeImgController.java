package com.recycle.web.controller.business;

import com.recycle.business.domain.THomeImg;
import com.recycle.business.domain.TStore;
import com.recycle.business.service.ITHomeImgService;
import com.recycle.business.service.ITStoreService;
import com.recycle.common.annotation.Log;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.core.page.TableDataInfo;
import com.recycle.common.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 首页图片Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/homeImg")
public class THomeImgController extends BaseController
{
    private String prefix = "business/homeImg";

    @Autowired
    private ITHomeImgService tHomeImgService;

    @Autowired
    private ITStoreService tStoreService;

    @GetMapping()
    public String homeImg()
    {
        return prefix + "/homeImg";
    }

    /**
     * 查询首页图片列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(THomeImg tHomeImg)
    {
        startPage();
        List<THomeImg> list = tHomeImgService.selectTHomeImgList(tHomeImg);
        return getDataTable(list);
    }

    /**
     * 新增首页图片
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        TStore tStore = new TStore();
        tStore.setStatus("已通过");
        List<TStore> list = tStoreService.selectTStoreList(tStore);
        mmap.put("shopList", list);
        return prefix + "/add";
    }

    /**
     * 新增保存首页图片
     */
    @Log(title = "首页图片", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(THomeImg tHomeImg)
    {
        return toAjax(tHomeImgService.insertTHomeImg(tHomeImg));
    }

    /**
     * 修改首页图片
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        THomeImg tHomeImg = tHomeImgService.selectTHomeImgById(id);
        mmap.put("tHomeImg", tHomeImg);

        TStore tStore = new TStore();
        tStore.setStatus("已通过");
        List<TStore> list = tStoreService.selectTStoreList(tStore);
        mmap.put("shopList", list);

        return prefix + "/edit";
    }

    /**
     * 修改保存首页图片
     */
    @Log(title = "首页图片", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(THomeImg tHomeImg)
    {
        return toAjax(tHomeImgService.updateTHomeImg(tHomeImg));
    }

    /**
     * 删除首页图片
     */
    @Log(title = "首页图片", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tHomeImgService.deleteTHomeImgByIds(ids));
    }

    /**
     * 店铺标签状态修改
     */
    @Log(title = "首页图片签-状态修改", businessType = BusinessType.UPDATE)
    @PostMapping("/changeStatus")
    @ResponseBody
    public AjaxResult changeStatus(THomeImg tHomeImg)
    {
        tHomeImg.setUpdateBy(getLoginName());
        return toAjax(tHomeImgService.updateTHomeImg(tHomeImg));
    }
}
