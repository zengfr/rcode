package com.recycle.web.controller.wxApi;

import com.alibaba.fastjson.JSONObject;
import com.recycle.business.domain.TOrderVehicle;
import com.recycle.business.domain.TRecycleOrder;
import com.recycle.business.domain.TRecycler;
import com.recycle.business.service.ITOrderVehicleService;
import com.recycle.business.service.ITRecycleOrderService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.enums.OrderStatus;
import com.recycle.common.utils.DateUtils;
import com.recycle.common.utils.StringUtils;
import com.recycle.common.utils.WxPayUtils;
import com.recycle.system.service.ISysConfigService;
import com.recycle.web.core.domain.TOrderVehicleParam;
import com.recycle.web.core.domain.TRecycleOrderParam;
import com.recycle.web.core.domain.TRecyclerParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@Tag(name = "订单相关接口", description = "订单相关接口")
@RestController
@RequestMapping("/r2Api/order")
public class OrderApiController extends BaseController {

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ITOrderVehicleService tOrderVehicleService;

    @Autowired
    private ITRecycleOrderService tRecycleOrderService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Operation(summary = "新增电动车订单")
    @PostMapping("/addOrderVehicle")
    @ResponseBody
    public AjaxResult addOrderVehicle(@RequestBody TOrderVehicleParam orderVehicleParam)
    {
        if(StringUtils.isNull(orderVehicleParam.getUserId()) && orderVehicleParam.getUserId() != 0L ){
            return AjaxResult.error("请登录！");
        }
        orderVehicleParam.setOrderNo(initOrderNo(orderVehicleParam.getUserId().toString(),"V"));
        return toAjax(tOrderVehicleService.insertTOrderVehicle(orderVehicleParam.toOrderVehicle(orderVehicleParam)));
    }

    @Operation(summary = "修改电动车订单")
    @PostMapping("/updateOrderVehicle")
    @ResponseBody
    public AjaxResult updateOrderVehicle(@RequestBody TOrderVehicleParam orderVehicleParam)
    {
        if(StringUtils.isNull(orderVehicleParam.getUserId()) && orderVehicleParam.getUserId() != 0L ){
            return AjaxResult.error("请登录！");
        }

        return toAjax(tOrderVehicleService.updateTOrderVehicle(orderVehicleParam.toOrderVehicle(orderVehicleParam)));
    }

    @Operation(summary = "根据车辆订单ID获取订单信息")
    @GetMapping("/getVehicleOrderById/{id}")
    @ResponseBody
    public TOrderVehicleParam getVehicleOrderById(@PathVariable("id") Long id)
    {
        TOrderVehicleParam orderVehicleParam = new TOrderVehicleParam();
        return orderVehicleParam.toOrderVehicleParam(tOrderVehicleService.selectTOrderVehicleById(id));
    }

    @Operation(summary = "电动车订单列表查询")
    @Parameter(name = "userId", description = "用户ID（必填）", required = true)
    @Parameter(name = "status", description = "订单状态（可选）：1=待报价, 2=待打款, 3=已成交, 4=已取消")
    @GetMapping("/vehicleOrderList")
    @ResponseBody
    public AjaxResult vehicleOrderList(@RequestParam Long userId,
                                        @RequestParam(required = false) Long status)
    {
        TOrderVehicle query = new TOrderVehicle();
        query.setUserId(userId);
        if (status != null && status > 0) {
            query.setStatus(status);
        }
        List<TOrderVehicle> list = tOrderVehicleService.selectTOrderVehicleList(query);
        TOrderVehicleParam param = new TOrderVehicleParam();
        List<TOrderVehicleParam> resultList = param.toOrderVehicleParamList(list);
        return AjaxResult.success(resultList);
    }

    @Operation(summary = "新增回收订单")
    @PostMapping("/addRecycleOrder")
    @ResponseBody
    public AjaxResult addRecycleOrder(@RequestBody TRecycleOrderParam recycleOrderParam)
    {
        if(StringUtils.isNull(recycleOrderParam.getUserId()) && recycleOrderParam.getUserId() != 0L ){
            return AjaxResult.error("请登录！");
        }
        recycleOrderParam.setOrderNo(initOrderNo(recycleOrderParam.getUserId().toString(),"R"));
        return toAjax(tRecycleOrderService.insertTRecycleOrder(recycleOrderParam.toRecycleOrder(recycleOrderParam)));
    }

    @Operation(summary = "修改回收订单")
    @PostMapping("/updateRecycleOrder")
    @ResponseBody
    public AjaxResult updateRecycleOrder(@RequestBody TRecycleOrderParam recycleOrderParam)
    {
        if(StringUtils.isNull(recycleOrderParam.getUserId()) && recycleOrderParam.getUserId() != 0L ){
            return AjaxResult.error("请登录！");
        }
        return toAjax(tRecycleOrderService.updateTRecycleOrder(recycleOrderParam.toRecycleOrder(recycleOrderParam)));
    }

    @Operation(summary = "根据回收订单ID获取订单信息")
    @GetMapping("/getRecycleOrderById/{id}")
    @ResponseBody
    public TRecycleOrderParam getRecycleOrderById(@PathVariable("id") Long id)
    {
        TRecycleOrderParam recycleOrderParam = new TRecycleOrderParam();
        return recycleOrderParam.toRecycleOrderParam(tRecycleOrderService.selectTRecycleOrderById(id));
    }

    @Operation(summary = "回收订单列表查询")
    @Parameter(name = "userId", description = "用户ID（必填）", required = true)
    @Parameter(name = "status", description = "订单状态（可选）：1=待接单, 2=待上门, 3=已完成, 4=已取消")
    @GetMapping("/recycleOrderList")
    @ResponseBody
    public AjaxResult recycleOrderList(@RequestParam Long userId,
                                        @RequestParam(required = false) Long status)
    {
        TRecycleOrder query = new TRecycleOrder();
        query.setUserId(userId);
        if (status != null && status > 0) {
            query.setStatus(status);
        }
        List<TRecycleOrder> list = tRecycleOrderService.selectTRecycleOrderList(query);
        TRecycleOrderParam param = new TRecycleOrderParam();
        List<TRecycleOrderParam> resultList = param.toRecycleOrderParamList(list);
        return AjaxResult.success(resultList);
    }

    @Operation(summary = "取消订单")
    @Parameter(name = "cancelType", description = "取消类型：recycle(回收订单)/vehicle(车辆订单)", required = true)
    @Parameter(name = "cancelReason", description = "取消原因", required = true)
    @PostMapping("/cancelOrder/{orderId}")
    @ResponseBody
    public AjaxResult cancelOrder(@PathVariable("orderId") Long orderId,@RequestParam String cancelType,@RequestParam String cancelReason)
    {
        int row = 0;
        if("recycle".equals(cancelType)){
            //取消回收订单
            TRecycleOrder recycleOrder = new TRecycleOrder();
            recycleOrder.setId(orderId);
            recycleOrder.setStatus(4L);
            recycleOrder.setCancelReason(cancelReason);
            recycleOrder.setCancelTime(DateUtils.getNowDate());
            row = tRecycleOrderService.updateTRecycleOrder(recycleOrder);
        }else {
            //取消车辆订单
            TOrderVehicle orderVehicle = new TOrderVehicle();
            orderVehicle.setId(orderId);
            orderVehicle.setStatus(7L);
            orderVehicle.setCancelReason(cancelReason);
            orderVehicle.setCancelTime(DateUtils.getNowDate());
            row = tOrderVehicleService.updateTOrderVehicle(orderVehicle);
        }
        return toAjax(row);
    }

    @Operation(summary = "接单_回收订单")
    @Parameter(name = "recyclerId", description = "回收员ID", required = true)
    @PostMapping("/acceptOrder/{orderId}")
    @ResponseBody
    public AjaxResult acceptOrder(@PathVariable("orderId") Long orderId,@RequestParam Long recyclerId)
    {
        TRecycleOrder recycleOrder = new TRecycleOrder();
        recycleOrder.setId(orderId);
        recycleOrder.setStatus(OrderStatus.PENDING_VISIT.getCode());//待上门
        recycleOrder.setRecyclerId(recyclerId);
        int row = tRecycleOrderService.updateTRecycleOrder(recycleOrder);
        return toAjax(row);
    }

    @Operation(summary = "车辆订单_完成")
    @PostMapping("/orderVehicleComplete")
    @ResponseBody
    public AjaxResult orderVehicleComplete(@RequestBody TOrderVehicleParam orderVehicleParam)
    {
        TOrderVehicle order = tOrderVehicleService.selectTOrderVehicleById(orderVehicleParam.getId());
        if (order == null) {
            return AjaxResult.error("订单不存在");
        }
        if (order.getStatus() != 5L) {
            return AjaxResult.error("仅待打款状态的订单可完成");
        }
        orderVehicleParam.setStatus(OrderStatus.COMPLETED.getCode());
        orderVehicleParam.setIsPaid(1L);
        orderVehicleParam.setPayTime(DateUtils.getNowDate());
        orderVehicleParam.setCompleteTime(DateUtils.getNowDate());
        int row = tOrderVehicleService.updateTOrderVehicle(orderVehicleParam.toOrderVehicle(orderVehicleParam));
        return toAjax(row);
    }

    @Operation(summary = "回收订单_完成")
    @PostMapping("/completeOrder")
    @ResponseBody
    public AjaxResult completeOrder(@RequestBody TRecycleOrderParam recycleOrderParam)
    {
        recycleOrderParam.setStatus(OrderStatus.COMPLETED.getCode());//已完成
        int row = tRecycleOrderService.updateTRecycleOrder(recycleOrderParam.toRecycleOrder(recycleOrderParam));
        return toAjax(row);
    }

    public String initOrderNo(String mId,String type){
        String sql = "select ifnull(max(t.id +1),10001) id from t_order_vehicle t";
        if(type.equals("R")){
            sql = "select ifnull(max(t.id +1),10001) id from t_recycle_order t";
        }
        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql);
        String orderId = mId + list.get(0).get("id").toString();
        return StringUtils.createOrderNo(type,orderId);
     }


    public AjaxResult wxpayExtendOrder( String roomNum){

        String description ="";
        JSONObject jsonParams = new JSONObject();
        jsonParams.put("appid",configService.selectConfigByKey("wechat.appid"));//小程序ID
        jsonParams.put("mchId",configService.selectConfigByKey("wechat.mchid"));//商户id
        jsonParams.put("mchV3Key",configService.selectConfigByKey("wechat.mchV3Key"));//APIv3密钥
        jsonParams.put("notifyUrl",configService.selectConfigByKey("wechat.notifyUrl"));//支付成功回调地址
        jsonParams.put("mchSerialNo",configService.selectConfigByKey("wechat.mch.serial.no"));//商户证书序列号
        jsonParams.put("privateKey",configService.selectConfigByKey("wechat.mch.private.key"));//证书私钥
//        jsonParams.put("orderNo",orderExtend.getOrderNo());
//        jsonParams.put("openId",orderExtend.getOpenId());
//        jsonParams.put("rechargeAmount",orderExtend.getActualPayment());
        jsonParams.put("description",description);
        //初始化微信统一下单接口
        Map<String,String> result = WxPayUtils.initWechatPay(jsonParams);
        if(StringUtils.isNotNull(result)){
//            tOrderExtendService.insertTOrderExtend(orderExtend);
            return  AjaxResult.success("微信支付",result);
        }else{
            return AjaxResult.success("失败",result);
        }
    }

}
