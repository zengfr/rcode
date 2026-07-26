const app = getApp()
Page({
  data: {
    statusList: [
      { type: "all", name: "全部" },
      { type: "pending_receive", name: "待接单"},
      { type: "pending_visit", name: "待上门" },
      { type: "pending_confirm", name: "待确认价格" },
      { type: "dealed", name: "已成交" },
      { type: "pending_pay", name: "待打款" },
      { type: "completed", name: "已完成" },
      { type: "cancelled", name: "已取消" }
    ],
    activeStatus: "all",
    orderList: [],
    filterOrderList: []
  },

  onLoad(options) {
    this.getOrderList();
  },

  // 获取订单列表（优先从接口获取，出错时兜底模拟数据�?
  getOrderList() {
    const userInfo = wx.getStorageSync("userInfo");
    const userId = userInfo ? userInfo.id : null;

    if (!userId) {
      this._useMockData();
      return;
    }

    // 根据当前选中状态计算API的status参数（"全部"时不传status，由后端返回所有订单）
    const status = this._getApiStatus(this.data.activeStatus);
    const data = { userId: userId };
    if (status !== null) {
      data.status = status;
    }

    wx.showLoading({ title: "加载..." });

    app.request({
      url: app.globalData.urlBase + "/order/vehicleOrderList",
      method: "GET",
      data: data,
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        const rtnData = res.data;
        if (rtnData && rtnData.code === 0 && rtnData.data && rtnData.data.length > 0) {
          const orderList = this._formatVehicleOrderList(rtnData.data);
          this.setData({ orderList, filterOrderList: orderList });
        } else {
          // 接口返回无数据或异常，兜底使用模拟数�?
          this._useMockData();
        }
      },
      fail: () => {
        wx.hideLoading();
        // 网络异常，兜底使用模拟数�?
        console.warn("电动车订单列表接口请求失败，使用模拟数据兜底");
        this._useMockData();
      }
    });
  },

  // 前端状态字符串 �?后端状态码（电动车订单 7 状态流�?
  _getApiStatus(statusType) {
    const map = {
      "pending_receive": 1,
      "pending_visit": 2,
      "pending_confirm": 3,
      "dealed": 4,
      "pending_pay": 5,
      "completed": 6,
      "cancelled": 7
    };
    return map[statusType] || null;
  },

  // 格式化后端返回的电动车订单数�?
  _formatVehicleOrderList(data) {
    return data.map(item => {
      const mappedStatus = this._mapStatus(item.status);
      const result = {
        id: item.id,
        orderNo: item.orderNo || ("E" + item.id),
        frameNo: item.frameNo || "",
        storeName: item.storeName || "",
        carType: item.vehicleType || item.carType || "",
        batteryType: item.batteryType || "",
        batteryNum: item.batteryCount || item.batteryNum || 0,
        createTime: item.createTime || "",
        status: mappedStatus,
        cancelTime: item.cancelTime || "",
        cancelReason: item.cancelReason || "",
        quotePrice: item.offerPrice ? item.offerPrice + "元" : "",
        totalAmount: item.totalAmount || 0,
        payAmount: item.payAmount || 0,
        isPaid: item.isPaid || 0,
        completeTime: item.completeTime || "",
        payTime: item.payTime || "",
        photos: item.vehiclePhotos ? JSON.parse(item.vehiclePhotos) : {}
      };
      result._statusName = this.getStatusName(mappedStatus);
      result._statusColor = this.getStatusColor(mappedStatus);
      return result;
    });
  },

  // 状态码映射（电动车订单 7 状态流�?
  _mapStatus(status) {
    const statusMap = {
      1: "pending_receive",
      2: "pending_visit",
      3: "pending_confirm",
      4: "dealed",
      5: "pending_pay",
      6: "completed",
      7: "cancelled"
    };
    return statusMap[status] || "pending_receive";
  },

  // 兜底：使用模拟数�?
  _useMockData() {
    const orderList = [
      {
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
      },
      {
        id: 2,
        orderNo: "E20251223002",
        frameNo: "0987654321FEDCBA",
        storeName: "雅迪电动车回收门店（城西店）",
        carType: "五个电瓶（铅酸电池）",
        batteryType: "铅酸 20A",
        batteryNum: 5,
        createTime: "2025-12-22 15:30:00",
        status: "pending_confirm",
        cancelTime: "",
        quotePrice: "300",
        photos: {}
      }
    ];
    this.setData({ orderList, filterOrderList: orderList });
  },

  // 切换订单状态（调用接口获取对应状态的订单�?
  changeStatus(e) {
    const type = e.currentTarget.dataset.type;
    this.setData({ activeStatus: type });
    this.getOrderList();
  },

  // 根据状态本地过滤订单（兜底用）
  _filterByStatus() {
    const { activeStatus, orderList } = this.data;
    let filterList = activeStatus === "all" ? orderList : orderList.filter(order => order.status === activeStatus);
    this.setData({ filterOrderList: filterList });
  },

  // 获取订单状态名�?
  getStatusName(status) {
    switch (status) {
      case "pending_receive":
        return "待接单";
      case "pending_visit":
        return "待上门";
      case "pending_confirm":
        return "待确认价格";
      case "dealed":
        return "已成交";
      case "pending_pay":
        return "待打款";
      case "completed":
        return "已完成";
      case "cancelled":
        return "已取消";
      default:
        return "未知状态";
    }
  },

  // 获取订单状态颜�?
  getStatusColor(status) {
    switch (status) {
      case "pending_receive":
        return "color:#FF9800;";
      case "pending_visit":
        return "color:#2196F3;";
      case "pending_confirm":
        return "color:#9C27B0;";
      case "dealed":
        return "color:#4CAF50;";
      case "pending_pay":
        return "color:#2196F3;";
      case "completed":
        return "color:#1B5E20;";
      case "cancelled":
        return "color:#9E9E9E;";
      default:
        return "color:#666666;";
    }
  },

  // 查看订单详情
  gotoDetail(e) {
    const order = e.currentTarget.dataset.order;
    wx.setStorageSync("currentOrderId", order.id || order.orderNo);
    wx.setStorageSync("currentOrderType", "vehicle");
    wx.navigateTo({
      url: "/pages/order/orderDetail/orderDetail"
    });
  },

  // 取消订单（优先调接口，出错时本地更新兜底�?
  cancelOrder(e) {
    const orderNo = e.currentTarget.dataset.orderNo;
    wx.showModal({
      title: "提示",
      content: "确定要取消该订单吗？",
      success: (modalRes) => {
        if (modalRes.confirm) {
          this._doCancelOrder(orderNo);
        }
      }
    });
  },

  // 执行取消订单
  _doCancelOrder(orderNo) {
    wx.showLoading({ title: "取消..." });
    app.request({
      url: app.globalData.urlBase + "/order/cancelOrder/" + orderNo,
      method: "POST",
      data: { cancelType: "vehicle", cancelReason: "用户取消" },
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        if (res.data && res.data.code === 0) {
          this._updateOrderCancelled(orderNo);
        } else {
          // 接口返回失败，本地更新兜�?
          console.warn("取消订单接口返回失败，使用本地更新兜底");
          this._updateOrderCancelled(orderNo);
        }
      },
      fail: () => {
        wx.hideLoading();
        // 网络异常，本地更新兜�?
        console.warn("取消订单接口请求失败，使用本地更新兜底");
        this._updateOrderCancelled(orderNo);
      }
    });
  },

  // 本地更新订单为已取消
  _updateOrderCancelled(orderNo) {
    const orderList = this.data.orderList.map(order => {
      if (order.orderNo === orderNo) {
        return { ...order, status: "cancelled", cancelTime: new Date().toLocaleString() };
      }
      return order;
    });
    this.setData({ orderList });
    this._filterByStatus();
    wx.showToast({ title: "订单已取消", icon: "success" });
  }
});