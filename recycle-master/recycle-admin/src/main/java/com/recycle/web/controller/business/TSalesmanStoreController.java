package com.recycle.web.controller.business;

import com.recycle.business.domain.TSalesmanStore;
import com.recycle.business.service.ITSalesmanStoreService;
import com.recycle.common.annotation.Log;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.core.page.TableDataInfo;
import com.recycle.common.enums.BusinessType;
import com.recycle.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 业务员-门店关联Controller
 * 
 * @author recycle
 * @date 2026-01-03
 */
@Controller
@RequestMapping("/business/salesmanStore")
public class TSalesmanStoreController extends BaseController
{
    private String prefix = "business/salesmanStore";

    @Autowired
    private ITSalesmanStoreService tSalesmanStoreService;

    @GetMapping()
    public String salesmanStore()
    {
        return prefix + "/salesmanStore";
    }

    /**
     * 查询业务员-门店关联列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TSalesmanStore tSalesmanStore)
    {
        startPage();
        List<TSalesmanStore> list = tSalesmanStoreService.selectTSalesmanStoreList(tSalesmanStore);
        return getDataTable(list);
    }

    /**
     * 导出业务员-门店关联列表
     */
    @Log(title = "业务员-门店关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(TSalesmanStore tSalesmanStore)
    {
        List<TSalesmanStore> list = tSalesmanStoreService.selectTSalesmanStoreList(tSalesmanStore);
        ExcelUtil<TSalesmanStore> util = new ExcelUtil<TSalesmanStore>(TSalesmanStore.class);
        return util.exportExcel(list, "业务员-门店关联数据");
    }

    /**
     * 新增业务员-门店关联
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存业务员-门店关联
     */
    @Log(title = "业务员-门店关联", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(TSalesmanStore tSalesmanStore)
    {
        return toAjax(tSalesmanStoreService.insertTSalesmanStore(tSalesmanStore));
    }

    /**
     * 修改业务员-门店关联
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        TSalesmanStore tSalesmanStore = tSalesmanStoreService.selectTSalesmanStoreById(id);
        mmap.put("tSalesmanStore", tSalesmanStore);
        return prefix + "/edit";
    }

    /**
     * 修改保存业务员-门店关联
     */
    @Log(title = "业务员-门店关联", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(TSalesmanStore tSalesmanStore)
    {
        return toAjax(tSalesmanStoreService.updateTSalesmanStore(tSalesmanStore));
    }

    /**
     * 删除业务员-门店关联
     */
    @Log(title = "业务员-门店关联", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(tSalesmanStoreService.deleteTSalesmanStoreByIds(ids));
    }
}
