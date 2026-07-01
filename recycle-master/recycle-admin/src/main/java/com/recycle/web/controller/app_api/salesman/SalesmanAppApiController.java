package com.recycle.web.controller.app_api.salesman;

import com.recycle.business.domain.TSalesman;
import com.recycle.business.service.ITSalesmanService;
import com.recycle.business.service.ITStoreService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.DateUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

/**
 * 业务员端API控制器
 *
 * @author recycle
 * @date 2026-06-22
 */
@Tag(name = "业务员端接口", description = "业务员端小程序专用API接口")
@RestController
@RequestMapping("/r2Api/salesmanApp")
public class SalesmanAppApiController extends BaseController {

    @Autowired
    private ITSalesmanService tSalesmanService;

    @Autowired
    private ITStoreService tStoreService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 根据用户ID获取业务员信息
     */
    @Operation(summary = "获取业务员基本信息")
    @GetMapping("/salesmanInfo/{userId}")
    public AjaxResult getSalesmanInfo(@PathVariable("userId") Long userId) {
        TSalesman salesman = tSalesmanService.selectTSalesmanByUserId(userId);
        if (salesman == null) {
            return AjaxResult.error("业务员信息不存在，请先申请成为业务员");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("id", salesman.getId());
        data.put("userId", salesman.getUserId());
        data.put("realName", salesman.getRealName());
        data.put("phone", salesman.getPhone());
        data.put("isOnline", salesman.getIsOnline() != null ? salesman.getIsOnline() : 0L);
        data.put("responsibleShopCount", salesman.getResponsibleShopCount());
        data.put("totalCommission", salesman.getTotalCommission());
        data.put("status", salesman.getStatus());
        data.put("applyStatus", salesman.getApplyStatus());
        return AjaxResult.success(data);
    }

    /**
     * 切换在线状态
     */
    @Operation(summary = "切换在线状态")
    @PostMapping("/updateOnlineStatus")
    public AjaxResult updateOnlineStatus(@RequestBody Map<String, Object> params) {
        Long salesmanId = Long.valueOf(params.get("salesmanId").toString());
        Long isOnline = Long.valueOf(params.get("isOnline").toString());

        TSalesman salesman = tSalesmanService.selectTSalesmanById(salesmanId);
        if (salesman == null) {
            return AjaxResult.error("业务员不存在");
        }

        TSalesman update = new TSalesman();
        update.setId(salesmanId);
        update.setIsOnline(isOnline);
        tSalesmanService.updateTSalesman(update);

        return AjaxResult.success(isOnline == 1L ? "已上线" : "已下线");
    }

    /**
     * 业务员数据统计
     */
    @Operation(summary = "业务员数据统计")
    @GetMapping("/salesmanData/{salesmanId}")
    public AjaxResult getSalesmanData(@PathVariable("salesmanId") Long salesmanId) {
        TSalesman salesman = tSalesmanService.selectTSalesmanById(salesmanId);
        if (salesman == null) {
            return AjaxResult.error("业务员不存在");
        }

        // 负责门店统计
        String storeCountSql = "select count(*) from t_store where status = '已通过'";
        Long responsibleShopCount = jdbcTemplate.queryForObject(storeCountSql, Long.class);

        // 累计佣金
        BigDecimal totalCommission = salesman.getTotalCommission() != null ? salesman.getTotalCommission() : BigDecimal.ZERO;

        // 今日佣金（可按日期筛选，这里简化为累计）
        String todayCommissionSql = "select ifnull(sum(amount), 0) from t_salesman_commission where salesman_id = ? and date(create_time) = curdate()";
        BigDecimal todayCommission;
        try {
            todayCommission = jdbcTemplate.queryForObject(todayCommissionSql, BigDecimal.class, salesmanId);
        } catch (Exception e) {
            todayCommission = BigDecimal.ZERO;
        }

        Map<String, Object> data = new HashMap<>();
        data.put("responsibleShopCount", responsibleShopCount != null ? responsibleShopCount : 0L);
        data.put("totalCommission", totalCommission);
        data.put("todayCommission", todayCommission != null ? todayCommission : BigDecimal.ZERO);
        data.put("isOnline", salesman.getIsOnline() != null ? salesman.getIsOnline() : 0L);
        data.put("applyStatus", salesman.getApplyStatus());

        return AjaxResult.success(data);
    }

    /**
     * 门店审核列表（根据业务员负责范围 + 审核状态筛选）
     */
    @Operation(summary = "门店审核列表")
    @GetMapping("/storeReviewList")
    public AjaxResult getStoreReviewList(
            @RequestParam(required = false) String applyStatus,
            @RequestParam(required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize) {

        StringBuilder sql = new StringBuilder("select * from t_store where 1=1");
        if (applyStatus != null && !applyStatus.isEmpty()) {
            sql.append(" and status = '").append(applyStatus).append("'");
        } else {
            sql.append(" and status in ('待审核', '已通过', '已拒绝')");
        }
        sql.append(" order by create_time desc");

        int offset = (pageNum - 1) * pageSize;
        sql.append(" limit ").append(offset).append(", ").append(pageSize);

        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql.toString());

        String countSql = "select count(*) from t_store where 1=1";
        if (applyStatus != null && !applyStatus.isEmpty()) {
            countSql += " and status = '" + applyStatus + "'";
        } else {
            countSql += " and status in ('待审核', '已通过', '已拒绝')";
        }
        Long total = jdbcTemplate.queryForObject(countSql, Long.class);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", total != null ? total : 0L);
        return AjaxResult.success(result);
    }
}
