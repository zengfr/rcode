package com.recycle.common.utils;

import com.alibaba.fastjson.JSONObject;
import com.recycle.common.utils.http.HttpUtils;
import org.apache.shiro.cache.Cache;
import org.apache.shiro.cache.CacheManager;

public class WeChatUtil {

    public static JSONObject getOpenId(String appId,String appSecret,String code){
        String url = "https://api.weixin.qq.com/sns/oauth2/access_token";
        String param = "appid=" + appId + "&secret=" + appSecret + "&code=" + code + "&grant_type=authorization_code";
        // 向微信服务器发送get请求获取openIdStr
        String openIdStr = HttpUtils.sendGet(url, param);
        JSONObject json = JSONObject.parseObject(openIdStr);// 转成Json格式
        String openId = json.getString("openid");// 获取openId
        String accessToken = json.getString("access_token");// 获取accessToken
        JSONObject userInfo = userInfo(openId,accessToken);
        json.put("userInfo",userInfo);
        return json;
    }

    public static JSONObject userInfo(String openId, String accessToken){
        String url = "https://api.weixin.qq.com/sns/userinfo";
        String param = "access_token=" + accessToken + "&openid=" + openId +"&lang=zh_CN";
        // 向微信服务器发送get请求获取userInfo
        String userInfo = HttpUtils.sendGet(url, param);
        JSONObject json = JSONObject.parseObject(userInfo);// 转成Json格式
        return json;
    }

    /**
     * 官方文档：https://developers.weixin.qq.com/doc/offiaccount/OA_Web_Apps/JS-SDK.html#62
     *
     * 获取jsapi_ticket
     *
     *
     *  生成签名之前必须先了解一下jsapi_ticket，jsapi_ticket是公众号用于调用微信JS接口的临时票据。
     *  正常情况下，jsapi_ticket的有效期为7200秒，通过access_token来获取。
     *  由于获取jsapi_ticket的api调用次数非常有限，频繁刷新jsapi_ticket会导致api调用受限，影响自身业务，开发者必须在自己的服务全局缓存jsapi_ticket 。
     *
     * 参考以下文档获取access_token（有效期7200秒，开发者必须在自己的服务全局缓存access_token）：
     * https://developers.weixin.qq.com/doc/offiaccount/Basic_Information/Get_access_token.html
     *
     * 用第一步拿到的access_token 采用http GET方式请求获得jsapi_ticket（有效期7200秒，开发者必须在自己的服务全局缓存jsapi_ticket）：
     * https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token=ACCESS_TOKEN&type=jsapi
     *
     * @return
     */
    public static String getJsapiTicket(CacheManager cacheManager, String appid, String secret, String openId) {
        String accessToken = getAccessToken(cacheManager, appid, secret);
        // 读取缓存jsapi_ticket 没有就存入
        Cache ticketCache = cacheManager.getCache("ticket");
        Object ticket = ticketCache.get("ticket_"+openId);
        try {
            if (StringUtils.isNull(ticket))
            {
                ticket = getTicket(accessToken);
                ticketCache.put("ticket_"+openId, ticket);
            }
            return ticket.toString();
        }catch (Exception e){
            e.printStackTrace();
            return  "";
        }
    }

    public static String getTicket(String accessToken){
        String url="https://api.weixin.qq.com/cgi-bin/ticket/getticket";
        String param = "access_token=" +accessToken + "&type=jsapil" ;
        // 向微信服务器发送get请求获取accessToken
        String accessTokenStr = HttpUtils.sendGet(url, param);
        JSONObject json = JSONObject.parseObject(accessTokenStr);// 转成Json格式
        String ticket = json.getString("ticket");// 获取ticket
        return ticket;
    }

    public static String getAccessToken(CacheManager cacheManager, String appId, String appSecret){
        // 读取缓存accessToken 没有就存入
        Cache accessTokenCache = cacheManager.getCache("accessTokenCache");
        Object accessToken = accessTokenCache.get("accessToken");
        try {
            if (StringUtils.isNull(accessToken))
            {
                String url = "https://api.weixin.qq.com/cgi-bin/token";
                String param = "appid=" + appId + "&secret=" + appSecret+"&grant_type=client_credential" ;
                // 向微信服务器发送get请求获取accessToken
                String accessTokenStr = HttpUtils.sendGet(url, param);
                JSONObject json = JSONObject.parseObject(accessTokenStr);// 转成Json格式
                accessToken = json.getString("access_token");// 获取accessToken
                accessTokenCache.put("accessToken", accessToken);
            }
            return accessToken.toString();
        }catch (Exception e){
            e.printStackTrace();
            return  "";
        }
    }
}