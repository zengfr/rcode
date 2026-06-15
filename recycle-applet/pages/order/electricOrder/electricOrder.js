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

  // 获取订单列表
  getOrderList() {
    const orderList = [
      {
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
    this.setData({
      orderList,
      filterOrderList: orderList
    });
  },

  // 切换订单状态
  changeStatus(e) {
    const type = e.currentTarget.dataset.type;
    this.setData({
      activeStatus: type
    });

    // 过滤订单
    let filterList = [];
    if (type === "all") {
      filterList = this.data.orderList;
    } else {
      filterList = this.data.orderList.filter(order => order.status === type);
    }
    this.setData({
      filterOrderList: filterList
    });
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
    wx.setStorageSync("currentOrder", order);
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

          // 重新过滤订单
          let filterList = [];
          if (this.data.activeStatus === "all") {
            filterList = orderList;
          } else {
            filterList = orderList.filter(order => order.status === this.data.activeStatus);
          }

          this.setData({
            orderList,
            filterOrderList: filterList
          });

          wx.showToast({
            title: "订单已取消",
            icon: "success"
          });
        }
      }
    });
  }
});