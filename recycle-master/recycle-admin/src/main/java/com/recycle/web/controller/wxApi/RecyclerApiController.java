package com.recycle.web.controller.wxApi;

import com.recycle.business.domain.TRecycler;
import com.recycle.business.service.ITRecyclerService;
import com.recycle.business.service.ITReviewLogService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.DateUtils;
import com.recycle.system.service.ISysConfigService;
import com.recycle.web.core.domain.TRecyclerParam;
import com.recycle.web.core.domain.TReviewLogParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;


@Tag(name = "回收员相关接口", description = "回收员信息相关接口")
@RestController
@RequestMapping("/r2Api/recycler")
public class RecyclerApiController extends BaseController {

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ITRecyclerService tRecyclerService;

    @Autowired
    private ITReviewLogService tReviewLogService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Operation(summary = "根据用户id获取回收员信息")
    @GetMapping("/getInfoByUserId/{userId}")
    @ResponseBody
    public TRecyclerParam getInfoByUserId(@PathVariable("userId") Long userId)
    {
        TRecycler recycler = tRecyclerService.selectTRecyclerByUserId(userId);
        TRecyclerParam recyclerParam = new TRecyclerParam();
        return recyclerParam.toRecyclerParam(recycler);
    }

    @Operation(summary = "根据回收员id获取回收员信息")
    @GetMapping("/getInfoById/{id}")
    @ResponseBody
    public TRecyclerParam getInfoById(@PathVariable("id") Long id)
    {
        TRecycler recycler = tRecyclerService.selectTRecyclerById(id);
        TRecyclerParam recyclerParam = new TRecyclerParam();
        return recyclerParam.toRecyclerParam(recycler);
    }

    @Operation(summary = "回收员申请")
    @PostMapping("/apply")
    @ResponseBody
    public TRecyclerParam apply(@RequestBody TRecyclerParam recyclerParam)
    {
        TRecycler recycler = recyclerParam.toRecycler(recyclerParam);
        tRecyclerService.insertTRecycler(recycler);
        return recyclerParam.toRecyclerParam(recycler);
    }

    @Operation(summary = "修改回收员信息")
    @PostMapping("/update")
    @ResponseBody
    public TRecyclerParam update(@RequestBody TRecyclerParam recyclerParam)
    {
        TRecycler recycler = recyclerParam.toRecycler(recyclerParam);
        tRecyclerService.updateTRecycler(recycler);
        return recyclerParam;
    }

    @Operation(summary = "回收员审核")
    @Parameter(name = "status", description = "审核状态：1审核通过，2审核不通过", required = true)
    @PostMapping("/review")
    @ResponseBody
    public AjaxResult review(@RequestParam String status,@RequestBody TReviewLogParam reviewLogParam)
    {
        /** 状态：待审核 已通过 已拒绝 已取消 */
        TRecycler recycler = new TRecycler();
        recycler.setId(reviewLogParam.getParentId());
        if("1".equals(status)){
            recycler.setStatus("已通过");
            recycler.setPassTime(DateUtils.getNowDate());
        }else {
            recycler.setStatus("已拒绝");
        }
        tRecyclerService.updateTRecycler(recycler);
        reviewLogParam.setReviewType("recycler");//回收员
        tReviewLogService.insertTReviewLog(reviewLogParam.getReviewLog(reviewLogParam));
        return AjaxResult.success();
    }


}
