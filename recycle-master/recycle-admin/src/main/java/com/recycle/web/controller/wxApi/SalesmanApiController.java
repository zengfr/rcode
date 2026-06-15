package com.recycle.web.controller.wxApi;

import com.recycle.business.domain.TSalesman;
import com.recycle.business.service.ITReviewLogService;
import com.recycle.business.service.ITSalesmanService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.DateUtils;
import com.recycle.system.service.ISysConfigService;
import com.recycle.web.core.domain.TReviewLogParam;
import com.recycle.web.core.domain.TSalesmanParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;


@Tag(name = "业务员相关接口", description = "业务员信息相关接口")
@RestController
@RequestMapping("/r2Api/salesman")
public class SalesmanApiController extends BaseController {

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ITSalesmanService tSalesmanService;

    @Autowired
    private ITReviewLogService tReviewLogService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Operation(summary = "根据用户id获取业务员信息")
    @GetMapping("/getInfoByUserId/{userId}")
    @ResponseBody
    public TSalesman getInfoByUserId(@PathVariable("userId") Long userId)
    {
        return tSalesmanService.selectTSalesmanByUserId(userId);
    }

    @Operation(summary = "根据业务员id获取业务员信息")
    @GetMapping("/getInfoById/{id}")
    @ResponseBody
    public TSalesmanParam getInfoById(@PathVariable("id") Long id)
    {
        TSalesmanParam salesmanParam = new TSalesmanParam();
        return salesmanParam.toSalesmanParam(tSalesmanService.selectTSalesmanById(id));
    }

    @Operation(summary = "业务员申请")
    @PostMapping("/apply")
    @ResponseBody
    public TSalesmanParam apply(@RequestBody TSalesmanParam salesmanParam)
    {
        TSalesman salesman = salesmanParam.toSalesman(salesmanParam);
        tSalesmanService.insertTSalesman(salesman);
        return salesmanParam.toSalesmanParam(salesman);
    }

    @Operation(summary = "修改业务员信息")
    @PostMapping("/update")
    @ResponseBody
    public TSalesmanParam update(@RequestBody TSalesmanParam salesmanParam)
    {
        TSalesman salesman = salesmanParam.toSalesman(salesmanParam);
        tSalesmanService.updateTSalesman(salesman);
        return salesmanParam.toSalesmanParam(salesman);
    }

    @Operation(summary = "业务员审核")
    @Parameter(name = "status", description = "审核状态：1审核通过，2审核不通过", required = true)
    @PostMapping("/review")
    @ResponseBody
    public AjaxResult review(@RequestParam String status,@RequestBody TReviewLogParam reviewLogParam)
    {
        /** 状态：待审核 已通过 已拒绝 已取消 */
        TSalesman salesman = new TSalesman();
        salesman.setId(reviewLogParam.getParentId());
        if("1".equals(status)){
            salesman.setApplyStatus("已通过");
            salesman.setPassTime(DateUtils.getNowDate());
        }else {
            salesman.setApplyStatus("已拒绝");
        }
        tSalesmanService.updateTSalesman(salesman);
        reviewLogParam.setReviewType("salesman");//业务员
        tReviewLogService.insertTReviewLog(reviewLogParam.getReviewLog(reviewLogParam));
        return AjaxResult.success();
    }


}
