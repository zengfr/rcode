package com.recycle.web.controller.wxApi;

import com.alibaba.fastjson.JSONObject;
import com.recycle.business.domain.TWxUser;
import com.recycle.business.service.ITWxUserService;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.AesUtils;
import com.recycle.common.utils.StringUtils;
import com.recycle.common.utils.WxPayUtils;
import com.recycle.common.utils.http.HttpUtils;
import com.recycle.system.service.ISysConfigService;
import com.recycle.web.core.domain.TWxUserParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedReader;
import java.io.IOException;

@Tag(name = "用户相关接口", description = "用户相关信息接口")
@Controller
@RequestMapping("/r2Api/user")
public class WxUserApiController extends BaseController {

    @Autowired
    private ITWxUserService tWxUserService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /** 用户端应用类型标识 */
    private static final String APPTYPE_USER = "user";

    @Operation(summary = "小程序登录")
    @ResponseBody
    @GetMapping(value="/login")
    public AjaxResult login(HttpServletRequest request) throws Exception{
        String code = request.getParameter("code");
        String encryptedData = request.getParameter("encryptedData");
        String iv = request.getParameter("iv");

        //登录凭证不能为空
        if (StringUtils.isEmpty(code)) {
            return AjaxResult.error("登录凭证(code)不能为空");
        }
        // 微信小程序ID
        String appid= configService.selectConfigByKey("wechat.appid");
        // 微信小程序秘钥
        String secret = configService.selectConfigByKey("wechat.secret");
        TWxUser wxUser = new TWxUser();

        // 根据小程序穿过来的code想这个url发送请求
        String url = "https://api.weixin.qq.com/sns/jscode2session";
        String param = "appid=" + appid + "&secret=" + secret + "&js_code=" + code + "&grant_type=authorization_code";
        

        try {

            // 发送请求，返回Json字符串
        String str = HttpUtils.sendGet(url, param);
        // 转成Json对象 获取openid
        JSONObject jsonObject = JSONObject.parseObject(str);
        // 我们需要的openid，在一个小程序中，openid是唯一的
        String openid = jsonObject.get("openid").toString();
        //获取会话密钥（session_key）
        String session_key = jsonObject.get("session_key").toString();

            String result = AesUtils.decrypt(encryptedData, session_key, iv, "UTF-8");
            if (StringUtils.isNotEmpty(result)) {
                TWxUser tWxUser = tWxUserService.selectTWxUserByOpenId(openid);
                //判断该用户是否存在
                if(StringUtils.isNull(tWxUser)){
                    wxUser = initWxUser(wxUser,result,openid);
                    tWxUserService.insertTWxUser(wxUser);
                }else {
                    wxUser = tWxUser;
                    wxUser = initWxUser(wxUser,result,openid);
                    tWxUserService.updateTWxUser(wxUser);
                }
            }else {
                return AjaxResult.error("登录失败！");
            }
        } catch (Exception e) {
            e.printStackTrace();
             return AjaxResult.error("登录异常！"+e.getMessage());
        }
        return  AjaxResult.success("登录成功",wxUser);
    }

    public TWxUser initWxUser(TWxUser wxUser,String result,String openid){
        JSONObject userInfo = JSONObject.parseObject(result);
        wxUser.setOpenid(openid);
        wxUser.setApptype(APPTYPE_USER);
        String newNickName = userInfo.getString("nickName");
        String nickName = wxUser.getNickname();
        if("微信用户".equals(nickName) || StringUtils.isEmpty(nickName)){
            nickName = newNickName;
        }
        if(StringUtils.isEmpty(nickName)){
            nickName = "微信用户";
        }
        String avatarUrl = wxUser.getAvatar();
        if(StringUtils.isEmpty(avatarUrl)){
            avatarUrl = userInfo.getString("avatarUrl");
        }
        wxUser.setNickname(nickName);
        wxUser.setAvatar(avatarUrl);
        return wxUser;
    }

    @Operation(summary = "获取小程序用户手机号")
    @ResponseBody
    @GetMapping(value="/getPhoneNumber")
    public AjaxResult getPhoneNumber(String code) {
        //登录凭证不能为空
        if (StringUtils.isEmpty(code)) {
            return AjaxResult.error("凭证(code)不能为空");
        }
        // 微信小程序ID
        String appid= configService.selectConfigByKey("wechat.appid");
        // 微信小程序秘钥
        String secret = configService.selectConfigByKey("wechat.secret");
        // 根据小程序穿过来的code想这个url发送请求
        String token_url = "https://api.weixin.qq.com/cgi-bin/token";
        String param = "appid=" + appid + "&secret=" + secret  + "&grant_type=client_credential";
        // 发送请求，返回Json字符串
        String str = HttpUtils.sendGet(token_url, param);
        // 转成Json对象 获取access_token
        JSONObject jsonToken = JSONObject.parseObject(str);

        String accessToken = jsonToken.getString("access_token");
        if (StringUtils.isEmpty(accessToken)) {
            return AjaxResult.error("获取失败！");
        }
        //获取phone
        String url = "https://api.weixin.qq.com/wxa/business/getuserphonenumber"
                + "?access_token=" + accessToken;
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("code", code);
        String reqJsonStr = jsonObject.toJSONString();
        JSONObject phone = JSONObject.parseObject(HttpUtils.sendPost(url, reqJsonStr));
        return AjaxResult.success(phone);
    }

    @Operation(summary = "根据openId获取用户信息")
    @GetMapping("/getWxUserByOpenId/{openId}")
    @ResponseBody
    public TWxUserParam getWxUserByOpenId(@PathVariable("openId") String openId) {
        TWxUserParam wxUserParam =new TWxUserParam();
        TWxUser wxUser = tWxUserService.selectTWxUserByOpenId(openId);
        return wxUserParam.toWxUserParam(wxUser);
    }

    @Operation(summary = "根据用户ID获取用户信息")
    @GetMapping("/getWxUserById/{userId}")
    @ResponseBody
    public TWxUserParam getWxUserById(@PathVariable("userId") Long userId) {
        TWxUserParam wxUserParam =new TWxUserParam();
        TWxUser wxUser = tWxUserService.selectTWxUserById(userId);
        return wxUserParam.toWxUserParam(wxUser);
    }

    @Operation(summary = "更新用户信息")
    @PostMapping("/updateWxUser")
    @ResponseBody
    public AjaxResult updateWxUser(@RequestBody TWxUserParam wxUserParam)
    {
        if(StringUtils.isEmpty(wxUserParam.getOpenid())){
            return AjaxResult.error("请登录！");
        }
        return toAjax(tWxUserService.updateTWxUser(wxUserParam.toWxUser(wxUserParam)));
    }


    @Operation(summary = "实名认证")
    @PostMapping("/realName")
    @ResponseBody
    public AjaxResult realName(@RequestBody TWxUserParam wxUserParam)
    {
        if(StringUtils.isEmpty(wxUserParam.getOpenid())){
            return AjaxResult.error("请登录！");
        }
        return toAjax(tWxUserService.updateTWxUser(wxUserParam.toWxUser(wxUserParam)));
    }


}
