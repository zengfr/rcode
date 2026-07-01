package com.recycle.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 微信用户对象 t_wx_user
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TWxUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    @Excel(name = "小程序openid")
    private String openid;

    /** 应用类型：user-用户端 store-门店端 */
    private String apptype;

    @Excel(name = "公众号openid")
    private String gzhOpenId;

    @Excel(name = "昵称")
    private String nickname;

    @Excel(name = "头像")
    private String avatar;

    @Excel(name = "手机号")
    private String phone;

    @Excel(name = "真实姓名")
    private String realName;

    @Excel(name = "身份证号")
    private String idCard;

    @Excel(name = "是否实名认证")
    private String isRealAuth;
    //身份证反面
    private String idCardImgF;
    //身份证正面
    private String idCardImgZ;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "认证时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date authTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "注册时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date registerTime;

    @Excel(name = "银行名称")
    private String bankName;

    @Excel(name = "银行账号")
    private String bankAccount;

    @Excel(name = "用户状态：0正常 1禁用")
    private Long status;

    @Excel(name = "下单数量")
    private Long orderCount;

    @Excel(name = "成交数量")
    private Long dealCount;

    @Excel(name = "累计成交金额")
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
}
