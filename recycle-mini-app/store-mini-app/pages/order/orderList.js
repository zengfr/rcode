const app = getApp();

Page({
  data: {
    statusTabs: [
      { status: 1, name: '待接单', key: 'pendingReceive' },
      { status: 2, name: '待上门', key: 'pendingVisit' },
      { status: 3, name: '待确认价格', key: 'pendingConfirm' },
      { status: 4, name: '已成交', key: 'dealed' },
      { status: 5, name: '待打款', key: 'pendingPay' },
      { status: 6, name: '已完成', key: 'completed' },
      { status: 7, name: '已取消', key: 'cancelled' }
    ],
    activeStatus: 3,
    activeStatusIndex: 2,
    orderList: [],
    statusCounts: {},
    isLogin: false
  },

  onLoad() {
    this.checkLoginAndLoad();
  },

  onShow() {
    this.checkLoginAndLoad();
  },

  // 检查登录状态并加载数据（未登录也允许浏览体验，使用示例数据�?
  checkLoginAndLoad() {
    const isLogin = app.isLogin();
    this.setData({ isLogin });
    this.storeId = app.getStoreId();
    if (isLogin && this.storeId) {
      this.loadOrders();
    } else {
      // 未登录时加载示例数据供用户体验浏�?
      this.setData({
        orderList: this.getMockOrders(),
        statusCounts: { pendingReceive: 3, pendingVisit: 2, pendingConfirm: 5, dealed: 4, pendingPay: 2, completed: 8, cancelled: 1 }
      });
    }
  },

  // 跳转登录页（体验浏览后自行选择登录�?
  goLogin() {
    wx.navigateTo({ url: '/pages/login/login' });
  },

  loadOrders() {
    app.loading();
    const that = this;
    console.log(app.globalData.urlBase);
    app.request({
      url: app.globalData.urlBase + '/storeApp/orderList',
      data: { storeId: this.storeId, status: this.data.activeStatus },
      method: 'GET',
      timeout: 10000,
      success(res) {
        app.hideLoading();
        if (res.data.code === 0) {
          const data = res.data.data;
          const list = (data.list || []).map(item => {
            item._statusName = app.getStatusName(item.status);
            item._statusColor = app.getStatusColor(item.status);
            return item;
          });
          that.setData({
            orderList: list,
            statusCounts: data.statusCounts || {}
          });
        } else {
          // 降级使用模拟数据
          that.setData({ orderList: that.getMockOrders() });
        }
      },
      fail:function(err) {
        console.error('Request failed:', err);
        app.hideLoading();
        that.setData({ orderList: that.getMockOrders() });
        that.setData({ statusCounts: { pendingReceive: 3, pendingVisit: 2, pendingConfirm: 5, dealed: 4, pendingPay: 2, completed: 8, cancelled: 1 } });
      }
    });
  },

  getMockOrders() {
    const allOrders = [
      { id: 1, orderNo: 'V20260115001', frameNo: '1234567890ABCDEF', vehicleType: '五个电瓶（铅酸电池）', batteryType: '铅酸 20A', batteryCount: 5, status: 3, offerPrice: 350, createTime: '2026-01-15 10:00' },
      { id: 2, orderNo: 'V20260115002', frameNo: '0987654321FEDCBA', vehicleType: '六个电瓶（锂电池）', batteryType: '锂电池', batteryCount: 6, status: 1, createTime: '2026-01-15 11:00' },
      { id: 3, orderNo: 'V20260115003', frameNo: '1122334455667788', vehicleType: '四个电瓶（铅酸电池）', batteryType: '铅酸 12A', batteryCount: 4, status: 2, createTime: '2026-01-14 15:00' },
      { id: 4, orderNo: 'V20260114004', frameNo: '8877665544332211', vehicleType: '磷酸铁锂三元锂(48V/20V/2V)', batteryType: '锂电池', batteryCount: 2, status: 4, totalAmount: 380, createTime: '2026-01-13 09:00' },
      { id: 5, orderNo: 'V20260112005', frameNo: '5566778899001122', vehicleType: '三个电瓶（锂电池）', batteryType: '锂电池', batteryCount: 3, status: 6, totalAmount: 200, createTime: '2026-01-10 14:00' }
    ];
    return allOrders.filter(o => o.status === this.data.activeStatus).map(item => {
      item._statusName = app.getStatusName(item.status);
      item._statusColor = app.getStatusColor(item.status);
      return item;
    });
  },

  changeStatus(e) {
    const idx = e.currentTarget.dataset.index;
    const tab = this.data.statusTabs[idx];
    this.setData({ activeStatus: tab.status, activeStatusIndex: idx });
    if (app.isLogin() && this.storeId) {
      this.loadOrders();
    } else {
      // 未登录时切换状态仅刷新示例数据，不发起请求
      this.setData({ orderList: this.getMockOrders() });
    }
  },

  gotoDetail(e) {
    if (!app.isLogin()) {
      app.needLogin();
      return;
    }
    const order = e.currentTarget.dataset.order;
    wx.setStorageSync('currentOrder', order);
    wx.navigateTo({ url: '/pages/order/orderDetail' });
  },

  cancelOrder(e) {
    if (!app.isLogin()) {
      app.needLogin();
      return;
    }
    const orderId = e.currentTarget.dataset.id;
    const that = this;
    wx.showModal({
      title: '提示',
      content: '确定要取消该订单吗？',
      success(res) {
        if (res.confirm) {
          app.request({
            url: app.globalData.urlBase + '/storeApp/cancelOrder',
            method: 'POST',
            data: { orderId, storeId: that.storeId, cancelReason: '店主取消' },
            header: { 'content-type': 'application/json' },
            success(r) {
              if (r.data.code === 0) {
                app.successTip('订单已取消');
                that.loadOrders();
              } else {
                app.errorTip(r.data.msg);
              }
            }
          });
        }
      }
    });
  }
});
