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

  // 获取订单列表
  getOrderList() {
    const orderList = [
      {
        orderNo: "W20251223001",
        recycleType: "废纸+废金属",
        visitTime: "2025-12-24 09:00-11:00",
        recyclerName: "李四",
        createTime: "2025-12-23 10:30:00",
        status: "pending_visit",
        cancelTime: "",
        quotePrice: "50元",
        photos: {}
      },
      {
        orderNo: "D20251223001",
        recycleType: "工业设备",
        visitTime: "2025-12-24 14:00-16:00",
        recyclerName: "",
        createTime: "2025-12-23 11:30:00",
        status: "pending_receive",
        cancelTime: "",
        quotePrice: "",
        photos: {}
      },
      {
        orderNo: "C20251223001",
        recycleType: "轿车",
        visitTime: "2025-12-25 09:00-11:00",
        recyclerName: "王五",
        createTime: "2025-12-23 14:30:00",
        status: "completed",
        cancelTime: "",
        quotePrice: "2000元",
        photos: {}
      },
      {
        orderNo: "G20251223001",
        recycleType: "住宅旧家具",
        visitTime: "2025-12-23 16:00-18:00",
        recyclerName: "",
        createTime: "2025-12-23 15:00:00",
        status: "cancelled",
        cancelTime: "2025-12-23 15:10:00",
        quotePrice: "",
        photos: {}
      }
    ];
    this.setData({
      orderList,
      filterOrderList: orderList
    });
  },

  // 切换订单类型
  changeOrderType(e) {
    const type = e.currentTarget.dataset.type;
    this.setData({
      activeOrderType: type
    });
    this.filterOrder();
  },

  // 切换订单状态
  changeStatus(e) {
    const type = e.currentTarget.dataset.type;
    this.setData({
      activeStatus: type
    });
    this.filterOrder();
  },

  // 过滤订单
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

    this.setData({
      filterOrderList: filterList
    });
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
    wx.setStorageSync("currentOtherOrder", order);
    wx.navigateTo({
      url: "/pages/order/orderDetail/orderDetail"
    });
  },

  // 取消订单
  cancelOrder(e) {
    const orderNo = e.currentTarget.dataset.orderNo;
    wx.showModal({
      title: "提示",
      content: "确定要取消该订单吗？",
      success: (res) => {
        if (res.confirm) {
          // 模拟取消订单
          const orderList = this.data.orderList.map(order => {
            if (order.orderNo === orderNo) {
              return {
                ...order,
                status: "cancelled",
                cancelTime: new Date().toLocaleString()
              };
            }
            return order;
          });

          this.setData({
            orderList
          });
          this.filterOrder();

          wx.showToast({
            title: "订单已取消",
            icon: "success"
          });
        }
      }
    });
  }
});