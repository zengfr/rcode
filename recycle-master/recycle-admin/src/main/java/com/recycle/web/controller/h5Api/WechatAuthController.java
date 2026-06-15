package com.recycle.web.controller.h5Api;

import com.alibaba.fastjson.JSONObject;
import com.recycle.business.domain.TWxUser;
import com.recycle.business.service.ITWxUserService;
import com.recycle.common.config.RecycleConfig;
import com.recycle.common.config.ServerConfig;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.SignUtil;
import com.recycle.common.utils.StringUtils;
import com.recycle.common.utils.WxPayUtils;
import com.recycle.common.utils.file.FileUploadUtils;
import com.recycle.common.utils.file.ImageUtils;
import com.recycle.common.utils.file.MimeTypeUtils;
import com.recycle.h5api.service.H5apiService;
import com.recycle.system.service.ISysConfigService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Map;


/**
 * 微信公众号授权接口控制器
 */
@Controller
@RequestMapping("/h5/wxApi")
public class WechatAuthController {

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ITWxUserService tWxUserService;

    @Autowired
    private H5apiService h5apiService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ServerConfig serverConfig;

    /**
     * 获取微信授权链接
     * @param redirectUri 授权回调地址
     * @return 授权链接
     */
    @GetMapping("/getAuthUrl")
    @ResponseBody
    public AjaxResult getAuthUrl(@RequestParam String redirectUri) {
        try {
            // 构建微信授权链接
            StringBuilder authUrl = new StringBuilder(configService.selectConfigByKey("wx.auth.url"));
            authUrl.append("?appid=").append(configService.selectConfigByKey("wx.appId"))
                    .append("&redirect_uri=").append(redirectUri)
                    .append("&response_type=code")
                    .append("&scope=snsapi_userinfo")  // snsapi_userinfo：弹出授权页面，可获取用户基本信息
                    .append("&state=1")
                    .append("#wechat_redirect&forcePopup=true");
            return AjaxResult.success("获取成功！",authUrl.toString());
        } catch (Exception e) {
            return AjaxResult.error("获取授权链接失败：" + e.getMessage());
        }
    }

    /**
     * 通过code获取用户信息
     * @param code
     * @return
     */
    @GetMapping("/getUserInfo")
    @ResponseBody
    public AjaxResult getUserInfo(@RequestParam String code) {
        try {
            if(StringUtils.isEmpty(code)){
                return AjaxResult.error("code不能为空");
            }
            String appId = configService.selectConfigByKey("wx.appId");
            String appSecret = configService.selectConfigByKey("wx.appSecret");
            JSONObject jsonData =  h5apiService.getWxUserInfo(appId,appSecret,code);// 获取公众号用户信息
            String gzhOpenId =  jsonData.getString("openid");// 获取gzhOpenId
            String subscribe = "",nickname ="",headimgurl="";
            JSONObject userInfo =  jsonData.getJSONObject("userInfo");// 获取userInfo
            if(StringUtils.isEmpty(userInfo.getString("errcode"))){
                //0代表此用户没有关注该公众号，需要唤起关注页面
                subscribe = userInfo.getString("subscribe");
                nickname = userInfo.getString("nickname");//昵称
                headimgurl = userInfo.getString("headimgurl");//头像

            }
            TWxUser wxUser = tWxUserService.selectTWxUserByGzhOpenId(gzhOpenId);
            //存在则直接返回信息,不存在则新增
            if(StringUtils.isNull(wxUser)){
                wxUser = new TWxUser();
                wxUser.setGzhOpenId(gzhOpenId);
                wxUser.setNickname(nickname);
                wxUser.setAvatar(headimgurl);
                wxUser.setCreateBy(gzhOpenId);
                wxUser.setRemark(subscribe);
                tWxUserService.insertTWxUser(wxUser);
            }
            return AjaxResult.success("获取成功！",wxUser);
        } catch (Exception e) {
            return AjaxResult.error("获取用户信息失败：" + e.getMessage());
        }
    }

    //获取加签数据
    @PostMapping("/getSignData")
    @ResponseBody
    public AjaxResult getSignData(HttpServletRequest request)
    {
        String url = request.getParameter("url");
        String appId = configService.selectConfigByKey("wx.appId");
        String appSecret = configService.selectConfigByKey("wx.appSecret");
        Map<String, String> ret = SignUtil.sign(h5apiService.getTicket(appId,appSecret), url);
        ret.put("appId", appId);
        return  AjaxResult.success(ret);
    }

    @GetMapping("/callback")
    public String callback() {
        return "h5/callback";
    }

    @GetMapping("/realName")
    public String realName() {
        return "h5/realName";
    }

    @GetMapping("/penCenter")
    public String penCenter() {
        return "h5/penCenter";
    }

    @GetMapping("/getWxUser/{id}")
    @ResponseBody
    public AjaxResult getWxUser(@PathVariable("id") Long id)
    {
        TWxUser wxUser = tWxUserService.selectTWxUserById(id);
        return  AjaxResult.success(wxUser);
    }

    /**
     * 实名认证
     * @param wxUser
     * @return
     */
    @PostMapping("/saveRealName")
    @ResponseBody
    public AjaxResult saveRealName(TWxUser wxUser)
    {
        wxUser.setIsRealAuth("待审核");
        int row = tWxUserService.updateTWxUser(wxUser);
        if(row > 0){
            return  AjaxResult.success("提交成功",wxUser);
        }else {
            return  AjaxResult.error("提交失败");
        }
    }


    /**
     * 支付回调
     * @param request
     * @param response
     * @return
     * @throws Exception
     */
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
                    /**支付成功,修改报名状态**/
                    String sqlOrderInfo = "update y_apply_form set status = '支付成功' where order_no = '"+orderSn+"'";
                    jdbcTemplate.execute(sqlOrderInfo);
                }
            }
            jsonObject.put("code",0);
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

    /**
     * 退款回调
     * @param jsonData
     * @return
     * @throws Exception
     */
    @ResponseBody
    @PostMapping(value="/refundNotify")
    public JSONObject refundNotifyResult(@RequestBody String jsonData) throws Exception {
        JSONObject rtnData = new JSONObject();
        //转为map格式
        Map<String, String> jsonMap = JSONObject.parseObject(jsonData, Map.class);

        //退款成功后返回一个加密字段resource,以下为解密
        /**
         * 解密需要从resource参数中，获取到ciphertext，nonce，associated_data这三个参数进行解密
         */
        String resource = JSONObject.toJSONString(jsonMap.get("resource"));
        JSONObject object = JSONObject.parseObject(resource);

        String ciphertext = String.valueOf(object.get("ciphertext"));
        String nonce = String.valueOf(object.get("nonce"));
        String associated_data = String.valueOf(object.get("associated_data"));
        String mchV3Key = configService.selectConfigByKey("wechat.mchV3Key");
        String resultStr = WxPayUtils.decryptToString(associated_data.getBytes("UTF-8"), nonce.getBytes("UTF-8"), ciphertext,mchV3Key);
        Map<String, String> reqInfo = JSONObject.parseObject(resultStr, Map.class);

        String refund_status = reqInfo.get("refund_status");//退款状态
        String orderSn = reqInfo.get("out_trade_no"); //订单号
        if (!StringUtils.isEmpty(refund_status) && "SUCCESS".equals(refund_status))  {
            String sn = orderSn.substring(0,2);
            if("sn".equals(sn)){
                /**退款成功,修改报名状态为已退款**/
                String sqlOrderInfo = "update y_apply_form set status = '已退款' where order_no = '"+orderSn+"'";
                jdbcTemplate.execute(sqlOrderInfo);
            }
            rtnData.put("code", "SUCCESS");
            rtnData.put("message", "成功");
        } else {
            rtnData.put("code", "FAIL");
            rtnData.put("message", "失败");
            throw new RuntimeException("退款失败");
        }
        return rtnData;  //返回给前端的参数
    }

    /**
     * 通用上传请求（单个）
     */
    @PostMapping("/upload/{openId}")
    @ResponseBody
    public AjaxResult uploadFile(@PathVariable("openId") String openId, MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = RecycleConfig.getImgPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);

            //获取文件后缀，如果是照片就进行压缩
            String suffix = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
            for (String format : MimeTypeUtils.IMAGE_EXTENSION) {
                if (format.equalsIgnoreCase(suffix)) {
                    String imgPath = RecycleConfig.getProfile()+ fileName.replace("/profile","");
                    ImageUtils.compressImg(imgPath);//压缩图片
                }
            }

            String url = serverConfig.getUrl() + fileName;

            return AjaxResult.success("上传成功",url);
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 获取文件扩展名（带点）
     */
    private static String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf("."));
    }

}
