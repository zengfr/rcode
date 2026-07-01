const app = getApp();

Page({
  data: {
    orderType: '',
    orderId: null,
    order: {},
    storeName: '',
    storePhone: '',
    storeAddress: '',
    loading: true
  },

  onLoad() {
    const order = wx.getStorageSync('currentOrder');
    if (order) {
      this.setData({
        orderType: order.orderType || 'waste',
        orderId: order.id
      });
      this.loadOrderDetail(order.orderType || 'waste', order.id);
    }
  },

  loadOrderDetail(type, orderId) {
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    wx.request({
      url: app.globalData.urlBase + apiPrefix + '/myOrderDetail',
      data: { type: type, orderId: orderId },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const data = res.data.data;
          this.setData({
            order: data.order || {},
            storeName: data.storeName || '',
            storePhone: data.storePhone || '',
            storeAddress: data.storeAddress || '',
            orderType: data.type || type,
            loading: false
          });
        }
      },
      fail: () => {
        app.errorTip('加载失败');
      },
      complete: () => app.hideLoading()
    });
  },

  callStore() {
    app.phoneCalls(this.data.storePhone);
  },

  getStatusName(status) {
    if (this.data.orderType === 'vehicle') {
      return app.getVehicleStatusName(status);
    }
    return app.getWasteStatusName(status);
  },

  getStatusColor(status) {
    if (this.data.orderType === 'vehicle') {
      return app.getVehicleStatusColor(status);
    }
    return app.getWasteStatusColor(status);
  }
});
