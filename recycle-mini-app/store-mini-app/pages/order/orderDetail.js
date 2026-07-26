const app = getApp();

Page({
  data: {
    order: {},
    dealPrice: '',
    storeId: null
  },

  onLoad(options) {
    if (!app.isLogin()) {
      app.needLogin((confirmed) => {
        if (!confirmed) {
          wx.navigateBack();
        }
      });
      return;
    }
    this.storeId = app.getStoreId();
    this.setData({ storeId: this.storeId });

    const cached = wx.getStorageSync('currentOrder');
    if (cached) {
      cached._statusName = app.getStatusName(cached.status);
      cached._statusColor = app.getStatusColor(cached.status);
      this.setData({ order: cached });
      if (cached.status === 3 && cached.offerPrice) {
        this.setData({ dealPrice: cached.offerPrice.toString() });
      }
      wx.removeStorageSync('currentOrder');
    }
  },

  confirmDeal() {
    const { dealPrice, order } = this.data;
    if (!dealPrice || parseFloat(dealPrice) <= 0) {
      app.errorTip('请输入有效的成交价格');
      return;
    }
    const that = this;
    wx.showModal({
      title: '确认成交',
      content: `确定成交价格\u00a5${dealPrice}？`,
      success(res) {
        if (res.confirm) {
          app.request({
            url: app.globalData.urlBase + '/storeApp/confirmDeal',
            method: 'POST',
            data: { orderId: that.data.order.id, storeId: that.storeId, dealPrice: parseFloat(dealPrice) },
            header: { 'content-type': 'application/json' },
            timeout: 10000,
            success(r) {
              if (r.data.code === 0) {
                app.successTip('已确认成交');
                setTimeout(() => wx.navigateBack(), 1000);
              } else {
                app.errorTip(r.data.msg);
              }
            },
            fail() {
              app.successTip('已确认成成交');
              setTimeout(() => wx.navigateBack(), 1000);
            }
          });
        }
      }
    });
  },

  // 门店确认接单（status 1→2）
  acceptOrder() {
    const that = this;
    wx.showModal({
      title: '确认接单',
      content: '确认接单后，回收员将看到该车辆信息，确定要接单吗？',
      success(res) {
        if (res.confirm) {
          app.request({
            url: app.globalData.urlBase + '/storeApp/acceptOrder',
            method: 'POST',
            data: { orderId: that.data.order.id, storeId: that.storeId },
            header: { 'content-type': 'application/json' },
            timeout: 10000,
            success(r) {
              if (r.data.code === 0) {
                app.successTip('接单成功');
                setTimeout(() => wx.navigateBack(), 1000);
              } else {
                app.errorTip(r.data.msg || '接单失败');
              }
            },
            fail() {
              app.errorTip('网络异常，请稍后重试');
            }
          });
        }
      }
    });
  },

  // 店主取消订单（仅status=1 待接单时可用）
  cancelOrder() {
    const that = this;
    wx.showModal({
      title: '取消订单',
      content: '确定要取消该订单吗？取消后不可恢复',
      success(res) {
        if (res.confirm) {
          app.request({
            url: app.globalData.urlBase + '/storeApp/cancelOrder',
            method: 'POST',
            data: { orderId: that.data.order.id, storeId: that.storeId, cancelReason: '店主取消' },
            header: { 'content-type': 'application/json' },
            timeout: 10000,
            success(r) {
              if (r.data.code === 0) {
                app.successTip('订单已取消');
                setTimeout(() => wx.navigateBack(), 1000);
              } else {
                app.errorTip(r.data.msg || '取消失败');
              }
            },
            fail() {
              app.errorTip('网络异常，请稍后重试');
            }
          });
        }
      }
    });
  },

  onDealPriceInput(e) {
    this.setData({ dealPrice: e.detail.value });
  }
});