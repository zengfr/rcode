const app = getApp();

Page({
  data: {
    transportStaffId: null,
    userId: null,
    staffInfo: {},
    isOnline: 0,
    businessData: {},
    loading: true
  },

  onLoad() {
    this.loadStaffInfo();
  },

  onShow() {
    if (typeof this.getTabBar === 'function' && this.getTabBar()) {
      this.getTabBar().setData({ selected: 2 });
    }
    this.loadStaffInfo();
  },

  loadStaffInfo() {
    const roleInfo = app.globalData.roleInfo;
    if (roleInfo && app.globalData.roleType === 'transport') {
      this.setData({
        staffInfo: roleInfo,
        transportStaffId: roleInfo.id,
        userId: roleInfo.userId,
        isOnline: roleInfo.isOnline || 0
      });
      this.loadBusinessData(roleInfo.id);
    } else {
      this.setData({ loading: false });
    }
  },

  loadBusinessData(id) {
    const apiPrefix = app.getApiPrefix();
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/transportData/' + id,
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
    const id = this.data.transportStaffId;
    if (!id) return;
    const newStatus = this.data.isOnline === 1 ? 0 : 1;
    app.loading();
    const apiPrefix = app.getApiPrefix();
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/updateOnlineStatus',
      data: { transportStaffId: id, isOnline: newStatus },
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

  onPullDownRefresh() {
    this.loadStaffInfo();
    wx.stopPullDownRefresh();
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
  }
});
