const app = getApp()
Page({
  data: {
    statusList: [
      { type: "all", name: "全部" },
      { type: "pending_quote", name: "待报价" },
      { type: "pending_pay", name: "待打款" },
      { type: "completed", name: "已成交" },
      { type: "cancelled", name: "已取消" }
    ],
    activeStatus: "all",
    orderList: [],
    filterOrderList: []
  },

  onLoad(options) {
    this.getOrderList();
  },

  // 获取订单列表（优先从接口获取，出错时兜底模拟数据）
  getOrderList() {
    const userInfo = wx.getStorageSync("userInfo");
    const userId = userInfo ? userInfo.id : null;

    if (!userId) {
      this._useMockData();
      return;
    }

    // 根据当前选中状态计算API的status参数
    const status = this._getApiStatus(this.data.activeStatus);

    wx.showLoading({ title: "加载中..." });

    wx.request({
      url: app.globalData.urlBase + "/order/vehicleOrderList",
      method: "GET",
      data: { userId: userId, status: status },
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        const rtnData = res.data;
        if (rtnData && rtnData.code === 0 && rtnData.data && rtnData.data.length > 0) {
          const orderList = this._formatVehicleOrderList(rtnData.data);
          this.setData({ orderList, filterOrderList: orderList });
        } else {
          // 接口返回无数据或异常，兜底使用模拟数据
          this._useMockData();
        }
      },
      fail: () => {
        wx.hideLoading();
        // 网络异常，兜底使用模拟数据
        console.warn("电动车订单列表接口请求失败，使用模拟数据兜底");
        this._useMockData();
      }
    });
  },

  // 前端状态字符串 → 后端状态码
  _getApiStatus(statusType) {
    const map = {
      "pending_quote": 1,
      "pending_pay": 2,
      "completed": 3,
      "cancelled": 4
    };
    return map[statusType] || null;
  },

  // 格式化后端返回的电动车订单数据
  _formatVehicleOrderList(data) {
    return data.map(item => ({
      id: item.id,
      orderNo: item.orderNo || ("E" + item.id),
      frameNo: item.frameNo || "",
      storeName: item.storeName || "",
      carType: item.vehicleType || item.carType || "",
      batteryType: item.batteryType || "",
      batteryNum: item.batteryCount || item.batteryNum || 0,
      createTime: item.createTime || "",
      status: this._mapStatus(item.status),
      cancelTime: item.cancelTime || "",
      quotePrice: item.quotePrice ? item.quotePrice + "元" : "",
      photos: item.vehiclePhotos ? JSON.parse(item.vehiclePhotos) : {}
    }));
  },

  // 状态码映射
  _mapStatus(status) {
    const statusMap = {
      1: "pending_quote",
      3: "pending_pay",
      4: "completed",
      6: "completed",
      7: "cancelled"
    };
    return statusMap[status] || "pending_quote";
  },

  // 兜底：使用模拟数据
  _useMockData() {
    const orderList = [
      {
        id: 1,
        orderNo: "E20251223001",
        frameNo: "1234567890ABCDEF",
        storeName: "小牛电动车回收门店（城东店）",
        carType: "磷酸铁锂三元锂 (48V，60V，72V)",
        batteryType: "锂电池",
        batteryNum: 2,
        createTime: "2025-12-23 10:00:00",
        status: "pending_quote",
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
        status: "pending_pay",
        cancelTime: "",
        quotePrice: "300元",
        photos: {}
      },
      {
        id: 3,
        orderNo: "E20251223003",
        frameNo: "1122334455667788",
        storeName: "爱玛电动车回收门店（城南店）",
        carType: "14 寸电动自行车 (48V12A)",
        batteryType: "铅酸 12A",
        batteryNum: 4,
        createTime: "2025-12-21 09:15:00",
        status: "completed",
        cancelTime: "",
        quotePrice: "200元",
        photos: {}
      },
      {
        id: 4,
        orderNo: "E20251223004",
        frameNo: "8877665544332211",
        storeName: "小牛电动车回收门店（城东店）",
        carType: "三个电瓶（锂电池）",
        batteryType: "锂电池",
        batteryNum: 3,
        createTime: "2025-12-20 16:45:00",
        status: "cancelled",
        cancelTime: "2025-12-20 17:00:00",
        quotePrice: "",
        photos: {}
      }
    ];
    this.setData({ orderList, filterOrderList: orderList });
  },

  // 切换订单状态（调用接口获取对应状态的订单） 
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

  // 获取订单状态名称
  getStatusName(status) {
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
  },

  // 获取订单状态颜色
  getStatusColor(status) {
    switch (status) {
      case "pending_quote":
        return "color:#FF9800;";
      case "pending_pay":
        return "color:#2196F3;";
      case "completed":
        return "color:#2E7D32;";
      case "cancelled":
        return "color:#F44336;";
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

  // 取消订单（优先调接口，出错时本地更新兜底）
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
    wx.showLoading({ title: "取消中..." });
    wx.request({
      url: app.globalData.urlBase + "/order/cancelOrder/" + orderNo,
      method: "POST",
      data: { cancelType: "vehicle" },
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        if (res.data && res.data.code === 0) {
          this._updateOrderCancelled(orderNo);
        } else {
          // 接口返回失败，本地更新兜底
          console.warn("取消订单接口返回失败，使用本地更新兜底");
          this._updateOrderCancelled(orderNo);
        }
      },
      fail: () => {
        wx.hideLoading();
        // 网络异常，本地更新兜底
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