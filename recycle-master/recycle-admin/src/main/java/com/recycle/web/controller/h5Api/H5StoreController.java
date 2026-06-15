package com.recycle.web.controller.h5Api;

import com.recycle.business.domain.TStore;
import com.recycle.business.service.ITStoreService;
import com.recycle.common.config.ServerConfig;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.DateUtils;
import com.recycle.h5api.service.H5apiService;
import com.recycle.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/h5/store")
public class H5StoreController {

    private String prefix = "h5/store";

    @Autowired
    private H5apiService h5apiService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ITStoreService tStoreService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ServerConfig serverConfig;

    @GetMapping("")
    public String store() {
        return prefix + "/login";
    }

    @GetMapping("/apply")
    public String storeApply(ModelMap mmap) {
        mmap.put("mapKey",configService.selectConfigByKey("wx.map.key"));
        return prefix + "/apply";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return prefix + "/dashboard";
    }

    @PostMapping("/saveStoreInfo")
    @ResponseBody
    public AjaxResult saveStoreInfo(TStore tStore)
    {

        tStore.setStatus("待支付");
        tStore.setApplyTime(DateUtils.getNowDate());

        int row = tStoreService.insertTStore(tStore);
        if(row > 0){
            return  AjaxResult.success("报名成功",tStore);
        }else {
            return  AjaxResult.error("报名失败");
        }
    }




}
