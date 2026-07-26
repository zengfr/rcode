const app = getApp();

Page({
  data: {
    orderType: '',
    orderId: null,
    order: {},
    storeName: '',
    storePhone: '',
    storeAddress: '',
    loading: true,
    // 完成回收表单
    isCompleting: false,
    offerPrice: '',
    payAmount: '',
    payVoucher: '',
    // 取消弹窗
    isCancelling: false,
    cancelReason: ''
  },

  onLoad() {
    const order = wx.getStorageSync('currentOrder');
    if (order) {
      console.log('[orderDetail] 缓存订单:', JSON.stringify(order));
      this.setData({
        orderType: order.orderType || 'waste',
        orderId: order.id
      });
      this.loadOrderDetail(order.orderType || 'waste', order.id);
    } else {
      this.setData({ loading: false });
      app.errorTip('暂无订单信息');
    }
  },

  loadOrderDetail(type, orderId) {
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/myOrderDetail',
      data: { type: type, orderId: orderId },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const data = res.data.data;
          const order = data.order || {};
          // 预计算状态显示
          const orderType = data.type || type;
          order._statusName = orderType === 'vehicle'
            ? app.getVehicleStatusName(order.status)
            : app.getWasteStatusName(order.status);
          order._statusColor = orderType === 'vehicle'
            ? app.getVehicleStatusColor(order.status)
            : app.getWasteStatusColor(order.status);
          this.setData({
            order: order,
            storeName: data.storeName || '',
            storePhone: data.storePhone || '',
            storeAddress: data.storeAddress || '',
            orderType: orderType,
            loading: false
          });
        } else {
          this.setData({ loading: false });
          app.errorTip(res.data.msg || '加载失败');
        }
      },
      fail: () => {
        this.setData({ loading: false });
        app.errorTip('加载失败');
      },
      complete: () => app.hideLoading()
    });
  },

  callStore() {
    app.phoneCalls(this.data.storePhone);
  },

  // ===== 废品订单操作 =====

  // 显示完成回收表单
  showCompleteForm() {
    this.setData({
      isCompleting: true,
      offerPrice: '',
      payAmount: '',
      payVoucher: ''
    });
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
    const that = this;
    wx.chooseImage({
      count: 1,
      success: (res) => {
        const tempPath = res.tempFilePaths[0];
        wx.uploadFile({
          url: app.globalData.urlBase + '/upload/upload',
          filePath: tempPath,
          name: 'file',
          success: (uploadRes) => {
            try {
              const data = JSON.parse(uploadRes.data);
              if (data.code === 0 && data.data) {
                that.setData({ payVoucher: data.data });
              } else {
                app.errorTip('上传失败');
              }
            } catch (e) {
              that.setData({ payVoucher: tempPath });
            }
          },
          fail: () => {
            app.errorTip('上传失败');
          }
        });
      }
    });
  },

  // 提交完成回收（废品订单 2→3）
  submitComplete() {
    const { offerPrice, payAmount, payVoucher } = this.data;
    if (!offerPrice || parseFloat(offerPrice) <= 0) {
      app.errorTip('请输入回收价格');
      return;
    }
    if (!payAmount || parseFloat(payAmount) <= 0) {
      app.errorTip('请输入打款金额');
      return;
    }
    if (!payVoucher) {
      app.errorTip('请上传打款凭证');
      return;
    }

    const that = this;
    wx.showModal({
      title: '确认完成',
      content: '确定要完成该回收订单吗？',
      success(res) {
        if (res.confirm) {
          app.loading();
          const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
          app.request({
            url: app.globalData.urlBase + apiPrefix + '/completeWasteOrder',
            method: 'POST',
            data: {
              orderId: that.data.orderId,
              recyclerId: app.globalData.roleId || app.globalData.recyclerId,
              offerPrice: parseFloat(offerPrice),
              payAmount: parseFloat(payAmount),
              payVoucher: payVoucher
            },
            success: (res) => {
              if (res.data.code === 0) {
                app.successTip('回收完成');
                setTimeout(() => wx.navigateBack(), 1000);
              } else {
                app.errorTip(res.data.msg);
              }
            },
            complete: () => {
              app.hideLoading();
              that.setData({ isCompleting: false });
            }
          });
        }
      }
    });
  },

  // 显示取消弹窗
  showCancelModal() {
    this.setData({ isCancelling: true, cancelReason: '' });
  },

  hideCancelModal() {
    this.setData({ isCancelling: false });
  },

  onCancelReasonInput(e) {
    this.setData({ cancelReason: e.detail.value });
  },

  // 取消废品订单（2→4）
  confirmCancel() {
    const { cancelReason } = this.data;
    if (!cancelReason.trim()) {
      app.errorTip('请填写取消原因');
      return;
    }

    const that = this;
    wx.showModal({
      title: '确认取消',
      content: '确定要取消该订单吗？',
      success(res) {
        if (res.confirm) {
          app.loading();
          const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
          app.request({
            url: app.globalData.urlBase + apiPrefix + '/cancelWasteOrder',
            method: 'POST',
            data: {
              orderId: that.data.orderId,
              recyclerId: app.globalData.roleId || app.globalData.recyclerId,
              cancelReason: cancelReason
            },
            success: (res) => {
              if (res.data.code === 0) {
                app.successTip('订单已取消');
                setTimeout(() => wx.navigateBack(), 1000);
              } else {
                app.errorTip(res.data.msg);
              }
            },
            complete: () => {
              app.hideLoading();
              that.setData({ isCancelling: false });
            }
          });
        }
      }
    });
  },

  // ===== 电动车订单操作 =====

  cancelVehicleOrder() {
    const that = this;
    wx.showModal({
      title: '取消订单',
      content: '确定要取消该电动车订单吗？',
      success(res) {
        if (res.confirm) {
          wx.showModal({
            title: '填写取消原因',
            content: '请输入取消原因',
            editable: true,
            placeholderText: '请填写取消原因',
            success(modalRes) {
              if (modalRes.confirm) {
                app.loading();
                const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
                app.request({
                  url: app.globalData.urlBase + apiPrefix + '/cancelVehicleOrder',
                  method: 'POST',
                  data: {
                    orderId: that.data.orderId,
                    cancelReason: modalRes.content || '回收员取消'
                  },
                  success: (res) => {
                    if (res.data.code === 0) {
                      app.successTip('订单已取消');
                      setTimeout(() => wx.navigateBack(), 1000);
                    } else {
                      app.errorTip(res.data.msg);
                    }
                  },
                  complete: () => app.hideLoading()
                });
              }
            }
          });
        }
      }
    });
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