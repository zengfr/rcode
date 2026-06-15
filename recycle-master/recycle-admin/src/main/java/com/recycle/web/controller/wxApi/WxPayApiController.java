package com.recycle.web.controller.wxApi;

import com.alibaba.fastjson.JSONObject;
import com.recycle.business.domain.TWxUser;
import com.recycle.business.service.ITWxUserService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.utils.StringUtils;
import com.recycle.common.utils.WxPayUtils;
import com.recycle.system.service.ISysConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.io.BufferedReader;
import java.io.IOException;

@Tag(name = "微信支付相关接口", description = "微信支付相关信息接口")
@Controller
@RequestMapping("/r2Api/wxPay")
public class WxPayApiController extends BaseController {

    @Autowired
    private ITWxUserService tWxUserService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Operation(summary = "支付回调")
    @ResponseBody
    @PostMapping(value="/payNotify")
    public JSONObject payNotifyUrl(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");
        JSONObject jsonObject = new JSONObject();
        try {
            StringBuilder signStr = new StringBuilder();
            signStr.append(request.getHeader("Wechatpay-Timestamp")).append("\n");
            signStr.append(request.getHeader("Wechatpay-Nonce")).append("\n");
            BufferedReader br = request.getReader();
            String str = null;
            StringBuilder builder = new StringBuilder();
            while ((str = br.readLine()) != null) {
                builder.append(str);
            }
            signStr.append(builder.toString()).append("\n");
            //进行验签，确保请求来自微信
            if (!WxPayUtils.signVerify(request.getHeader("Wechatpay-Serial"),
                    signStr.toString(), request.getHeader("Wechatpay-Signature"))) {
                jsonObject.put("code",500);
                jsonObject.put("message","sign error");
                return jsonObject;
            }
            //解密报文
            String info = WxPayUtils.decryptOrder(builder.toString());
            JSONObject jsonInfo = JSONObject.parseObject(info);
            String orderSn = jsonInfo.getString("out_trade_no");
            JSONObject jsonPayer = JSONObject.parseObject(jsonInfo.getString("payer"));
            String openid =jsonPayer.getString("openid");
            if(StringUtils.isNotEmpty(orderSn)) {
                String sn = orderSn.substring(0,2);
                if("sn".equals(sn)){
                    /**支付成功,修改订单信息**/

                }
            }
            TWxUser tWxUser = tWxUserService.selectTWxUserByOpenId(openid);
            jsonObject.put("code",0);
            jsonObject.put("data",tWxUser);
            jsonObject.put("message","支付成功");
        } catch (IOException e) {
            e.printStackTrace();
            jsonObject.put("code",500);
            jsonObject.put("data","");
            jsonObject.put("message","支付失败");
            return jsonObject;
        } finally {
        }
        return jsonObject;
    }


}
