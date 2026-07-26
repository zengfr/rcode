package com.recycle.web.controller.app_api.recycle;

import com.alibaba.fastjson.JSONObject;
import com.recycle.business.domain.TOrderVehicle;
import com.recycle.business.domain.TRecycleOrder;
import com.recycle.business.domain.TRecycler;
import com.recycle.business.domain.TStore;
import com.recycle.business.domain.TSalesman;
import com.recycle.business.domain.TTransportStaff;
import com.recycle.business.domain.TWxUser;
import com.recycle.business.service.ITOrderVehicleService;
import com.recycle.business.service.ITRecycleOrderService;
import com.recycle.business.service.ITRecyclerService;
import com.recycle.business.service.ITStoreService;
import com.recycle.business.service.ITSalesmanService;
import com.recycle.business.service.ITTransportStaffService;
import com.recycle.business.service.ITWxUserService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.enums.OrderStatus;
import com.recycle.common.utils.AesUtils;
import com.recycle.common.utils.DateUtils;
import com.recycle.common.utils.StringUtils;
import com.recycle.common.utils.http.HttpUtils;
import com.recycle.system.service.ISysConfigService;
import com.recycle.web.core.domain.TOrderVehicleParam;
import com.recycle.web.core.domain.TRecyclerParam;
import com.recycle.web.core.domain.TWxUserParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import com.github.pagehelper.PageInfo;

import java.math.BigDecimal;
import java.util.*;

/**
 * 回收员端API控制器
 * 
 * 电动车订单状态流: 1待接单→2待上门→3待确认价格→4已成交→5待打款→6已完成→7已取消
 * 废品订单状态流: 1待接单→2待上门→3已完成→4已取消
 *
 * @author recycle
 * @date 2026-06-15
 */
@Tag(name = "回收员端接口", description = "回收员端小程序专用API接口")
@RestController
@RequestMapping("/r2Api/recyclerApp")
public class RecyclerAppApiController extends BaseController {

    @Autowired
    private ITStoreService tStoreService;

    @Autowired
    private ITOrderVehicleService tOrderVehicleService;

    @Autowired
    private ITRecycleOrderService tRecycleOrderService;

    @Autowired
    private ITRecyclerService tRecyclerService;

    @Autowired
    private ITSalesmanService tSalesmanService;

    @Autowired
    private ITTransportStaffService tTransportStaffService;

    @Autowired
    private ITWxUserService tWxUserService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /** 回收员端应用类型标识 */
    private static final String APPTYPE_RECYCLER = "recycler";

    // ==================== 登录认证 ====================

    /**
     * 回收工作台微信登录（与用户端/门店端流程统一，需选择角色）
     */
    @Operation(summary = "回收工作台微信登录")
    @GetMapping("/login")
    public AjaxResult login(HttpServletRequest request) throws Exception {
        String code = request.getParameter("code");
        String encryptedData = request.getParameter("encryptedData");
        String iv = request.getParameter("iv");
        String roleType = request.getParameter("roleType");

        if (StringUtils.isEmpty(code)) {
            return AjaxResult.error("登录凭证(code)不能为空");
        }
        if (StringUtils.isEmpty(roleType)) {
            return AjaxResult.error("请选择角色类型");
        }
        // 角色类型校验
        if (!"recycler".equals(roleType) && !"salesman".equals(roleType) && !"transport".equals(roleType)) {
            return AjaxResult.error("无效的角色类型");
        }

        // 回收员端小程序ID与秘钥（使用独立配置key）
        String appid = configService.selectConfigByKey("wechat.recycler.appid");
        String secret = configService.selectConfigByKey("wechat.recycler.secret");

        // 用 code 换 openid + session_key
        String url = "https://api.weixin.qq.com/sns/jscode2session";
        String param = "appid=" + appid + "&secret=" + secret + "&js_code=" + code + "&grant_type=authorization_code";
       
        TWxUser wxUser = new TWxUser();
        try {
             String str = HttpUtils.sendGet(url, param);
             if (StringUtils.isEmpty(str)) {
                 return AjaxResult.error("微信接口调用失败，请稍后重试");
             }
             JSONObject jsonObject = JSONObject.parseObject(str);
             if (jsonObject.containsKey("errcode")) {
                 return AjaxResult.error("微信登录失败: " + jsonObject.getString("errmsg"));
             }
             String openid = jsonObject.get("openid").toString();
             String session_key = jsonObject.get("session_key").toString();

            String result = AesUtils.decrypt(encryptedData, session_key, iv, "UTF-8");
            if (StringUtils.isNotEmpty(result)) {
                TWxUser existUser = tWxUserService.selectTWxUserByOpenId(openid);
                if (StringUtils.isNull(existUser)) {
                    wxUser = initRecyclerWxUser(wxUser, result, openid);
                    tWxUserService.insertTWxUser(wxUser);
                } else {
                    wxUser = existUser;
                    wxUser = initRecyclerWxUser(wxUser, result, openid);
                    tWxUserService.updateTWxUser(wxUser);
                }
            } else {
                return AjaxResult.error("登录失败！");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("登录异常：" + e.getMessage());
        }

        // 根据角色类型查询对应的业务表（t_recycler/t_salesman/t_transport_staff.user_id = t_wx_user.id）
        Map<String, Object> data = new HashMap<>();
        TWxUserParam param2 = new TWxUserParam();
        data.put("userInfo", param2.toWxUserParam(wxUser));
        data.put("roleType", roleType);
        data.put("userId", wxUser.getId());

        if ("recycler".equals(roleType)) {
            TRecycler recycler = tRecyclerService.selectTRecyclerByUserId(wxUser.getId());
            if (recycler == null) {
                data.put("roleId", null);
                data.put("needApply", true);
            } else {
                data.put("roleId", recycler.getId());
                data.put("realName", recycler.getRealName());
                data.put("phone", recycler.getPhone());
                data.put("isOnline", recycler.getIsOnline());
                data.put("status", recycler.getStatus());
            }
        } else if ("salesman".equals(roleType)) {
            TSalesman salesman = tSalesmanService.selectTSalesmanByUserId(wxUser.getId());
            if (salesman == null) {
                data.put("roleId", null);
                data.put("needApply", true);
            } else {
                data.put("roleId", salesman.getId());
                data.put("realName", salesman.getRealName());
                data.put("phone", salesman.getPhone());
                data.put("isOnline", salesman.getIsOnline());
                data.put("status", salesman.getStatus());
            }
        } else if ("transport".equals(roleType)) {
            TTransportStaff transport = tTransportStaffService.selectTTransportStaffByUserId(wxUser.getId());
            if (transport == null) {
                data.put("roleId", null);
                data.put("needApply", true);
            } else {
                data.put("roleId", transport.getId());
                data.put("realName", transport.getRealName());
                data.put("phone", transport.getPhone());
                data.put("isOnline", transport.getIsOnline());
                data.put("status", transport.getStatus());
            }
        }

        return AjaxResult.success("登录成功", data);
    }

    /**
     * 初始化回收员端微信用户信息
     */
    public TWxUser initRecyclerWxUser(TWxUser wxUser, String result, String openid) {
        JSONObject userInfo = JSONObject.parseObject(result);
        wxUser.setOpenid(openid);
        wxUser.setApptype(APPTYPE_RECYCLER);
        String newNickName = userInfo.getString("nickName");
        String nickName = wxUser.getNickname();
        if ("微信用户".equals(nickName) || StringUtils.isEmpty(nickName)) {
            nickName = newNickName;
        }
        if (StringUtils.isEmpty(nickName)) {
            nickName = "微信用户";
        }
        String avatarUrl = wxUser.getAvatar();
        if (StringUtils.isEmpty(avatarUrl)) {
            avatarUrl = userInfo.getString("avatarUrl");
        }
        wxUser.setNickname(nickName);
        wxUser.setAvatar(avatarUrl);
        return wxUser;
    }

    /**
     * 回收员端获取小程序用户手机号（使用回收员端 appid 配置）
     */
    @Operation(summary = "回收员端获取手机号")
    @GetMapping("/getPhoneNumber")
    public AjaxResult getPhoneNumber(String code) {
        if (StringUtils.isEmpty(code)) {
            return AjaxResult.error("凭证(code)不能为空");
        }
        String appid = configService.selectConfigByKey("wechat.recycler.appid");
        String secret = configService.selectConfigByKey("wechat.recycler.secret");
        String token_url = "https://api.weixin.qq.com/cgi-bin/token";
        String param = "appid=" + appid + "&secret=" + secret + "&grant_type=client_credential";
        String str = HttpUtils.sendGet(token_url, param);
        if (StringUtils.isEmpty(str)) {
            return AjaxResult.error("微信接口调用失败，请稍后重试");
        }
        JSONObject jsonToken = JSONObject.parseObject(str);
        String accessToken = jsonToken.getString("access_token");
        if (StringUtils.isEmpty(accessToken)) {
            return AjaxResult.error("获取失败！");
        }
        String url = "https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token=" + accessToken;
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("code", code);
        String reqJsonStr = jsonObject.toJSONString();
        JSONObject phone = JSONObject.parseObject(HttpUtils.sendPost(url, reqJsonStr));
        return AjaxResult.success(phone);
    }

    // ==================== 电动车回收：门店相关 ====================

    /**
     * 门店列表（待回收车辆的门店，按距离或接单量排序）
     */
    @Operation(summary = "门店列表（电动车回收）")
    @GetMapping("/storeList")
    public AjaxResult storeList(@RequestParam(required = false, defaultValue = "1") Integer pageNum,
                                @RequestParam(required = false, defaultValue = "10") Integer pageSize) {
        // 查询有待回收车辆的门店（status=2待上门 或 status=4已成交等待拉货的车辆对应的门店）
        String sql = "select distinct s.*, " +
                "(select count(*) from t_order_vehicle v where v.store_id = s.id and v.status in (2,4)) as vehicleCount " +
                "from t_store s " +
                "where s.status = '已通过' " +
                "and exists (select 1 from t_order_vehicle v where v.store_id = s.id and v.status in (2,4)) " +
                "order by vehicleCount desc " +
                "limit ?, ?";
        int offset = (pageNum - 1) * pageSize;
        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql, offset, pageSize);

        String countSql = "select count(distinct s.id) from t_store s " +
                "where s.status = '已通过' " +
                "and exists (select 1 from t_order_vehicle v where v.store_id = s.id and v.status in (2,4))";
        Long total = jdbcTemplate.queryForObject(countSql, Long.class);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", total != null ? total : 0L);
        return AjaxResult.success(result);
    }

    /**
     * 门店详情（含待回收车辆列表）
     */
    @Operation(summary = "门店详情（含车辆列表）")
    @GetMapping("/storeDetail/{storeId}")
    public AjaxResult storeDetail(@PathVariable("storeId") Long storeId) {
        TStore store = tStoreService.selectTStoreById(storeId);
        if (store == null) {
            return AjaxResult.error("门店不存在");
        }

        // 查询该门店待回收的车辆（status=2待上门 或 status=4已成交按直营/非直营处理）
        TOrderVehicle query = new TOrderVehicle();
        query.setStoreId(storeId);
        List<TOrderVehicle> vehicles = tOrderVehicleService.selectTOrderVehicleList(query);

        // 筛选出待回收状态的车辆
        List<TOrderVehicle> pendingVehicles = new ArrayList<>();
        for (TOrderVehicle v : vehicles) {
            if (v.getStatus() != null && (v.getStatus() == 2L || v.getStatus() == 4L)) {
                pendingVehicles.add(v);
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("storeId", store.getId());
        result.put("storeName", store.getStoreName());
        result.put("brandName", store.getBrandName());
        result.put("address", store.getAddress());
        result.put("businessHours", store.getBusinessHours());
        result.put("contactName", store.getContactName());
        result.put("contactPhone", store.getContactPhone());
        result.put("isSelfOperated", store.getIsSelfOperated());
        result.put("latitude", store.getLatitude());
        result.put("longitude", store.getLongitude());
        result.put("status", store.getStatus());
        result.put("vehicles", pendingVehicles);
        result.put("vehicleCount", pendingVehicles.size());

        return AjaxResult.success(result);
    }

    /**
     * 批量确认车辆已回收（回收员勾选后确认）
     */
    @Operation(summary = "批量确认车辆已回收")
    @PostMapping("/confirmRecovery")
    public AjaxResult confirmRecovery(@RequestBody Map<String, Object> params) {
        @SuppressWarnings("unchecked")
        List<Integer> vehicleIds = (List<Integer>) params.get("vehicleIds");
        Long storeId = Long.valueOf(params.get("storeId").toString());
        Long recyclerId = params.get("recyclerId") != null ? Long.valueOf(params.get("recyclerId").toString()) : null;
        String isSelfOperated = params.get("isSelfOperated") != null ? params.get("isSelfOperated").toString() : "";

        if (vehicleIds == null || vehicleIds.isEmpty()) {
            return AjaxResult.error("请选择要确认回收的车辆");
        }

        int count = 0;
        for (Integer vehicleId : vehicleIds) {
            TOrderVehicle vehicle = tOrderVehicleService.selectTOrderVehicleById(Long.valueOf(vehicleId));
            if (vehicle == null || !storeId.equals(vehicle.getStoreId())) {
                continue;
            }

            TOrderVehicle update = new TOrderVehicle();
            update.setId(Long.valueOf(vehicleId));
            update.setCompleteTime(DateUtils.getNowDate());

            if ("1".equals(isSelfOperated) || "是".equals(isSelfOperated)) {
                // 直营门店：回收确认后直接变已完成
                update.setStatus(6L);
            } else {
                // 非直营门店：status=2→标记已回收(维持当前状态，增加计数确认)
                if (vehicle.getStatus() == 2L) {
                    update.setStatus(3L);
                } else if (vehicle.getStatus() == 4L) {
                    update.setStatus(5L);
                }
            }
            tOrderVehicleService.updateTOrderVehicle(update);
            count++;
        }

        // 更新回收员统计数据（含废品+电动车回收数）
        if (recyclerId != null) {
            updateRecyclerStats(recyclerId);
        }

        return AjaxResult.success("已确认回收" + count + "辆车");
    }

    // ==================== 废品回收 ====================

    /**
     * 废品待接单列表（status=1，按创建时间倒序）
     */
    @Operation(summary = "废品待接单列表")
    @GetMapping("/wasteOrderList")
    public AjaxResult wasteOrderList(@RequestParam(required = false, defaultValue = "1") Integer pageNum,
                                      @RequestParam(required = false, defaultValue = "10") Integer pageSize) {
        startPage();
        TRecycleOrder query = new TRecycleOrder();
        query.setStatus(1L);
        List<TRecycleOrder> list = tRecycleOrderService.selectTRecycleOrderList(query);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", new PageInfo(list).getTotal());
        return AjaxResult.success(result);
    }

    /**
     * 废品订单详情
     */
    @Operation(summary = "废品订单详情")
    @GetMapping("/wasteOrderDetail/{orderId}")
    public AjaxResult wasteOrderDetail(@PathVariable("orderId") Long orderId) {
        TRecycleOrder order = tRecycleOrderService.selectTRecycleOrderById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        return AjaxResult.success(order);
    }

    /**
     * 回收员接单（废品订单，status 1→2）
     */
    @Operation(summary = "回收员接单（废品）")
    @PostMapping("/acceptWasteOrder")
    public AjaxResult acceptWasteOrder(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Long recyclerId = Long.valueOf(params.get("recyclerId").toString());

        TRecycleOrder order = tRecycleOrderService.selectTRecycleOrderById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (order.getStatus() != 1L) {
            return AjaxResult.error("该订单已被接单");
        }

        TRecycleOrder update = new TRecycleOrder();
        update.setId(orderId);
        update.setStatus(2L);
        update.setRecyclerId(recyclerId);
        tRecycleOrderService.updateTRecycleOrder(update);
        return AjaxResult.success("接单成功");
    }

    /**
     * 取消废品订单（回收员取消，需填写原因）
     */
    @Operation(summary = "取消废品订单")
    @PostMapping("/cancelWasteOrder")
    public AjaxResult cancelWasteOrder(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Long recyclerId = Long.valueOf(params.get("recyclerId").toString());
        String cancelReason = params.get("cancelReason") != null ? params.get("cancelReason").toString() : "";

        TRecycleOrder order = tRecycleOrderService.selectTRecycleOrderById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (!recyclerId.equals(order.getRecyclerId())) {
            return AjaxResult.error("该订单不属于当前回收员");
        }
        if (order.getStatus() == 3L) {
            return AjaxResult.error("已完成订单不可取消");
        }
        if (order.getStatus() == 4L) {
            return AjaxResult.error("订单已取消");
        }

        TRecycleOrder update = new TRecycleOrder();
        update.setId(orderId);
        update.setStatus(4L);
        update.setCancelReason(cancelReason);
        update.setCancelTime(DateUtils.getNowDate());
        tRecycleOrderService.updateTRecycleOrder(update);
        return AjaxResult.success("订单已取消");
    }

    /**
     * 完成废品回收（上传打款证明，status→3）
     */
    @Operation(summary = "完成废品回收")
    @PostMapping("/completeWasteOrder")
    public AjaxResult completeWasteOrder(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Long recyclerId = Long.valueOf(params.get("recyclerId").toString());
        String payVoucher = params.get("payVoucher") != null ? params.get("payVoucher").toString() : "";
        String offerPriceStr = params.get("offerPrice") != null ? params.get("offerPrice").toString() : "0";
        BigDecimal offerPrice = new BigDecimal(offerPriceStr);
        String payAmountStr = params.get("payAmount") != null ? params.get("payAmount").toString() : "0";
        BigDecimal payAmount = new BigDecimal(payAmountStr);

        TRecycleOrder order = tRecycleOrderService.selectTRecycleOrderById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (!recyclerId.equals(order.getRecyclerId())) {
            return AjaxResult.error("该订单不属于当前回收员");
        }
        if (!OrderStatus.PENDING_VISIT.getCode().equals(order.getStatus())) {
            return AjaxResult.error("仅待上门状态的订单可完成");
        }

        TRecycleOrder update = new TRecycleOrder();
        update.setId(orderId);
        update.setStatus(OrderStatus.COMPLETED.getCode());
        update.setOfferPrice(offerPrice);
        update.setPayAmount(payAmount);
        update.setPayVoucher(payVoucher);
        update.setPayTime(DateUtils.getNowDate());
        update.setCompleteTime(DateUtils.getNowDate());
        update.setIsPaid(1L);
        tRecycleOrderService.updateTRecycleOrder(update);

        // 更新回收员累计数据
        updateRecyclerStats(recyclerId);

        return AjaxResult.success("回收完成");
    }

    // ==================== 我的订单 ====================

    /**
     * 我的全部订单（废品+电动车混合列表）
     */
    @Operation(summary = "我的全部订单")
    @GetMapping("/myOrders")
    public AjaxResult myOrders(@RequestParam Long recyclerId,
                                @RequestParam(required = false) String orderType,
                                @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                                @RequestParam(required = false, defaultValue = "10") Integer pageSize) {
        List<Map<String, Object>> resultList = new ArrayList<>();

        if (orderType == null || "waste".equals(orderType) || "all".equals(orderType)) {
            // 查询废品订单
            String wasteSql = "select id, order_no, 'waste' as type, status, total_amount, recycle_type, " +
                    "recycle_category, offer_price, pay_amount, is_paid, create_time, complete_time, " +
                    "cancel_time, cancel_reason " +
                    "from t_recycle_order where recycler_id = ? order by create_time desc";
            List<Map<String, Object>> wasteOrders = jdbcTemplate.queryForList(wasteSql, recyclerId);
            for (Map<String, Object> row : wasteOrders) {
                row.put("orderType", "waste");
                row.put("orderTypeName", "废品回收");
                resultList.add(row);
            }
        }

        // 电动车订单：通过store关联回收员（t_order_vehicle表中无recyclerId字段，回收员通过门店确认回收来关联）
        // 这里查询status!=1(非待接单)且!=7(非已取消)的车辆订单，表示有回收员在处理
        if (orderType == null || "vehicle".equals(orderType) || "all".equals(orderType)) {
            String vehicleSql = "select v.id, v.order_no, 'vehicle' as type, v.status, v.frame_no as frameNo, " +
                    "v.vehicle_type, v.battery_type, v.battery_count, v.total_amount, v.offer_price, " +
                    "v.pay_amount, v.is_paid, v.create_time, v.complete_time, v.cancel_time, v.cancel_reason, " +
                    "s.store_name " +
                    "from t_order_vehicle v left join t_store s on v.store_id = s.id " +
                    "where v.status in (2,3,4,5,6) order by v.create_time desc";
            List<Map<String, Object>> vehicleOrders = jdbcTemplate.queryForList(vehicleSql);
            for (Map<String, Object> row : vehicleOrders) {
                row.put("orderType", "vehicle");
                row.put("orderTypeName", "电动车回收");
                resultList.add(row);
            }
        }

        // 按创建时间排序
        resultList.sort((a, b) -> {
            Object aTime = a.get("create_time");
            Object bTime = b.get("create_time");
            if (aTime == null || bTime == null) return 0;
            return bTime.toString().compareTo(aTime.toString());
        });

        // 分页
        int start = (pageNum - 1) * pageSize;
        int end = Math.min(start + pageSize, resultList.size());
        List<Map<String, Object>> pageList = start < resultList.size() ? resultList.subList(start, end) : new ArrayList<>();

        Map<String, Object> result = new HashMap<>();
        result.put("list", pageList);
        result.put("total", resultList.size());
        return AjaxResult.success(result);
    }

    /**
     * 我的订单详情
     */
    @Operation(summary = "我的订单详情")
    @GetMapping("/myOrderDetail")
    public AjaxResult myOrderDetail(@RequestParam String type, @RequestParam Long orderId) {
        Map<String, Object> data = new HashMap<>();
        if ("vehicle".equals(type)) {
            TOrderVehicle vehicle = tOrderVehicleService.selectTOrderVehicleById(orderId);
            if (vehicle == null) {
                return AjaxResult.error("订单不存在");
            }
            data.put("type", "vehicle");
            data.put("order", vehicle);
            // 关联门店信息
            if (vehicle.getStoreId() != null) {
                TStore store = tStoreService.selectTStoreById(vehicle.getStoreId());
                if (store != null) {
                    data.put("storeName", store.getStoreName());
                    data.put("storePhone", store.getContactPhone());
                    data.put("storeAddress", store.getAddress());
                }
            }
        } else {
            TRecycleOrder order = tRecycleOrderService.selectTRecycleOrderById(orderId);
            if (order == null) {
                return AjaxResult.error("订单不存在");
            }
            data.put("type", "waste");
            data.put("order", order);
        }
        return AjaxResult.success(data);
    }

    // ==================== 回收员个人 ====================

    /**
     * 回收员基本信息
     */
    @Operation(summary = "获取回收员基本信息")
    @GetMapping("/recyclerInfo/{userId}")
    public AjaxResult recyclerInfo(@PathVariable("userId") Long userId) {
        TRecycler recycler = tRecyclerService.selectTRecyclerByUserId(userId);
        if (recycler == null) {
            return AjaxResult.error("回收员信息不存在，请先申请成为回收员");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("id", recycler.getId());
        data.put("userId", recycler.getUserId());
        data.put("realName", recycler.getRealName());
        data.put("phone", recycler.getPhone());
        data.put("isOnline", recycler.getIsOnline());
        data.put("totalRecycleCount", recycler.getTotalRecycleCount());
        data.put("totalCommission", recycler.getTotalCommission());
        data.put("status", recycler.getStatus());
        return AjaxResult.success(data);
    }

    /**
     * 切换上线/下线状态
     */
    @Operation(summary = "切换在线状态")
    @PostMapping("/updateOnlineStatus")
    public AjaxResult updateOnlineStatus(@RequestBody Map<String, Object> params) {
        Long recyclerId = Long.valueOf(params.get("recyclerId").toString());
        Long isOnline = Long.valueOf(params.get("isOnline").toString());

        TRecycler recycler = tRecyclerService.selectTRecyclerById(recyclerId);
        if (recycler == null) {
            return AjaxResult.error("回收员不存在");
        }

        TRecycler update = new TRecycler();
        update.setId(recyclerId);
        update.setIsOnline(isOnline);
        if (isOnline == 1L) {
            update.setLastOnlineTime(DateUtils.getNowDate());
        }
        tRecyclerService.updateTRecycler(update);

        return AjaxResult.success(isOnline == 1L ? "已上线" : "已下线");
    }

    /**
     * 回收员业务数据统计
     */
    @Operation(summary = "回收员业务数据统计")
    @GetMapping("/recyclerData/{recyclerId}")
    public AjaxResult recyclerData(@PathVariable("recyclerId") Long recyclerId) {
        TRecycler recycler = tRecyclerService.selectTRecyclerById(recyclerId);
        if (recycler == null) {
            return AjaxResult.error("回收员不存在");
        }

        // 累计废品回收数
        String wasteTotalSql = "select count(*) from t_recycle_order where recycler_id = ? and status = 3";
        Long wasteTotal = jdbcTemplate.queryForObject(wasteTotalSql, Long.class, recyclerId);

        // 今日废品回收数
        String wasteTodaySql = "select count(*) from t_recycle_order where recycler_id = ? and status = 3 and date(complete_time) = curdate()";
        Long wasteToday = jdbcTemplate.queryForObject(wasteTodaySql, Long.class, recyclerId);

        // 累计电动车回收数（已完成+已拉货）
        String vehicleTotalSql = "select count(*) from t_order_vehicle where status in (5,6)";
        Long vehicleTotal = jdbcTemplate.queryForObject(vehicleTotalSql, Long.class);

        // 累计佣金
        BigDecimal totalCommission = recycler.getTotalCommission() != null ? recycler.getTotalCommission() : BigDecimal.ZERO;

        // 累计在线时长
        Long totalOnlineHours = recycler.getTotalOnlineHours() != null ? recycler.getTotalOnlineHours() : 0L;

        Map<String, Object> data = new HashMap<>();
        data.put("totalRecycleCount", recycler.getTotalRecycleCount() != null ? recycler.getTotalRecycleCount() : 0L);
        data.put("totalCommission", totalCommission);
        data.put("wasteTotal", wasteTotal != null ? wasteTotal : 0L);
        data.put("wasteToday", wasteToday != null ? wasteToday : 0L);
        data.put("vehicleTotal", vehicleTotal != null ? vehicleTotal : 0L);
        data.put("totalOnlineHours", totalOnlineHours);
        data.put("isOnline", recycler.getIsOnline());

        return AjaxResult.success(data);
    }

    // ==================== 辅助方法 ====================

    /**
     * 回收员取消电动车订单（非终态可取消）
     */
    @Operation(summary = "回收员取消电动车订单")
    @PostMapping("/cancelVehicleOrder")
    public AjaxResult cancelVehicleOrder(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        String cancelReason = params.get("cancelReason") != null ? params.get("cancelReason").toString() : "";

        TOrderVehicle order = tOrderVehicleService.selectTOrderVehicleById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (!OrderStatus.canCancelByRecycler(order.getStatus())) {
            return AjaxResult.error("当前状态不可取消");
        }

        TOrderVehicle update = new TOrderVehicle();
        update.setId(orderId);
        update.setStatus(7L);
        update.setCancelReason(cancelReason);
        update.setCancelTime(DateUtils.getNowDate());
        tOrderVehicleService.updateTOrderVehicle(update);
        return AjaxResult.success("订单已取消");
    }

    /**
     * 更新回收员统计数据（完成一笔后累加）
     */
    private void updateRecyclerStats(Long recyclerId) {
        if (recyclerId == null) return;
        TRecycler recycler = tRecyclerService.selectTRecyclerById(recyclerId);
        if (recycler == null) return;

        String countSql = "select count(*) from t_recycle_order where recycler_id = ? and status = 3";
        Long totalCount = jdbcTemplate.queryForObject(countSql, Long.class, recyclerId);

        String commissionSql = "select ifnull(sum(recycler_commission), 0) from t_recycle_order where recycler_id = ? and status = 3";
        BigDecimal totalCommission = jdbcTemplate.queryForObject(commissionSql, BigDecimal.class, recyclerId);

        TRecycler update = new TRecycler();
        update.setId(recyclerId);
        update.setTotalRecycleCount(totalCount != null ? totalCount : 0L);
        update.setTotalCommission(totalCommission != null ? totalCommission : BigDecimal.ZERO);
        tRecyclerService.updateTRecycler(update);
    }

    /**
     * 电动车订单状态名称（委托给 OrderStatus 枚举）
     */
    private String getVehicleStatusName(Long status) {
        return OrderStatus.getNameByCode(status);
    }

    /**
     * 废品订单状态名称（委托给 OrderStatus 枚举）
     */
    private String getWasteStatusName(Long status) {
        return OrderStatus.getNameByCode(status);
    }
}
