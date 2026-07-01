package com.recycle.web.controller.wxApi;

import com.recycle.business.domain.TStore;
import com.recycle.business.service.ITReviewLogService;
import com.recycle.business.service.ITStoreService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.DateUtils;
import com.recycle.system.service.ISysConfigService;
import com.recycle.web.core.domain.TStoreParam;
import com.recycle.web.core.domain.TReviewLogParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@Tag(name = "门店关接口", description = "门店信息相关接口")
@RestController
@RequestMapping("/r2Api/store")
public class StoreApiController extends BaseController {

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ITStoreService tStoreService;

    @Autowired
    private ITReviewLogService tReviewLogService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Operation(summary = "根据用户id获取门店信息")
    @GetMapping("/getInfoByUserId/{userId}")
    @ResponseBody
    public TStoreParam getInfoByUserId(@PathVariable("userId") Long userId)
    {
        TStoreParam storeParam = new TStoreParam();
        return storeParam.toStoreParam(tStoreService.selectTStoreByUserId(userId));
    }

    @Operation(summary = "根据门店id获取门店信息")
    @GetMapping("/getInfoById/{id}")
    @ResponseBody
    public TStoreParam getInfoById(@PathVariable("id") Long id)
    {
        TStoreParam storeParam = new TStoreParam();
        return storeParam.toStoreParam(tStoreService.selectTStoreById(id));
    }

    @Operation(summary = "门店申请")
    @PostMapping("/apply")
    @ResponseBody
    public TStoreParam storeApply(@RequestBody TStoreParam storeParam)
    {
        TStore tStore = storeParam.toStore(storeParam);
        tStoreService.insertTStore(tStore);
        return storeParam.toStoreParam(tStore);
    }

    @Operation(summary = "修改门店信息")
    @PostMapping("/updateStoreInfo")
    @ResponseBody
    public TStoreParam updateStoreInfo(@RequestBody TStoreParam storeParam)
    {
        tStoreService.updateTStore(storeParam.toStore(storeParam));
        return storeParam;
    }

    @Operation(summary = "获取门店列表")
    @Parameter(name = "status", description = "门店状态：待审核、已通过、已拒绝、已解约，不传则查询全部")
    @GetMapping("/list")
    @ResponseBody
    public AjaxResult list(@RequestParam(required = false) String status)
    {
        TStore query = new TStore();
        query.setStatus(status);
        List<TStore> storeList = tStoreService.selectTStoreList(query);
        TStoreParam storeParam = new TStoreParam();
        List<TStoreParam> paramList = storeList.stream()
                .map(storeParam::toStoreParam)
                .collect(Collectors.toList());
        return AjaxResult.success(paramList);
    }

    @Operation(summary = "门店审核")
    @Parameter(name = "status", description = "审核状态：1审核通过，9审核不通过", required = true)
    @PostMapping("/storeReview")
    @ResponseBody
    public AjaxResult storeReview(@RequestParam String status,@RequestBody TReviewLogParam reviewLogParam)
    {
        /** 状态：待审核 已通过 已拒绝 已解约 */
        TStore tStore = new TStore();
        tStore.setId(reviewLogParam.getParentId());
        if("1".equals(status)){
            tStore.setStatus("已通过");
            tStore.setPassTime(DateUtils.getNowDate());
        }else {
            tStore.setStatus("已拒绝");
        }
        tStoreService.updateTStore(tStore);
        reviewLogParam.setReviewType("store");//门店
        tReviewLogService.insertTReviewLog(reviewLogParam.getReviewLog(reviewLogParam));
        return AjaxResult.success();
    }


}
