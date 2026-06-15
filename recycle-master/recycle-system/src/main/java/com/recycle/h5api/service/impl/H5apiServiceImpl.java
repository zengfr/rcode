package com.recycle.h5api.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.recycle.common.config.RecycleConfig;
import com.recycle.common.utils.DateUtils;
import com.recycle.common.utils.QRCodeUtils;
import com.recycle.common.utils.StringUtils;
import com.recycle.common.utils.file.FileUploadUtils;
import com.recycle.common.utils.http.HttpUtils;
import com.recycle.h5api.service.H5apiService;
import com.recycle.system.domain.SysConfig;
import com.recycle.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class H5apiServiceImpl implements H5apiService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ISysConfigService configService;

    /**
     * 生二维码
     */
    @Override
    public String createQrCode(String orderNo,String type) throws IOException
    {
        // 文件路径
        String uploadPath = RecycleConfig.getQRcode();
        String fileName = orderNo+"_"+type+".jpg";
        String fileUrl = FileUploadUtils.getPathFileName(uploadPath, fileName);
        try {
            QRCodeUtils.createCode(orderNo, uploadPath, fileName,false);
        }catch (Exception e){
            e.getMessage();
        }
        return fileUrl;
    }

    /**
     * 根据openid判断是否存在
     */
    @Override
    public List<Map<String, Object>> getExistStatus(String openId) {
        String sql = "select t.open_id from t_wx_user t where t.open_id = '" + openId + "'";
        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql);
        return list;
    }

    @Override
    public String initOrderNo(String type,String tab){
        String sql = "select ifnull(max(t.id +1),10001) id from "+tab+" t";
        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql);
        String orderId = list.get(0).get("id").toString();
        return StringUtils.createOrderNo(type,orderId);
    }

    @Override
    public String getTicket(String appId, String appSecret){
        SysConfig sysConfig = configService.getSysConfigByKey("wx.ticket");
        String ticket = sysConfig.getConfigValue();
        Date updateTime = sysConfig.getUpdateTime();
        Date nowTime = new Date();
        long diff = nowTime.getTime() - updateTime.getTime();
        long min = diff/60000;
        //离上次获取时间超过110分钟时重新获取ticket
        if(min > 110){
            try {
                String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket";
                String param = "access_token=" + getAccessToken(appId,appSecret) +"&type=jsapi";
                String resultString = HttpUtils.sendGet(url, param);
                if (null != resultString && !"".equals(resultString)) {
                    JSONObject json = JSONObject.parseObject(resultString);// 转成Json格式
                    ticket = json.getString("ticket");
                }else{
                    System.out.println("返回值为空，请检查请求报文或者请求地址是否正确");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            SysConfig config = new SysConfig();
            config.setConfigId(sysConfig.getConfigId());
            config.setConfigValue(ticket);
            config.setUpdateTime(DateUtils.getNowDate());
            configService.updateConfig(config);
        }
        return ticket;
    }

    //获取公众号用户信息
    @Override
    public JSONObject getWxUserInfo(String appId,String appSecret,String code){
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
     * 获取access_token
     * @param appId
     * @param appSecret
     * @return
     */
    public String getAccessToken(String appId, String appSecret){
        SysConfig sysConfig = configService.getSysConfigByKey("wx.accessToken");
        String accessToken = sysConfig.getConfigValue();
        Date updateTime = sysConfig.getUpdateTime();
        Date nowTime = new Date();
        long diff = nowTime.getTime() - updateTime.getTime();
        long min = diff/60000;
        //离上次获取时间超过110分钟时重新获取accessToken
        if(min > 110){
            String url = "https://api.weixin.qq.com/cgi-bin/token";
            String param = "appid=" + appId + "&secret=" + appSecret+"&grant_type=client_credential" ;
            // 向微信服务器发送get请求获取accessToken
            String accessTokenStr = HttpUtils.sendGet(url, param);
            JSONObject json = JSONObject.parseObject(accessTokenStr);// 转成Json格式
            accessToken = json.getString("access_token");// 获取accessToken
            SysConfig config = new SysConfig();
            config.setConfigId(sysConfig.getConfigId());
            config.setConfigValue(accessToken);
            config.setUpdateTime(DateUtils.getNowDate());
            configService.updateConfig(config);
        }
        return accessToken;
    }
}
