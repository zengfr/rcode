package com.recycle.web.controller.app_api.transport;

import com.recycle.business.domain.TTransportStaff;
import com.recycle.business.service.ITTransportStaffService;
import com.recycle.business.service.ITTransportTaskService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.DateUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 清运人员端API控制器
 *
 * @author recycle
 * @date 2026-06-22
 */
@Tag(name = "清运人员端接口", description = "清运人员端小程序专用API接口")
@RestController
@RequestMapping("/r2Api/transportApp")
public class TransportStaffAppApiController extends BaseController {

    @Autowired
    private ITTransportStaffService tTransportStaffService;

    @Autowired
    private ITTransportTaskService tTransportTaskService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 根据用户ID获取清运人员信息
     */
    @Operation(summary = "获取清运人员基本信息")
    @GetMapping("/transportInfo/{userId}")
    public AjaxResult getTransportInfo(@PathVariable("userId") Long userId) {
        TTransportStaff staff = tTransportStaffService.selectTTransportStaffByUserId(userId);
        if (staff == null) {
            return AjaxResult.error("清运人员信息不存在");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("id", staff.getId());
        data.put("userId", staff.getUserId());
        data.put("realName", staff.getRealName());
        data.put("phone", staff.getPhone());
        data.put("isOnline", staff.getIsOnline() != null ? staff.getIsOnline() : 0L);
        data.put("totalTransportCount", staff.getTotalTransportCount());
        data.put("status", staff.getStatus());
        return AjaxResult.success(data);
    }

    /**
     * 切换在线状态
     */
    @Operation(summary = "切换在线状态")
    @PostMapping("/updateOnlineStatus")
    public AjaxResult updateOnlineStatus(@RequestBody Map<String, Object> params) {
        Long transportStaffId = Long.valueOf(params.get("transportStaffId").toString());
        Long isOnline = Long.valueOf(params.get("isOnline").toString());

        TTransportStaff staff = tTransportStaffService.selectTTransportStaffById(transportStaffId);
        if (staff == null) {
            return AjaxResult.error("清运人员不存在");
        }

        TTransportStaff update = new TTransportStaff();
        update.setId(transportStaffId);
        update.setIsOnline(isOnline);
        tTransportStaffService.updateTTransportStaff(update);

        return AjaxResult.success(isOnline == 1L ? "已上线" : "已下线");
    }

    /**
     * 清运人员业务数据统计
     */
    @Operation(summary = "清运人员业务数据统计")
    @GetMapping("/transportData/{transportStaffId}")
    public AjaxResult getTransportData(@PathVariable("transportStaffId") Long transportStaffId) {
        TTransportStaff staff = tTransportStaffService.selectTTransportStaffById(transportStaffId);
        if (staff == null) {
            return AjaxResult.error("清运人员不存在");
        }

        // 累计清运数
        String totalSql = "select count(*) from t_transport_task where transport_staff_id = ? and status = 3";
        Long totalTransportCount = jdbcTemplate.queryForObject(totalSql, Long.class, transportStaffId);

        // 今日清运数
        String todaySql = "select count(*) from t_transport_task where transport_staff_id = ? and status = 3 and date(actual_time) = curdate()";
        Long todayTransportCount = jdbcTemplate.queryForObject(todaySql, Long.class, transportStaffId);

        // 待清运数量
        String pendingSql = "select count(*) from t_transport_task where transport_staff_id = ? and status = 1";
        Long pendingCount = jdbcTemplate.queryForObject(pendingSql, Long.class, transportStaffId);

        // 清运中数量
        String ongoingSql = "select count(*) from t_transport_task where transport_staff_id = ? and status = 2";
        Long ongoingCount = jdbcTemplate.queryForObject(ongoingSql, Long.class, transportStaffId);

        Map<String, Object> data = new HashMap<>();
        data.put("totalTransportCount", totalTransportCount != null ? totalTransportCount : 0L);
        data.put("todayTransportCount", todayTransportCount != null ? todayTransportCount : 0L);
        data.put("pendingCount", pendingCount != null ? pendingCount : 0L);
        data.put("ongoingCount", ongoingCount != null ? ongoingCount : 0L);
        data.put("isOnline", staff.getIsOnline() != null ? staff.getIsOnline() : 0L);

        return AjaxResult.success(data);
    }

    /**
     * 清运任务列表（按状态筛选）
     */
    @Operation(summary = "清运任务列表")
    @GetMapping("/transportTaskList")
    public AjaxResult getTransportTaskList(
            @RequestParam Long transportStaffId,
            @RequestParam(required = false) Long status,
            @RequestParam(required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize) {

        StringBuilder sql = new StringBuilder(
            "select t.*, s.store_name from t_transport_task t " +
            "left join t_store s on t.store_id = s.id " +
            "where t.transport_staff_id = ?");
        List<Object> paramsList = new ArrayList<>();
        paramsList.add(transportStaffId);

        if (status != null) {
            sql.append(" and t.status = ?");
            paramsList.add(status);
        }

        sql.append(" order by t.create_time desc");

        int offset = (pageNum - 1) * pageSize;
        sql.append(" limit ").append(offset).append(", ").append(pageSize);

        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql.toString(), paramsList.toArray());

        // 添加状态名称
        for (Map<String, Object> row : list) {
            Long s = (Long) row.get("status");
            if (s != null) {
                switch (s.intValue()) {
                    case 1: row.put("statusName", "待清运"); break;
                    case 2: row.put("statusName", "清运中"); break;
                    case 3: row.put("statusName", "已清运"); break;
                    default: row.put("statusName", "未知"); break;
                }
            }
        }

        // 统计总数
        StringBuilder countSql = new StringBuilder(
            "select count(*) from t_transport_task where transport_staff_id = ?");
        List<Object> countParams = new ArrayList<>();
        countParams.add(transportStaffId);
        if (status != null) {
            countSql.append(" and status = ?");
            countParams.add(status);
        }
        Long total = jdbcTemplate.queryForObject(countSql.toString(), Long.class, countParams.toArray());

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", total != null ? total : 0L);
        return AjaxResult.success(result);
    }

    /**
     * 接取清运任务 (status: 1->2)
     */
    @Operation(summary = "接取清运任务")
    @PostMapping("/acceptTask")
    public AjaxResult acceptTask(@RequestBody Map<String, Object> params) {
        Long taskId = Long.valueOf(params.get("taskId").toString());
        Long transportStaffId = Long.valueOf(params.get("transportStaffId").toString());

        String checkSql = "select status, transport_staff_id from t_transport_task where id = ?";
        Map<String, Object> task = jdbcTemplate.queryForMap(checkSql, taskId);
        if (task == null || task.isEmpty()) {
            return AjaxResult.error("任务不存在");
        }
        Long currentStatus = Long.valueOf(task.get("status").toString());
        if (currentStatus != 1L) {
            return AjaxResult.error("该任务已被接取或已完成");
        }

        String updateSql = "update t_transport_task set status = 2 where id = ? and status = 1";
        int rows = jdbcTemplate.update(updateSql, taskId);
        if (rows > 0) {
            return AjaxResult.success("接取成功");
        }
        return AjaxResult.error("接取失败");
    }

    /**
     * 完成清运任务 (status: 2->3)
     */
    @Operation(summary = "完成清运任务")
    @PostMapping("/completeTask")
    public AjaxResult completeTask(@RequestBody Map<String, Object> params) {
        Long taskId = Long.valueOf(params.get("taskId").toString());
        Long transportStaffId = Long.valueOf(params.get("transportStaffId").toString());

        String checkSql = "select status from t_transport_task where id = ?";
        Map<String, Object> task = jdbcTemplate.queryForMap(checkSql, taskId);
        if (task == null || task.isEmpty()) {
            return AjaxResult.error("任务不存在");
        }
        Long currentStatus = Long.valueOf(task.get("status").toString());
        if (currentStatus != 2L) {
            return AjaxResult.error("仅清运中的任务可以完成");
        }

        String updateSql = "update t_transport_task set status = 3, actual_time = ? where id = ? and status = 2";
        int rows = jdbcTemplate.update(updateSql, DateUtils.getNowDate(), taskId);
        if (rows > 0) {
            // 更新清运人员统计数据
            String countSql = "select count(*) from t_transport_task where transport_staff_id = ? and status = 3";
            Long totalCount = jdbcTemplate.queryForObject(countSql, Long.class, transportStaffId);
            String updateStaffSql = "update t_transport_staff set total_transport_count = ? where id = ?";
            jdbcTemplate.update(updateStaffSql, totalCount != null ? totalCount : 0L, transportStaffId);

            return AjaxResult.success("清运完成");
        }
        return AjaxResult.error("操作失败");
    }
}
