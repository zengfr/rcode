const app = getApp();

Page({
  data: {
    mode: 'list',
    orderId: null,
    orderList: [],
    order: {},
    isAccepting: false,
    isCancelling: false,
    isCompleting: false,
    cancelReason: '',
    offerPrice: '',
    payAmount: '',
    payVoucher: '',
    loading: true
  },

  onLoad(options) {
    if (options.mode === 'list') {
      this.setData({ mode: 'list' });
      this.loadOrderList();
    } else if (options.orderId) {
      this.setData({ orderId: options.orderId, mode: 'detail' });
      this.loadOrderDetail(options.orderId);
    }
  },

  loadOrderList() {
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/wasteOrderList',
      data: { pageNum: 1, pageSize: 50 },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          this.setData({ orderList: res.data.data.list || [] });
        }
      },
      complete: () => app.hideLoading()
    });
  },

  loadOrderDetail(orderId) {
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/wasteOrderDetail/' + orderId,
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const order = res.data.data;
          order._statusName = app.getWasteStatusName(order.status);
          order._statusColor = app.getWasteStatusColor(order.status);
          this.setData({
            order: order,
            loading: false
          });
        }
      },
      complete: () => app.hideLoading()
    });
  },

  goToOrderDetail(e) {
    const orderId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: '/pages/recycler/home/wasteOrderDetail?orderId=' + orderId
    });
  },

  acceptOrder() {
    wx.showModal({
      title: '确认接单',
      content: '接单前请先电话联系客户，确认上门时间。确认接单？',
      success: (res) => {
        if (res.confirm) {
          const recyclerId = app.globalData.roleId || app.globalData.recyclerId;
          if (!recyclerId) {
            app.errorTip('请先登录绑定角色');
            return;
          }
          app.loading();
          const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
          app.request({
            url: app.globalData.urlBase + apiPrefix + '/acceptWasteOrder',
            data: { orderId: this.data.orderId, recyclerId: recyclerId },
            method: 'POST',
            success: (res) => {
              if (res.data.code === 0) {
                app.successTip('接单成功');
                setTimeout(() => wx.navigateBack(), 1500);
              } else {
                app.errorTip(res.data.msg);
              }
            },
            complete: () => app.hideLoading()
          });
        }
      }
    });
  },

  showCancelModal() {
    this.setData({ isCancelling: true, cancelReason: '' });
  },

  hideCancelModal() {
    this.setData({ isCancelling: false });
  },

  onCancelReasonInput(e) {
    this.setData({ cancelReason: e.detail.value });
  },

  confirmCancel() {
    if (!this.data.cancelReason.trim()) {
      app.errorTip('请填写取消原因');
      return;
    }
    const recyclerId = app.globalData.roleId || app.globalData.recyclerId;
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/cancelWasteOrder',
      data: {
        orderId: this.data.orderId,
        recyclerId: recyclerId,
        cancelReason: this.data.cancelReason
      },
      method: 'POST',
      success: (res) => {
        if (res.data.code === 0) {
          app.successTip('已取消');
          setTimeout(() => wx.navigateBack(), 1500);
        } else {
          app.errorTip(res.data.msg);
        }
      },
      complete: () => {
        app.hideLoading();
        this.setData({ isCancelling: false });
      }
    });
  },

  showCompleteForm() {
    this.setData({ isCompleting: true, offerPrice: '', payAmount: '', payVoucher: '' });
  },

  hideCompleteForm() {
    this.setData({ isCompleting: false });
  },

  onPriceInput(e) {
    this.setData({ offerPrice: e.detail.value });
  },

  onPayAmountInput(e) {
    this.setData({ payAmount: e.detail.value });
  },

  uploadVoucher() {
    wx.chooseImage({
      count: 1,
      sizeType: ['compressed'],
      sourceType: ['camera', 'album'],
      success: (res) => {
        const filePath = res.tempFilePaths[0];
        app.uploadFile({
          url: app.globalData.urlBase + '/upload/upload',
          filePath: filePath,
          name: 'file',
          success: (uploadRes) => {
            const data = JSON.parse(uploadRes.data);
            if (data.code === 0) {
              this.setData({ payVoucher: data.data });
              app.successTip('上传成功');
            } else {
              app.errorTip('上传失败');
            }
          },
          fail: () => app.errorTip('上传失败')
        });
      }
    });
  },

  submitComplete() {
    const { offerPrice, payAmount, payVoucher, orderId } = this.data;
    if (!offerPrice || Number(offerPrice) <= 0) {
      app.errorTip('请填写回收价');
      return;
    }
    if (!payAmount || Number(payAmount) <= 0) {
      app.errorTip('请填写打款金额');
      return;
    }
    if (!payVoucher) {
      app.errorTip('请上传打款凭据');
      return;
    }
    const recyclerId = app.globalData.roleId || app.globalData.recyclerId;
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/completeWasteOrder',
      data: {
        orderId: orderId,
        recyclerId: recyclerId,
        offerPrice: offerPrice,
        payAmount: payAmount,
        payVoucher: payVoucher
      },
      method: 'POST',
      success: (res) => {
        if (res.data.code === 0) {
          app.successTip('回收完成');
          setTimeout(() => wx.navigateBack(), 1500);
        } else {
          app.errorTip(res.data.msg);
        }
      },
      complete: () => {
        app.hideLoading();
        this.setData({ isCompleting: false });
      }
    });
  },

  getOrderTypeName(type) {
    const map = { 1: '废品', 2: '旧设备', 3: '报废机动车', 4: '清旧货物' };
    return map[type] || '其他';
  }
});
