const app = getApp();

Page({
  data: {
    salesmanId: null,
    userId: null,
    salesmanInfo: {},
    isOnline: 0,
    businessData: {},
    loading: true
  },

  onLoad() {
    this.loadSalesmanInfo();
  },

  onShow() {
    if (typeof this.getTabBar === 'function' && this.getTabBar()) {
      this.getTabBar().setData({ selected: 1 });
    }
    this.loadSalesmanInfo();
  },

  loadSalesmanInfo() {
    const roleInfo = app.globalData.roleInfo;
    if (roleInfo && app.globalData.roleType === 'salesman') {
      this.setData({
        salesmanInfo: roleInfo,
        salesmanId: roleInfo.id,
        userId: roleInfo.userId,
        isOnline: roleInfo.isOnline || 0
      });
      this.loadBusinessData(roleInfo.id);
    } else {
      this.setData({ loading: false });
    }
  },

  loadBusinessData(salesmanId) {
    const apiPrefix = app.getApiPrefix();
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/salesmanData/' + salesmanId,
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          this.setData({
            businessData: res.data.data,
            loading: false
          });
        }
      },
      fail: () => this.setData({ loading: false }),
      complete: () => app.hideLoading()
    });
  },

  toggleOnlineStatus() {
    const salesmanId = this.data.salesmanId;
    if (!salesmanId) {
      app.errorTip('请先绑定业务员信息');
      return;
    }
    const newStatus = this.data.isOnline === 1 ? 0 : 1;
    app.loading();
    const apiPrefix = app.getApiPrefix();
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/updateOnlineStatus',
      data: { salesmanId: salesmanId, isOnline: newStatus },
      method: 'POST',
      success: (res) => {
        if (res.data.code === 0) {
          this.setData({ isOnline: newStatus });
          app.successTip(res.data.msg || '操作成功');
        } else {
          app.errorTip(res.data.msg || '操作失败');
        }
      },
      complete: () => app.hideLoading()
    });
  },

  switchRole() {
    wx.showActionSheet({
      itemList: ['切换到回收员', '切换到清运人员'],
      success: (res) => {
        if (res.tapIndex === 0) {
          app.switchRole();
        } else if (res.tapIndex === 1) {
          app.globalData.roleType = 'transport';
          app.switchRole();
        }
      }
    });
  },

  // 退出登�?
  logout() {
    wx.showModal({
      title: '提示',
      content: '确定要退出登录吗',
      success: (res) => {
        if (res.confirm) {
          app.switchRole();
        }
      }
    });
  },

  onPullDownRefresh() {
    this.loadSalesmanInfo();
    wx.stopPullDownRefresh();
  }
});
