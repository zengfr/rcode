package com.recycle.web.core.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.business.domain.TWxUser;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.util.Date;


@Schema(description = " 微信用户信息")
public class TWxUserParam
{
    @Schema(title = " 微信用户id")
    private Long id;

    @Schema(title = "小程序openid")
    private String openid;

    @Schema(title = "应用类型：user-用户端 store-门店端")
    private String apptype;

    @Schema(title = "公众号openid")
    private String gzhOpenId;

    @Schema(title = "昵称")
    private String nickname;

    @Schema(title = "头像")
    private String avatar;

    @Schema(title = "手机号")
    private String phone;

    @Schema(title = "真实姓名")
    private String realName;

    @Schema(title = "身份证号")
    private String idCard;

    @Schema(title = "是否实名认证")
    private String isRealAuth;

    @Schema(title = "身份证反面")
    private String idCardImgF;

    @Schema(title = "身份证正面")
    private String idCardImgZ;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "认证时间")
    private Date authTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Schema(title = "注册时间")
    private Date registerTime;

    @Schema(title = "银行名称")
    private String bankName;

    @Schema(title = "银行账号")
    private String bankAccount;

    @Schema(title = "用户状态：0正常 1禁用")
    private Long status;

    @Schema(title = "下单数量")
    private Long orderCount;

    @Schema(title = "成交数量")
    private Long dealCount;

    @Schema(title = "累计成交金额")
    private BigDecimal dealAmount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setOpenid(String openid) 
    {
        this.openid = openid;
    }

    public String getOpenid() 
    {
        return openid;
    }

    public void setApptype(String apptype)
    {
        this.apptype = apptype;
    }

    public String getApptype()
    {
        return apptype;
    }

    public String getGzhOpenId() {
        return gzhOpenId;
    }

    public void setGzhOpenId(String gzhOpenId) {
        this.gzhOpenId = gzhOpenId;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getNickname() 
    {
        return nickname;
    }

    public void setAvatar(String avatar) 
    {
        this.avatar = avatar;
    }

    public String getAvatar() 
    {
        return avatar;
    }

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setRealName(String realName) 
    {
        this.realName = realName;
    }

    public String getRealName() 
    {
        return realName;
    }

    public void setIdCard(String idCard) 
    {
        this.idCard = idCard;
    }

    public String getIdCard() 
    {
        return idCard;
    }

    public void setIsRealAuth(String isRealAuth)
    {
        this.isRealAuth = isRealAuth;
    }

    public String getIsRealAuth()
    {
        return isRealAuth;
    }

    public void setAuthTime(Date authTime) 
    {
        this.authTime = authTime;
    }

    public Date getAuthTime() 
    {
        return authTime;
    }

    public void setRegisterTime(Date registerTime) 
    {
        this.registerTime = registerTime;
    }

    public Date getRegisterTime() 
    {
        return registerTime;
    }

    public void setBankName(String bankName) 
    {
        this.bankName = bankName;
    }

    public String getBankName() 
    {
        return bankName;
    }

    public void setBankAccount(String bankAccount) 
    {
        this.bankAccount = bankAccount;
    }

    public String getBankAccount() 
    {
        return bankAccount;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setOrderCount(Long orderCount) 
    {
        this.orderCount = orderCount;
    }

    public Long getOrderCount() 
    {
        return orderCount;
    }

    public void setDealCount(Long dealCount) 
    {
        this.dealCount = dealCount;
    }

    public Long getDealCount() 
    {
        return dealCount;
    }

    public void setDealAmount(BigDecimal dealAmount) 
    {
        this.dealAmount = dealAmount;
    }

    public BigDecimal getDealAmount() 
    {
        return dealAmount;
    }

    public String getIdCardImgF() {
        return idCardImgF;
    }

    public void setIdCardImgF(String idCardImgF) {
        this.idCardImgF = idCardImgF;
    }

    public String getIdCardImgZ() {
        return idCardImgZ;
    }

    public void setIdCardImgZ(String idCardImgZ) {
        this.idCardImgZ = idCardImgZ;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("openid", getOpenid())
            .append("gzhOpenId", getGzhOpenId())
            .append("nickname", getNickname())
            .append("avatar", getAvatar())
            .append("phone", getPhone())
            .append("realName", getRealName())
            .append("idCard", getIdCard())
            .append("idCardImgF", getIdCardImgF())
            .append("idCardImgZ", getIdCardImgZ())
            .append("isRealAuth", getIsRealAuth())
            .append("authTime", getAuthTime())
            .append("registerTime", getRegisterTime())
            .append("bankName", getBankName())
            .append("bankAccount", getBankAccount())
            .append("status", getStatus())
            .append("orderCount", getOrderCount())
            .append("dealCount", getDealCount())
            .append("dealAmount", getDealAmount())
            .toString();
    }

    public TWxUser toWxUser(TWxUserParam wxUserParam){
        TWxUser wxUser = new TWxUser();
        BeanUtils.copyProperties(wxUserParam,wxUser);
        return wxUser;
    }
    public TWxUserParam toWxUserParam(TWxUser wxUser){
        TWxUserParam wxUserParam = new TWxUserParam();
        BeanUtils.copyProperties(wxUser, wxUserParam);
        return wxUserParam;
    }
}
