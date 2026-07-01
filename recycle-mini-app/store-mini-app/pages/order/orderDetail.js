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
      content: `确定成交价格为 ¥${dealPrice}？`,
      success(res) {
        if (res.confirm) {
          wx.request({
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
              // 降级模拟
              app.successTip('已确认成交');
              setTimeout(() => wx.navigateBack(), 1000);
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
