package com.recycle.common.enums;

/**
 * 订单状态枚举（统一管理所有订单状态定义）
 * 
 * <p>电动车订单(t_order_vehicle)使用完整的7状态流程：</p>
 * <pre>
 * 1待接单 → 2待上门 → 3待确认价格 → 4已成交 → 5待打款 → 6已完成 → 7已取消
 * </pre>
 * 
 * <p>回收订单(t_recycle_order)使用4状态流程：</p>
 * <pre>
 * 1待接单 → 2待上门 → 3已完成 → 4已取消
 * </pre>
 * 
 * @author recycle
 * @date 2026-07-01
 */
public enum OrderStatus {

    /** 待接单（初始状态，下单后等待回收员接单） */
    PENDING_RECEIVE(1L, "待接单", "#FF9800"),

    /** 待上门（回收员已接单，等待上门回收） */
    PENDING_VISIT(2L, "待上门", "#2196F3"),

    /** 待确认价格（回收员上门计价后，等待店主/用户确认价格，仅电动车订单使用） */
    PENDING_CONFIRM(3L, "待确认价格", "#9C27B0"),

    /** 已成交（店主/用户确认价格，仅电动车订单使用；回收订单的status=3直接用COMPLETED） */
    DEALED(4L, "已成交", "#4CAF50"),

    /** 待打款（已成交等待平台打款，仅电动车订单使用） */
    PENDING_PAY(5L, "待打款", "#2196F3"),

    /** 已完成（打款完成，订单终结） */
    COMPLETED(6L, "已完成", "#1B5E20"),

    /** 已取消（订单取消，订单终结） */
    CANCELLED(7L, "已取消", "#9E9E9E");

    private final Long code;
    private final String name;
    private final String color;

    OrderStatus(Long code, String name, String color) {
        this.code = code;
        this.name = name;
        this.color = color;
    }

    public Long getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    /**
     * 根据状态码获取枚举
     */
    public static OrderStatus getByCode(Long code) {
        if (code == null) return null;
        for (OrderStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 根据状态码获取名称（用于前端展示）
     */
    public static String getNameByCode(Long code) {
        OrderStatus status = getByCode(code);
        return status != null ? status.getName() : "未知状态";
    }

    /**
     * 根据状态码获取颜色（用于前端展示）
     */
    public static String getColorByCode(Long code) {
        OrderStatus status = getByCode(code);
        return status != null ? status.getColor() : "#666666";
    }

    /**
     * 电动车订单是否可取消（仅在待接单状态时店主可取消，回收员在任何非终态可取消）
     */
    public static boolean canCancelByStore(Long statusCode) {
        return PENDING_RECEIVE.getCode().equals(statusCode);
    }

    /**
     * 回收员是否可取消电动车订单（非终态）
     */
    public static boolean canCancelByRecycler(Long statusCode) {
        return statusCode != null && statusCode < COMPLETED.getCode();
    }

    /**
     * 是否终态（已完成/已取消，不可再变更）
     */
    public static boolean isFinalStatus(Long statusCode) {
        return COMPLETED.getCode().equals(statusCode) || CANCELLED.getCode().equals(statusCode);
    }

    /**
     * 是否为有效进行中状态（非终态）
     */
    public static boolean isActiveStatus(Long statusCode) {
        return statusCode != null && !isFinalStatus(statusCode);
    }

    /**
     * 获取电动车订单（t_order_vehicle）的完整状态列表
     */
    public static Long[] getVehicleStatusCodes() {
        return new Long[] { 1L, 2L, 3L, 4L, 5L, 6L, 7L };
    }

    /**
     * 获取回收订单（t_recycle_order）的状态列表
     */
    public static Long[] getRecycleOrderStatusCodes() {
        return new Long[] { 1L, 2L, 3L, 4L };
    }

    /**
     * 验证电动车订单状态流转是否合法
     * @param currentStatus 当前状态
     * @param targetStatus 目标状态
     */
    public static boolean isValidVehicleTransition(Long currentStatus, Long targetStatus) {
        if (currentStatus == null || targetStatus == null) return false;
        if (isFinalStatus(currentStatus)) return false;

        // 任何非终态都可以取消
        if (CANCELLED.getCode().equals(targetStatus)) return true;

        // 按顺序流转
        return targetStatus.equals(currentStatus + 1);
    }

    /**
     * 验证回收订单状态流转是否合法
     * @param currentStatus 当前状态
     * @param targetStatus 目标状态
     */
    public static boolean isValidRecycleOrderTransition(Long currentStatus, Long targetStatus) {
        if (currentStatus == null || targetStatus == null) return false;
        if (isFinalStatus(currentStatus)) return false;

        // 可取消（非完成后可取消）
        if (CANCELLED.getCode().equals(targetStatus)) return true;

        // 按顺序流转 1→2→3
        return targetStatus.equals(currentStatus + 1);
    }

    /**
     * 用户端电动车订单状态key映射（用于小程序前端）
     */
    public static String toVehicleAppKey(Long code) {
        OrderStatus status = getByCode(code);
        if (status == null) return "pending_receive";
        switch (status) {
            case PENDING_RECEIVE:  return "pending_receive";
            case PENDING_VISIT:    return "pending_visit";
            case PENDING_CONFIRM:  return "pending_confirm";
            case DEALED:           return "dealed";
            case PENDING_PAY:      return "pending_pay";
            case COMPLETED:        return "completed";
            case CANCELLED:        return "cancelled";
            default:               return "pending_receive";
        }
    }

    /**
     * 用户端回收订单状态key映射（用于小程序前端）
     */
    public static String toRecycleAppKey(Long code) {
        OrderStatus status = getByCode(code);
        if (status == null) return "pending_receive";
        switch (status) {
            case PENDING_RECEIVE:  return "pending_receive";
            case PENDING_VISIT:    return "pending_visit";
            case COMPLETED:        return "completed";
            case CANCELLED:        return "cancelled";
            default:               return "pending_receive";
        }
    }

    /**
     * 门店端状态key映射（用于小程序前端Tab）
     */
    public static String toStoreKey(Long code) {
        OrderStatus status = getByCode(code);
        if (status == null) return "unknown";
        switch (status) {
            case PENDING_RECEIVE:  return "pendingReceive";
            case PENDING_VISIT:    return "pendingVisit";
            case PENDING_CONFIRM:  return "pendingConfirm";
            case DEALED:           return "dealed";
            case PENDING_PAY:      return "pendingPay";
            case COMPLETED:        return "completed";
            case CANCELLED:        return "cancelled";
            default:               return "unknown";
        }
    }

    @Override
    public String toString() {
        return this.code + ":" + this.name;
    }
}
