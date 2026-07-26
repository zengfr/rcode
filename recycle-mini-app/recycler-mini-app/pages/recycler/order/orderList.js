const app = getApp();

Page({
  data: {
    currentTab: 'all',
    orderList: [],
    loading: true,
    pageNum: 1,
    hasMore: true
  },

  onLoad() {
    this.loadOrders();
  },

  onShow() {
    if (typeof this.getTabBar === 'function' && this.getTabBar()) {
      this.getTabBar().setData({ selected: 1 });
    }
    this.loadOrders();
  },

  switchTab(e) {
    const tab = e.currentTarget.dataset.tab;
    if (tab === this.data.currentTab) return;
    this.setData({ currentTab: tab, pageNum: 1, orderList: [] });
    this.loadOrders();
  },

  loadOrders() {
    const recyclerId = app.globalData.roleId || app.globalData.recyclerId;
    if (!recyclerId) {
      this.setData({ loading: false });
      return;
    }

    const { currentTab, pageNum } = this.data;
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    const params = {
      recyclerId: recyclerId,
      pageNum: pageNum,
      pageSize: 20
    };

    if (currentTab === 'vehicle') {
      params.orderType = 'vehicle';
    } else if (currentTab === 'waste') {
      params.orderType = 'waste';
    } else {
      params.orderType = 'all';
    }

    app.loading();
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/myOrders',
      data: params,
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const list = res.data.data.list || [];
          // 预计算状态显示信息，避免 WXML 调用函数可能不渲染
          list.forEach(item => {
            item._statusName = item.orderType === 'waste'
              ? app.getWasteStatusName(item.status)
              : app.getVehicleStatusName(item.status);
            item._statusColor = item.orderType === 'waste'
              ? app.getWasteStatusColor(item.status)
              : app.getVehicleStatusColor(item.status);
          });
          this.setData({
            orderList: list,
            hasMore: list.length >= 20,
            loading: false
          });
        }
      },
      complete: () => app.hideLoading()
    });
  },

  loadMore() {
    if (!this.data.hasMore) return;
    this.setData({ pageNum: this.data.pageNum + 1 });
    this.loadOrders();
  },

  goToOrderDetail(e) {
    const item = e.currentTarget.dataset.item;
    wx.setStorageSync('currentOrder', item);
    wx.navigateTo({
      url: '/pages/recycler/order/orderDetail'
    });
  },

  getStatusStyle(orderType, status) {
    if (orderType === 'waste') {
      return app.getWasteStatusColor(status);
    }
    return app.getVehicleStatusColor(status);
  },

  getStatusText(orderType, status) {
    if (orderType === 'waste') {
      return app.getWasteStatusName(status);
    }
    return app.getVehicleStatusName(status);
  },

  onPullDownRefresh() {
    this.setData({ pageNum: 1, orderList: [] });
    this.loadOrders();
    wx.stopPullDownRefresh();
  },

  onReachBottom() {
    this.loadMore();
  }
});
