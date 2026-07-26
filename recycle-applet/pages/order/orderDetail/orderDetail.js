const app = getApp()
Page({
  data: {
    order: {},
    isElectricOrder: false
  },

  onLoad(options) {
    this.getOrderDetail();
  },

  // 获取订单详情（优先从接口获取，出错时兜底模拟数据）
  getOrderDetail() {
    const orderId = wx.getStorageSync("currentOrderId");
    const orderType = wx.getStorageSync("currentOrderType");

    // 清除缓存
    wx.removeStorageSync("currentOrderId");
    wx.removeStorageSync("currentOrderType");

    // 兼容旧版：从缓存读取完整订单对象
    const cachedElectricOrder = wx.getStorageSync("currentOrder");
    const cachedOtherOrder = wx.getStorageSync("currentOtherOrder");
    wx.removeStorageSync("currentOrder");
    wx.removeStorageSync("currentOtherOrder");

    // 确定订单ID和类型
    let targetId = orderId;
    let targetType = orderType;

    if (!targetId) {
      // 兼容旧版缓存方式
      if (cachedElectricOrder) {
        targetId = cachedElectricOrder.id || cachedElectricOrder.orderNo;
        targetType = "vehicle";
      } else if (cachedOtherOrder) {
        targetId = cachedOtherOrder.id || cachedOtherOrder.orderNo;
        targetType = "recycle";
      } else {
        wx.showToast({ title: "暂无订单信息", icon: "none" });
        setTimeout(() => { wx.navigateBack(); }, 1000);
        return;
      }
    }

    // 根据订单类型选择接口
    const apiPath = targetType === "vehicle"
      ? "/order/getVehicleOrderById/" + targetId
      : "/order/getRecycleOrderById/" + targetId;

    wx.showLoading({ title: "加载..." });

    app.request({
      url: app.globalData.urlBase + apiPath,
      method: "GET",
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        const rtnData = res.data;
        if (rtnData && rtnData.code === 0 && rtnData.data) {
          const order = this._formatOrderDetail(rtnData.data, targetType);
          this.setData({
            order: order,
            isElectricOrder: targetType === "vehicle"
          });
        } else {
          this._useMockData(targetType, cachedElectricOrder, cachedOtherOrder);
        }
      },
      fail: () => {
        wx.hideLoading();
        console.warn("订单详情接口请求失败，使用模拟数据兜底");
        this._useMockData(targetType, cachedElectricOrder, cachedOtherOrder);
      }
    });
  },

  // 格式化订单详情
  _formatOrderDetail(data, orderType) {
    if (orderType === "vehicle") {
      const mappedStatus = this._mapVehicleStatus(data.status);
      const order = {
        id: data.id,
        orderNo: data.orderNo || ("E" + data.id),
        frameNo: data.frameNo || "",
        storeName: data.storeName || "",
        carType: data.vehicleType || data.carType || "",
        batteryType: data.batteryType || "",
        batteryNum: data.batteryCount || data.batteryNum || 0,
        createTime: data.createTime || "",
        status: mappedStatus,
        cancelTime: data.cancelTime || "",
        cancelReason: data.cancelReason || "",
        quotePrice: data.offerPrice ? data.offerPrice + "元" : "",
        totalAmount: data.totalAmount || 0,
        payAmount: data.payAmount || 0,
        isPaid: data.isPaid || 0,
        completeTime: data.completeTime || "",
        payTime: data.payTime || "",
        photos: data.vehiclePhotos ? JSON.parse(data.vehiclePhotos) : {},
        userName: data.userName || "",
        userPhone: data.userPhone || ""
      };
      order._statusName = this.getStatusName(mappedStatus);
      order._statusColor = this.getStatusColor(mappedStatus);
      return order;
    } else {
      const mappedStatus = this._mapRecycleStatus(data.status);
      const order = {
        id: data.id,
        orderNo: data.orderNo || ("R" + data.id),
        recycleType: data.recycleType || "",
        recycleCategory: data.recycleCategory || "",
        recyclerName: data.recyclerName || "",
        visitTime: data.visitTime || "",
        createTime: data.createTime || "",
        status: mappedStatus,
        cancelTime: data.cancelTime || "",
        cancelReason: data.cancelReason || "",
        quotePrice: data.offerPrice ? data.offerPrice + "元" : "",
        totalAmount: data.totalAmount || 0,
        payAmount: data.payAmount || 0,
        isPaid: data.isPaid || 0,
        completeTime: data.completeTime || "",
        payTime: data.payTime || "",
        photos: data.photos ? JSON.parse(data.photos) : {},
        userName: data.userName || "",
        userPhone: data.userPhone || "",
        address: data.address || ""
      };
      order._statusName = this.getStatusName(mappedStatus);
      order._statusColor = this.getStatusColor(mappedStatus);
      return order;
    }
  },

  // 车辆状态码映射（电动车订单7状态流程）
  _mapVehicleStatus(status) {
    const map = { 1: "pending_receive", 2: "pending_visit", 3: "pending_confirm", 4: "dealed", 5: "pending_pay", 6: "completed", 7: "cancelled" };
    return map[status] || "pending_receive";
  },

  // 回收订单状态码映射（回收订单4状态流程）
  _mapRecycleStatus(status) {
    const map = { 1: "pending_receive", 2: "pending_visit", 3: "completed", 4: "cancelled" };
    return map[status] || "pending_receive";
  },

  // 兜底：使用模拟数据
  _useMockData(targetType, cachedElectricOrder, cachedOtherOrder) {
    if (targetType === "vehicle") {
      const order = cachedElectricOrder || {
        id: 1,
        orderNo: "E20251223001",
        frameNo: "1234567890ABCDEF",
        storeName: "小牛电动车回收门店（城东店）",
        carType: "磷酸铁锂三元",
        batteryType: "锂电池",
        batteryNum: 2,
        createTime: "2025-12-23 10:00:00",
        status: "pending_receive",
        cancelTime: "",
        quotePrice: "",
        photos: {}
      };
      this.setData({ order: order, isElectricOrder: true });
    } else {
      const order = cachedOtherOrder || {
        id: 1,
        orderNo: "W20251223001",
        recycleType: "废纸+废金",
        visitTime: "2025-12-24 09:00-11:00",
        recyclerName: "李四",
        createTime: "2025-12-23 10:30:00",
        status: "pending_visit",
        cancelTime: "",
        quotePrice: "50",
        photos: {}
      };
      this.setData({ order: order, isElectricOrder: false });
    }
  },

  // 获取订单状态名称
  getStatusName(status) {
    if (this.data.isElectricOrder) {
      switch (status) {
        case "pending_receive":  return "待接单";
        case "pending_visit":    return "待上门";
        case "pending_confirm":  return "待确认价格";
        case "dealed":           return "已成交";
        case "pending_pay":      return "待打款";
        case "completed":        return "已完成";
        case "cancelled":        return "已取消";
        default:                 return "未知状态";
      }
    } else {
      switch (status) {
        case "pending_receive":  return "待接单";
        case "pending_visit":    return "待上门";
        case "completed":        return "已完成";
        case "cancelled":        return "已取消";
        default:                 return "未知状态";
      }
    }
  },

  // 获取订单状态颜色
  getStatusColor(status) {
    if (this.data.isElectricOrder) {
      switch (status) {
        case "pending_receive":  return "color:#FF9800;";
        case "pending_visit":    return "color:#2196F3;";
        case "pending_confirm":  return "color:#9C27B0;";
        case "dealed":           return "color:#4CAF50;";
        case "pending_pay":      return "color:#2196F3;";
        case "completed":        return "color:#1B5E20;";
        case "cancelled":        return "color:#9E9E9E;";
        default:                 return "color:#666666;";
      }
    }
    switch (status) {
      case "pending_receive":  return "color:#FF9800;";
      case "pending_visit":    return "color:#2196F3;";
      case "completed":        return "color:#1B5E20;";
      case "cancelled":        return "color:#9E9E9E;";
      default:                 return "color:#666666;";
    }
  }
});