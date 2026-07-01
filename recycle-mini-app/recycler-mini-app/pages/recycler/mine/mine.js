const app = getApp();

Page({
  data: {
    recyclerId: null,
    userId: null,
    recyclerInfo: {},
    isOnline: 0,
    businessData: {},
    loading: true
  },

  onLoad() {
    // 优先从 globalData 读取（登录时已写入）
    const roleInfo = app.globalData.roleInfo;
    if (roleInfo && app.globalData.roleType === 'recycler') {
      this.setData({
        recyclerInfo: roleInfo,
        recyclerId: roleInfo.id,
        userId: roleInfo.userId,
        isOnline: roleInfo.isOnline || 0
      });
    } else {
      // 兼容旧缓存
      const cached = wx.getStorageSync('recyclerInfo');
      if (cached) {
        this.setData({
          userId: cached.userId,
          recyclerId: cached.id
        });
      }
    }
  },

  onShow() {
    if (typeof this.getTabBar === 'function' && this.getTabBar()) {
      this.getTabBar().setData({ selected: 2 });
    }
    this.loadRecyclerInfo();
  },

  loadRecyclerInfo() {
    const roleInfo = app.globalData.roleInfo;
    // 优先使用 globalData 中的角色信息
    if (roleInfo && app.globalData.roleType === 'recycler') {
      this.setData({
        recyclerInfo: roleInfo,
        recyclerId: roleInfo.id,
        userId: roleInfo.userId,
        isOnline: roleInfo.isOnline || 0,
        loading: false
      });
      this.loadBusinessData(roleInfo.id);
      return;
    }

    // 回退：通过 API 查询
    let userId = this.data.userId;
    if (!userId) {
      userId = app.globalData.userId;
    }
    if (!userId) {
      this.setData({ loading: false });
      return;
    }
    this.setData({ userId: userId });

    app.loading();
    wx.request({
      url: app.globalData.urlBase + '/recyclerApp/recyclerInfo/' + userId,
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const info = res.data.data;
          this.setData({
            recyclerInfo: info,
            recyclerId: info.id,
            userId: info.userId,
            isOnline: info.isOnline || 0,
            loading: false
          });
          wx.setStorageSync('recyclerInfo', info);
          app.globalData.roleId = info.id;
          app.globalData.recyclerId = info.id;
          app.globalData.userId = info.userId;
          app.globalData.roleType = 'recycler';
          app.globalData.roleInfo = info;

          this.loadBusinessData(info.id);
        } else {
          app.errorTip(res.data.msg || '加载失败');
          this.setData({ loading: false });
        }
      },
      fail: () => {
        app.hideLoading();
        this.setData({ loading: false });
      },
      complete: () => app.hideLoading()
    });
  },

  loadBusinessData(recyclerId) {
    wx.request({
      url: app.globalData.urlBase + '/recyclerApp/recyclerData/' + recyclerId,
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          this.setData({ businessData: res.data.data });
        }
      }
    });
  },

  toggleOnlineStatus() {
    const recyclerId = this.data.recyclerId;
    if (!recyclerId) {
      app.errorTip('请先登录绑定角色');
      return;
    }

    const newStatus = this.data.isOnline === 1 ? 0 : 1;
    app.loading();
    wx.request({
      url: app.globalData.urlBase + '/recyclerApp/updateOnlineStatus',
      data: { recyclerId: recyclerId, isOnline: newStatus },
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

  callPhone(e) {
    const phone = e.currentTarget.dataset.phone || '400-xxx-xxxx';
    app.phoneCalls(phone);
  },

  openCustomerService() {
    wx.openCustomerServiceChat({
      extInfo: { url: '' },
      corpId: '',
      success: () => {},
      fail: () => app.errorTip('客服功能暂不可用')
    });
  },

  onPullDownRefresh() {
    this.loadRecyclerInfo();
    wx.stopPullDownRefresh();
  },

  // 退出登录
  logout() {
    wx.showModal({
      title: '提示',
      content: '确定要退出登录吗？',
      success: (res) => {
        if (res.confirm) {
          app.switchRole();
        }
      }
    });
  }
});
