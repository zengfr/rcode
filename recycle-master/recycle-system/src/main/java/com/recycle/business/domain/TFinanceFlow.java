package com.recycle.business.domain;

import com.recycle.common.annotation.Excel;
import com.recycle.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 财务流水对象 t_finance_flow
 * 
 * @author recycle
 * @date 2026-01-03
 */
public class TFinanceFlow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 流水ID */
    private Long id;

    /** 订单ID */
    @Excel(name = "订单ID")
    private Long orderId;

    /** 流水类型：1支出（打款） 2收入（报名费） 3佣金支出 */
    @Excel(name = "流水类型：1支出", readConverterExp = "打=款")
    private Long flowType;

    /** 金额 */
    @Excel(name = "金额")
    private BigDecimal amount;

    /** 对象类型：1用户 2商家 3回收员 */
    @Excel(name = "对象类型：1用户 2商家 3回收员")
    private Long targetType;

    /** 对象ID */
    @Excel(name = "对象ID")
    private Long targetId;

    /** 凭证 */
    @Excel(name = "凭证")
    private String voucher;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }

    public void setFlowType(Long flowType) 
    {
        this.flowType = flowType;
    }

    public Long getFlowType() 
    {
        return flowType;
    }

    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    public void setTargetType(Long targetType) 
    {
        this.targetType = targetType;
    }

    public Long getTargetType() 
    {
        return targetType;
    }

    public void setTargetId(Long targetId) 
    {
        this.targetId = targetId;
    }

    public Long getTargetId() 
    {
        return targetId;
    }

    public void setVoucher(String voucher) 
    {
        this.voucher = voucher;
    }

    public String getVoucher() 
    {
        return voucher;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("flowType", getFlowType())
            .append("amount", getAmount())
            .append("targetType", getTargetType())
            .append("targetId", getTargetId())
            .append("voucher", getVoucher())
            .append("remark", getRemark())
            .append("createTime", getCreateTime())
            .toString();
    }
}
