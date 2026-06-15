Page({
  data: {
    order: {},
    isElectricOrder: false
  },

  onLoad(options) {
    this.getOrderDetail();
  },

  // 获取订单详情
  getOrderDetail() {
    // 判断订单类型（电动车订单/其他订单）
    const electricOrder = wx.getStorageSync("currentOrder");
    const otherOrder = wx.getStorageSync("currentOtherOrder");

    if (electricOrder) {
      this.setData({
        order: electricOrder,
        isElectricOrder: true
      });
      // 清除缓存
      wx.removeStorageSync("currentOrder");
    } else if (otherOrder) {
      this.setData({
        order: otherOrder,
        isElectricOrder: false
      });
      // 清除缓存
      wx.removeStorageSync("currentOtherOrder");
    } else {
      wx.showToast({ title: "暂无订单信息", icon: "none" });
      setTimeout(() => {
        wx.navigateBack();
      }, 1000);
    }
  },

  // 获取订单状态名称
  getStatusName(status) {
    if (this.data.isElectricOrder) {
      switch (status) {
        case "pending_quote":
          return "待报价";
        case "pending_pay":
          return "待打款";
        case "completed":
          return "已成交";
        case "cancelled":
          return "已取消";
        default:
          return "未知状态";
      }
    } else {
      switch (status) {
        case "pending_receive":
          return "待接单";
        case "pending_visit":
          return "待上门";
        case "completed":
          return "已成交";
        case "cancelled":
          return "已取消";
        default:
          return "未知状态";
      }
    }
  },

  // 获取订单状态颜色
  getStatusColor(status) {
    switch (status) {
      case "pending_quote":
      case "pending_receive":
        return "color:#FF9800;";
      case "pending_pay":
      case "pending_visit":
        return "color:#2196F3;";
      case "completed":
        return "color:#2E7D32;";
      case "cancelled":
        return "color:#F44336;";
      default:
        return "color:#666666;";
    }
  },
});