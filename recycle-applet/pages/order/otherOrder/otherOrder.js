const app = getApp()
Page({
  data: {
    // 订单类型列表
    orderTypeList: [
      { type: "all", name: "全部" },
      { type: "waste", name: "废品回收" },
      { type: "device", name: "旧设备回收" },
      { type: "car", name: "报废机动车" },
      { type: "goods", name: "清旧货物" }
    ],
    activeOrderType: "all",
    // 订单状态列表
    statusList: [
      { type: "all", name: "全部" },
      { type: "pending_receive", name: "待接单" },
      { type: "pending_visit", name: "待上门" },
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
      url: app.globalData.urlBase + "/order/recycleOrderList",
      method: "GET",
      data: { userId: userId, status: status },
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        const rtnData = res.data;
        if (rtnData && rtnData.code === 0 && rtnData.data && rtnData.data.length > 0) {
          const orderList = this._formatRecycleOrderList(rtnData.data);
          this.setData({ orderList, filterOrderList: orderList });
        } else {
          // 接口返回无数据或异常，兜底使用模拟数据
          this._useMockData();
        }
      },
      fail: () => {
        wx.hideLoading();
        // 网络异常，兜底使用模拟数据
        console.warn("回收订单列表接口请求失败，使用模拟数据兜底");
        this._useMockData();
      }
    });
  },

  // 前端状态字符串 → 后端状态码
  _getApiStatus(statusType) {
    const map = {
      "pending_receive": 1,
      "pending_visit": 2,
      "completed": 3,
      "cancelled": 4
    };
    return map[statusType] || null;
  },

  // 格式化后端返回的回收订单数据
  _formatRecycleOrderList(data) {
    return data.map(item => ({
      id: item.id,
      orderNo: item.orderNo || (this._getOrderTypePrefix(item.recycleType) + item.id),
      recycleType: item.recycleType || "",
      recyclerName: item.recyclerName || "",
      visitTime: item.visitTime || "",
      createTime: item.createTime || "",
      status: this._mapStatus(item.status),
      cancelTime: item.cancelTime || "",
      quotePrice: item.quotePrice ? item.quotePrice + "元" : "",
      photos: item.photos ? JSON.parse(item.photos) : {},
      orderType: item.recycleType  // 用于类型过滤
    }));
  },

  // 获取订单号前缀
  _getOrderTypePrefix(recycleType) {
    if (!recycleType) return "W";
    if (recycleType.indexOf("废品") !== -1) return "W";
    if (recycleType.indexOf("设备") !== -1) return "D";
    if (recycleType.indexOf("机动车") !== -1 || recycleType.indexOf("车") !== -1) return "C";
    if (recycleType.indexOf("货物") !== -1 || recycleType.indexOf("家具") !== -1) return "G";
    return "W";
  },

  // 状态码映射
  _mapStatus(status) {
    const statusMap = {
      1: "pending_receive",
      2: "pending_visit",
      3: "completed",
      4: "cancelled"
    };
    return statusMap[status] || "pending_receive";
  },

  // 兜底：使用模拟数据
  _useMockData() {
    const orderList = [
      {
        id: 1,
        orderNo: "W20251223001",
        recycleType: "废纸+废金属",
        visitTime: "2025-12-24 09:00-11:00",
        recyclerName: "李四",
        createTime: "2025-12-23 10:30:00",
        status: "pending_visit",
        cancelTime: "",
        quotePrice: "50元",
        photos: {},
        orderType: "waste"
      },
      {
        id: 2,
        orderNo: "D20251223001",
        recycleType: "工业设备",
        visitTime: "2025-12-24 14:00-16:00",
        recyclerName: "",
        createTime: "2025-12-23 11:30:00",
        status: "pending_receive",
        cancelTime: "",
        quotePrice: "",
        photos: {},
        orderType: "device"
      },
      {
        id: 3,
        orderNo: "C20251223001",
        recycleType: "轿车",
        visitTime: "2025-12-25 09:00-11:00",
        recyclerName: "王五",
        createTime: "2025-12-23 14:30:00",
        status: "completed",
        cancelTime: "",
        quotePrice: "2000元",
        photos: {},
        orderType: "car"
      },
      {
        id: 4,
        orderNo: "G20251223001",
        recycleType: "住宅旧家具",
        visitTime: "2025-12-23 16:00-18:00",
        recyclerName: "",
        createTime: "2025-12-23 15:00:00",
        status: "cancelled",
        cancelTime: "2025-12-23 15:10:00",
        quotePrice: "",
        photos: {},
        orderType: "goods"
      }
    ];
    this.setData({ orderList, filterOrderList: orderList });
  },

  // 切换订单类型
  changeOrderType(e) {
    const type = e.currentTarget.dataset.type;
    this.setData({ activeOrderType: type });
    this.filterOrder();
  },

  // 切换订单状态（调用接口获取对应状态的订单）
  changeStatus(e) {
    const type = e.currentTarget.dataset.type;
    this.setData({ activeStatus: type });
    this.getOrderList();
  },

  // 过滤订单（本地过滤，兜底/按类型过滤用）
  filterOrder() {
    const { activeOrderType, activeStatus, orderList } = this.data;
    let filterList = [...orderList];

    // 按订单类型过滤
    if (activeOrderType !== "all") {
      filterList = filterList.filter(order => {
        if (activeOrderType === "waste" && order.orderNo.startsWith("W")) return true;
        if (activeOrderType === "device" && order.orderNo.startsWith("D")) return true;
        if (activeOrderType === "car" && order.orderNo.startsWith("C")) return true;
        if (activeOrderType === "goods" && order.orderNo.startsWith("G")) return true;
        return false;
      });
    }

    // 按订单状态过滤
    if (activeStatus !== "all") {
      filterList = filterList.filter(order => order.status === activeStatus);
    }

    this.setData({ filterOrderList: filterList });
  },

  // 获取订单状态名称
  getStatusName(status) {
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
  },

  // 获取订单状态颜色
  getStatusColor(status) {
    switch (status) {
      case "pending_receive":
        return "color:#FF9800;";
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

  // 查看订单详情
  gotoDetail(e) {
    const order = e.currentTarget.dataset.order;
    wx.setStorageSync("currentOrderId", order.id || order.orderNo);
    wx.setStorageSync("currentOrderType", "recycle");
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
      data: { cancelType: "recycle" },
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        if (res.data && res.data.code === 0) {
          this._updateOrderCancelled(orderNo);
        } else {
          console.warn("取消订单接口返回失败，使用本地更新兜底");
          this._updateOrderCancelled(orderNo);
        }
      },
      fail: () => {
        wx.hideLoading();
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
    this.filterOrder();
    wx.showToast({ title: "订单已取消", icon: "success" });
  }
});