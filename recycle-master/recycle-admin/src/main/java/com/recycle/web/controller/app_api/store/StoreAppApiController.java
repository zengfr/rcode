package com.recycle.web.controller.app_api.store;

import com.alibaba.fastjson.JSONObject;
import com.recycle.business.domain.TOrderVehicle;
import com.recycle.business.domain.TStore;
import com.recycle.business.domain.TWxUser;
import com.recycle.business.service.ITOrderVehicleService;
import com.recycle.business.service.ITStoreService;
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
import com.recycle.web.core.domain.TStoreParam;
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
 * 门店端API控制器
 * 状态流: 1待接单→2待上门→3待确认价格→4已成交→5待打款→6已完成→7已取消
 *
 * @author recycle
 * @date 2026-06-15
 */
@Tag(name = "门店端接口", description = "门店端小程序专用API接口")
@RestController
@RequestMapping("/r2Api/storeApp")
public class StoreAppApiController extends BaseController {

    @Autowired
    private ITOrderVehicleService tOrderVehicleService;

    @Autowired
    private ITStoreService tStoreService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ITWxUserService tWxUserService;

    @Autowired
    private ISysConfigService configService;

    /** 门店端应用类型标识 */
    private static final String APPTYPE_STORE = "store";

    /**
     * 门店端微信登录（与用户端流程一致，使用门店端 appid 配置）
     */
    @Operation(summary = "门店端微信登录")
    @GetMapping("/login")
    public AjaxResult login(HttpServletRequest request) throws Exception {
        String code = request.getParameter("code");
        String encryptedData = request.getParameter("encryptedData");
        String iv = request.getParameter("iv");

        if (StringUtils.isEmpty(code)) {
            return AjaxResult.error("登录凭证(code)不能为空");
        }
        // 门店端小程序ID与秘钥（使用独立配置key）
        String appid = configService.selectConfigByKey("wechat.store.appid");
        String secret = configService.selectConfigByKey("wechat.store.secret");

        // 用 code 换 openid + session_key
        String url = "https://api.weixin.qq.com/sns/jscode2session";
        String param = "appid=" + appid + "&secret=" + secret + "&js_code=" + code + "&grant_type=authorization_code";
        String str = HttpUtils.sendGet(url, param);
        JSONObject jsonObject = JSONObject.parseObject(str);
        String openid = jsonObject.get("openid").toString();
        String session_key = jsonObject.get("session_key").toString();

        TWxUser wxUser = new TWxUser();
        try {
            String result = AesUtils.decrypt(encryptedData, session_key, iv, "UTF-8");
            if (StringUtils.isNotEmpty(result)) {
                TWxUser existUser = tWxUserService.selectTWxUserByOpenId(openid);
                if (StringUtils.isNull(existUser)) {
                    // 新用户注册，标记为门店端
                    wxUser = initStoreWxUser(wxUser, result, openid);
                    tWxUserService.insertTWxUser(wxUser);
                } else {
                    wxUser = existUser;
                    wxUser = initStoreWxUser(wxUser, result, openid);
                    tWxUserService.updateTWxUser(wxUser);
                }
            } else {
                return AjaxResult.error("登录失败！");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 查询关联门店（t_store.user_id = t_wx_user.id）
        TStore store = tStoreService.selectTStoreByUserId(wxUser.getId());

        // 组装返回结果
        Map<String, Object> result = new HashMap<>();
        TWxUserParam param2 = new TWxUserParam();
        result.put("userInfo", param2.toWxUserParam(wxUser));
        result.put("storeId", store != null ? store.getId() : null);
        result.put("storeName", store != null ? store.getStoreName() : null);
        return AjaxResult.success("登录成功", result);
    }

    /**
     * 初始化门店端微信用户信息
     */
    public TWxUser initStoreWxUser(TWxUser wxUser, String result, String openid) {
        JSONObject userInfo = JSONObject.parseObject(result);
        wxUser.setOpenid(openid);
        wxUser.setApptype(APPTYPE_STORE);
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
     * 门店端获取小程序用户手机号（使用门店端 appid 配置）
     */
    @Operation(summary = "门店端获取手机号")
    @GetMapping("/getPhoneNumber")
    public AjaxResult getPhoneNumber(String code) {
        if (StringUtils.isEmpty(code)) {
            return AjaxResult.error("凭证(code)不能为空");
        }
        String appid = configService.selectConfigByKey("wechat.store.appid");
        String secret = configService.selectConfigByKey("wechat.store.secret");
        // 获取 access_token
        String token_url = "https://api.weixin.qq.com/cgi-bin/token";
        String param = "appid=" + appid + "&secret=" + secret + "&grant_type=client_credential";
        String str = HttpUtils.sendGet(token_url, param);
        JSONObject jsonToken = JSONObject.parseObject(str);
        String accessToken = jsonToken.getString("access_token");
        if (StringUtils.isEmpty(accessToken)) {
            return AjaxResult.error("获取失败！");
        }
        // 获取手机号
        String url = "https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token=" + accessToken;
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("code", code);
        String reqJsonStr = jsonObject.toJSONString();
        JSONObject phone = JSONObject.parseObject(HttpUtils.sendPost(url, reqJsonStr));
        return AjaxResult.success(phone);
    }

    /**
     * 门店订单列表查询（按storeId+status）
     */
    @Operation(summary = "门店订单列表")
    @GetMapping("/orderList")
    public AjaxResult orderList(@RequestParam Long storeId,
                                @RequestParam(required = false) Long status,
                                @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                                @RequestParam(required = false, defaultValue = "10") Integer pageSize) {
        TOrderVehicle query = new TOrderVehicle();
        query.setStoreId(storeId);
        if (status != null) {
            query.setStatus(status);
        }

        startPage();
        List<TOrderVehicle> list = tOrderVehicleService.selectTOrderVehicleList(query);

        // 统计各状态数量
        Map<String, Long> statusCounts = new HashMap<>();
        for (long s = 1; s <= 7; s++) {
            String sql = "select count(*) from t_order_vehicle where store_id = ? and status = ?";
            Long count = jdbcTemplate.queryForObject(sql, Long.class, storeId, s);
            statusCounts.put(getStatusKey(s), count != null ? count : 0L);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", new PageInfo(list).getTotal());
        result.put("statusCounts", statusCounts);
        return AjaxResult.success(result);
    }

    /**
     * 订单详情
     */
    @Operation(summary = "订单详情")
    @GetMapping("/orderDetail/{id}")
    public AjaxResult orderDetail(@PathVariable("id") Long id) {
        TOrderVehicle order = tOrderVehicleService.selectTOrderVehicleById(id);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        TOrderVehicleParam param = new TOrderVehicleParam();
        return AjaxResult.success(param.toOrderVehicleParam(order));
    }

    /**
     * 门店确认接单（status 1→2），标记车辆为待上门状态
     * 回收员端即可在门店列表中看到该车辆
     */
    @Operation(summary = "门店确认接单")
    @PostMapping("/acceptOrder")
    public AjaxResult acceptOrder(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Long storeId = Long.valueOf(params.get("storeId").toString());

        TOrderVehicle order = tOrderVehicleService.selectTOrderVehicleById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (!storeId.equals(order.getStoreId())) {
            return AjaxResult.error("该订单不属于当前门店");
        }
        if (order.getStatus() != 1L) {
            return AjaxResult.error("仅待接单状态的订单可操作");
        }

        TOrderVehicle update = new TOrderVehicle();
        update.setId(orderId);
        update.setStatus(2L);
        tOrderVehicleService.updateTOrderVehicle(update);
        return AjaxResult.success("已接单，等待回收员上门");
    }

    /**
     * 店主取消订单（仅status=1待接单可取消）
     */
    @Operation(summary = "店主取消订单")
    @PostMapping("/cancelOrder")
    public AjaxResult cancelOrder(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Long storeId = Long.valueOf(params.get("storeId").toString());
        String cancelReason = params.get("cancelReason") != null ? params.get("cancelReason").toString() : "";

        TOrderVehicle order = tOrderVehicleService.selectTOrderVehicleById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (!storeId.equals(order.getStoreId())) {
            return AjaxResult.error("该订单不属于当前门店");
        }
        if (order.getStatus() != 1L) {
            return AjaxResult.error("仅待接单状态的订单可取消");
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
     * 店主创建回收订单
     */
    @Operation(summary = "店主创建回收订单")
    @PostMapping("/createOrder")
    public AjaxResult createOrder(@RequestBody TOrderVehicleParam orderParam) {
        if (orderParam.getStoreId() == null) {
            return AjaxResult.error("门店ID不能为空");
        }
        if (StringUtils.isEmpty(orderParam.getFrameNo())) {
            return AjaxResult.error("车架号不能为空");
        }
        orderParam.setStatus(1L);
        orderParam.setOrderNo(initOrderNo("V"));
        TOrderVehicle entity = orderParam.toOrderVehicle(orderParam);
        int rows = tOrderVehicleService.insertTOrderVehicle(entity);
        if (rows > 0) {
            Map<String, Object> data = new HashMap<>();
            data.put("orderId", entity.getId());
            data.put("orderNo", entity.getOrderNo());
            return AjaxResult.success("下单成功", data);
        }
        return AjaxResult.error("下单失败");
    }

    /**
     * 店主确认价格（status 3→4）
     */
    @Operation(summary = "店主确认成交价格")
    @PostMapping("/confirmDeal")
    public AjaxResult confirmDeal(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Long storeId = Long.valueOf(params.get("storeId").toString());
        BigDecimal dealPrice = new BigDecimal(params.get("dealPrice").toString());

        TOrderVehicle order = tOrderVehicleService.selectTOrderVehicleById(orderId);
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (!storeId.equals(order.getStoreId())) {
            return AjaxResult.error("该订单不属于当前门店");
        }
        if (!OrderStatus.PENDING_CONFIRM.getCode().equals(order.getStatus())) {
            return AjaxResult.error("仅待确认价格状态的订单可操作");
        }
        if (dealPrice.compareTo(BigDecimal.ZERO) <= 0) {
            return AjaxResult.error("成交价格必须大于0");
        }

        TOrderVehicle update = new TOrderVehicle();
        update.setId(orderId);
        update.setStatus(OrderStatus.DEALED.getCode());
        update.setTotalAmount(dealPrice);
        tOrderVehicleService.updateTOrderVehicle(update);
        return AjaxResult.success("已确认成交");
    }

    /**
     * 门店信息
     */
    @Operation(summary = "获取门店信息")
    @GetMapping("/storeInfo/{storeId}")
    public AjaxResult storeInfo(@PathVariable("storeId") Long storeId) {
        TStore store = tStoreService.selectTStoreById(storeId);
        if (store == null) {
            return AjaxResult.error("门店不存在");
        }
        TStoreParam param = new TStoreParam();
        return AjaxResult.success(param.toStoreParam(store));
    }

    /**
     * 门店业务数据统计
     */
    @Operation(summary = "门店业务数据统计")
    @GetMapping("/storeData/{storeId}")
    public AjaxResult storeData(@PathVariable("storeId") Long storeId) {
        // 当前未完成订单统计(status=1-5)
        String currentSql = "select count(*) as cnt, ifnull(sum(case when status in (1,2,3) then offer_price when status in (4,5) then total_amount else 0 end),0) as amt from t_order_vehicle where store_id = ? and status in (1,2,3,4,5)";
        Map<String, Object> currentData = jdbcTemplate.queryForMap(currentSql, storeId);

        // 累计已完成统计(status=6)
        String totalSql = "select count(*) as cnt, ifnull(sum(total_amount),0) as amt from t_order_vehicle where store_id = ? and status = 6";
        Map<String, Object> totalData = jdbcTemplate.queryForMap(totalSql, storeId);

        TStore store = tStoreService.selectTStoreById(storeId);

        Map<String, Object> result = new HashMap<>();
        result.put("currentVehicles", currentData.get("cnt"));
        result.put("currentAmount", currentData.get("amt"));
        result.put("totalDealCount", totalData.get("cnt"));
        result.put("totalDealAmount", totalData.get("amt"));
        result.put("profitAmount", store != null && store.getTotalCommission() != null ? store.getTotalCommission() : BigDecimal.ZERO);
        return AjaxResult.success(result);
    }

    /**
     * 生成订单编号
     */
    private String initOrderNo(String type) {
        String sql = "select ifnull(max(t.id + 1), 10001) id from t_order_vehicle t";
        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql);
        String idStr = list.get(0).get("id").toString();
        return StringUtils.createOrderNo(type, idStr);
    }

    /**
     * 状态映射（委托给 OrderStatus 枚举）
     */
    private String getStatusKey(Long status) {
        return OrderStatus.toStoreKey(status);
    }
}
