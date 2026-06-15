package com.recycle.common.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wechat.pay.contrib.apache.httpclient.auth.PrivateKeySigner;
import com.wechat.pay.contrib.apache.httpclient.auth.Verifier;
import com.wechat.pay.contrib.apache.httpclient.auth.WechatPay2Credentials;
import com.wechat.pay.contrib.apache.httpclient.cert.CertificatesManager;
import com.wechat.pay.contrib.apache.httpclient.exception.HttpCodeException;
import com.wechat.pay.contrib.apache.httpclient.exception.NotFoundException;
import com.wechat.pay.contrib.apache.httpclient.util.AesUtil;
import com.wechat.pay.contrib.apache.httpclient.util.PemUtil;
import com.recycle.common.utils.http.HttpUtils;
import okhttp3.HttpUrl;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 微信支付工具类
 */
@Component
public class WxPayUtils {

    //小程序ID
    private static String appId;
    //商户id
    private static String mchId;
    //APIv3密钥
    private static String mchV3Key;
    //支付成功回调地址
    private static String notifyUrl;
    //商户证书序列号
    private static String mchSerialNo;
    //证书私钥
    private static String privateKey;


    /**
     * 获取微信预支付订单号
     * @return
     */
    public static Map<String, String> initWechatPay(JSONObject jsonParams) {
        Map<String, String> param = new HashMap<>();
        appId = jsonParams.getString("appid");
        mchId = jsonParams.getString("mchId");
        mchV3Key = jsonParams.getString("mchV3Key");
        notifyUrl = jsonParams.getString("notifyUrl");
        mchSerialNo = jsonParams.getString("mchSerialNo");
        privateKey = jsonParams.getString("privateKey");
        //金额，单位分
        BigDecimal rechargeAmount = jsonParams.getBigDecimal("rechargeAmount") ;
        rechargeAmount = rechargeAmount.multiply(new BigDecimal(100));
        int total = rechargeAmount.intValue();
        try {
            String body = "{"
                    + "\"amount\": {"
                    + "\"total\": "+total+","
                    + "\"currency\": \"CNY\""
                    + "},"
                    + "\"mchid\": \""+ mchId+"\","
                    + "\"description\": \""+jsonParams.getString("description")+"\","
                    + "\"notify_url\": \""+notifyUrl+"\","
                    + "\"payer\": {"
                    + "\"openid\": \""+jsonParams.getString("openId")+"\"" + "},"
                    + "\"out_trade_no\": \""+jsonParams.getString("orderNo")+"\","
                    + "\"goods_tag\": \"WXG\","
                    + "\"appid\": \""+appId+"\"" + "}";
            System.out.println(body);
            //微信支付规定访问接口需要设置请求头 Authorization
            String authorization ="WECHATPAY2-SHA256-RSA2048 "+ signStr(body);
            String result = HttpUtils.doPostJson("https://api.mch.weixin.qq.com/v3/pay/transactions/jsapi",
                    body,authorization);
            JSONObject jsonObject1 = JSON.parseObject(result);
            String prepay_id = jsonObject1 == null ? "":(String) jsonObject1.get("prepay_id");
            if (!prepay_id.equals("")){
                //返回结果格式参照https://uniapp.dcloud.io/api/plugins/payment?id=requestpayment
                //随机字符串
                //时间戳，但是单位为s，不是毫秒
                String timeStamp=String.valueOf(System.currentTimeMillis() / 1000);
                String nonceStr= StringUtils.getRandomString(32);
                param.put("appId", appId);
                param.put("timeStamp", timeStamp);
                param.put("nonceStr", nonceStr);
                param.put("package", "prepay_id=" + prepay_id);
                //param.put("signType", "RSA");
                //给前端拼接paySign
                String message = appId + "\n"
                        + timeStamp + "\n"
                        + nonceStr + "\n"
                        + "prepay_id=" + prepay_id + "\n";
                String signature = sign(message.getBytes("utf-8"));
                param.put("paySign", signature);
                System.out.println(param);
                return param;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return param;
    }

    /**
     * 申请退款
     * @return
     */
    public static Map<String, Object> refundOrder(JSONObject jsonParams,Map<String,Object> data) {
        Map<String, Object> rtnMap = new HashMap<>();
        appId = jsonParams.getString("appid");
        mchId = jsonParams.getString("mchId");
        mchV3Key = jsonParams.getString("mchV3Key");
        mchSerialNo = jsonParams.getString("mchSerialNo");
        privateKey = jsonParams.getString("privateKey");

        try {
            HttpUrl httpurl = HttpUrl.parse("https://api.mch.weixin.qq.com/v3/refund/domestic/refunds");
            // 设置请求链接
            HttpPost httpPost = new HttpPost("https://api.mch.weixin.qq.com/v3/refund/domestic/refunds");
            //设置请求头信息(需要生成token进行退款身份的验证)
            httpPost.setHeader("Authorization", getAuthorization( httpurl, JSONObject.toJSONString(data)));
            httpPost.setHeader("Accept", "application/json");
            httpPost.setHeader("Content-Type", "application/json");

            //设置请求参数
            httpPost.setEntity(new StringEntity(JSONObject.toJSONString(data)));

            CloseableHttpClient httpClient = HttpClientBuilder.create().build();
            CloseableHttpResponse response = httpClient.execute(httpPost);

            // 获取响应状态码
            int statusCode = response.getStatusLine().getStatusCode();
            // 获取响应内容
            String responseBody = EntityUtils.toString(response.getEntity());
            // 关闭响应对象
            response.close();

            rtnMap = JSONObject.parseObject(responseBody, Map.class);
            rtnMap.put("code", statusCode);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rtnMap;
    }

    //生成强求头需要的token
    public static String getAuthorization(HttpUrl url, String body) throws UnsupportedEncodingException, SignatureException, NoSuchAlgorithmException, InvalidKeyException {
        String nonceStr = StringUtils.getRandomString(32);
        long timestamp = System.currentTimeMillis() / 1000; //生成时间戳
        //需要加密的参数
        String canonicalUrl = url.encodedPath();
        if (url.encodedQuery() != null) {
            canonicalUrl += "?" + url.encodedQuery();
        }
        String parameter = "POST\n"
                + canonicalUrl + "\n"
                + timestamp + "\n"
                + nonceStr + "\n"
                + body + "\n";
        //对参数进行加密
        String signature = sign(parameter.getBytes("utf-8"));
        //获取token
        String token = "mchid=\"" + mchId + "\","      //商户号
                + "nonce_str=\"" + nonceStr + "\","
                + "timestamp=\"" + timestamp + "\","
                + "serial_no=\"" + mchSerialNo + "\"," //merchantSerialNumber是微信支付中申请的证书序列号
                + "signature=\"" + signature + "\"";

        String schema = "WECHATPAY2-SHA256-RSA2048 "; //注意有一个空格
        return schema + token;
    }

    public static String signStr(String body){
        String nonceStr = UUID.randomUUID().toString();
        long timestamp = System.currentTimeMillis() / 1000;
        String message = "POST\n"
                + "/v3/pay/transactions/jsapi\n"
                + timestamp + "\n"
                + nonceStr + "\n"
                + body + "\n";
        System.out.println("message:[" + message + "]");
        String signature = null;
        try {

            signature = sign(message.getBytes("utf-8"));

        } catch (SignatureException e) {
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        System.out.println("signature=[" + signature + "]");
        return  "mchid=\"" + mchId + "\","
                + "nonce_str=\"" + nonceStr + "\","
                + "timestamp=\"" + timestamp + "\","
                + "serial_no=\"" + mchSerialNo + "\","
                + "signature=\"" + signature + "\"";
    }

    public static String sign(byte[] message) throws SignatureException {
        Signature sign = null;
        try {
            sign = Signature.getInstance("SHA256withRSA");
            //证书方式获取
            PrivateKey privateKey = getPrivateKey();
            sign.initSign(privateKey);
            sign.update(message);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (SignatureException e) {
            e.printStackTrace();
        } catch (InvalidKeyException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Base64.getEncoder().encodeToString(sign.sign());
    }

    /**
     * 获取私钥。
     * @return 私钥对象
     * <p>
     * 完全不需要修改，注意此方法也是去掉了头部和尾部，注意文件路径名
     */
    public static PrivateKey getPrivateKey() throws IOException {
        try {
            KeyFactory kf = KeyFactory.getInstance("RSA");
            return kf.generatePrivate(
                    new PKCS8EncodedKeySpec(Base64.getMimeDecoder().decode(privateKey)));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("当前Java环境不支持RSA", e);
        } catch (InvalidKeySpecException e) {
            throw new RuntimeException("无效的密钥格式");
        }
    }

    /*支付通知和退款通知给服务器的回调 请求头验签*/
    public static boolean signVerify(String serialNumber, String message, String signature) {
        try {
            PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(privateKey);
            // 获取证书管理器实例
            CertificatesManager certificatesManager = CertificatesManager.getInstance();
            // 向证书管理器增加需要自动更新平台证书的商户信息
            certificatesManager.putMerchant(mchId,
                    new WechatPay2Credentials(mchId,
                            new PrivateKeySigner(mchSerialNo, merchantPrivateKey)),
                    mchV3Key.getBytes(StandardCharsets.UTF_8));
            // 从证书管理器中获取verifier
            Verifier verifier = certificatesManager.getVerifier(mchId);
            return verifier.verify(serialNumber, message.getBytes(StandardCharsets.UTF_8), signature);
        } catch (HttpCodeException | NotFoundException | IOException | GeneralSecurityException e) {
            e.printStackTrace();
        }
        return false;
    }

    /*支付通知和退款通知给服务器的回调 解密报文*/
    public static String decryptOrder(String body) {
        try {
            AesUtil util = new AesUtil(mchV3Key.getBytes(StandardCharsets.UTF_8));
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode node = objectMapper.readTree(body);
            JsonNode resource = node.get("resource");
            String ciphertext = resource.get("ciphertext").textValue();
            String associatedData = resource.get("associated_data").textValue();
            String nonce = resource.get("nonce").textValue();
            return util.decryptToString(associatedData.getBytes("utf-8"), nonce.getBytes("utf-8"), ciphertext);
        } catch (JsonProcessingException | UnsupportedEncodingException | GeneralSecurityException e) {
            e.printStackTrace();
        }
        return null;
    }

    //退款回调  解密数据
    public static String decryptToString(byte[] associatedData, byte[] nonce, String ciphertext,String mchV3Key) throws GeneralSecurityException, IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKeySpec key = new SecretKeySpec(mchV3Key.getBytes(), "AES");//todo 这里的apiV3key是你的商户APIV3密钥
            GCMParameterSpec spec = new GCMParameterSpec(128, nonce);//规定为128
            cipher.init(Cipher.DECRYPT_MODE, key, spec);
            cipher.updateAAD(associatedData);

            return new String(cipher.doFinal(Base64.getDecoder().decode(ciphertext)), "utf-8");
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new IllegalStateException(e);
        } catch (InvalidKeyException | InvalidAlgorithmParameterException e) {
            throw new IllegalArgumentException(e);
        }
    }
}