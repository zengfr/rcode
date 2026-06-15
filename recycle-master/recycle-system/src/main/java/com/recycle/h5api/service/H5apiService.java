package com.recycle.h5api.service;

import com.alibaba.fastjson.JSONObject;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface H5apiService {

    /**
     * 生成二维码
     * @param orderNo
     * @param type
     * @return
     * @throws IOException
     */
    public String createQrCode(String orderNo,String type)throws IOException;

    /**
     * 根据openId查询
     * @param openId
     * @return
     */
    public List<Map<String, Object>> getExistStatus(String openId);

    public String initOrderNo(String type,String tab);

    public String getTicket(String appId, String appSecret);

    public JSONObject getWxUserInfo(String appId,String appSecret,String code);
}
