const app = getApp();

Page({
  data: {
    isLogin: false,
    storeInfo: {},
    storeData: {},
    userInfo: {}
  },

  onLoad() {
    this.checkLoginState();
  },

  onShow() {
    this.checkLoginState();
    if (this.data.isLogin) {
      this.loadStoreInfo();
      this.loadStoreData();
    }
  },

  // 检查登录状态（与用户端一致，基于 userInfo�?
  checkLoginState() {
    const isLogin = app.isLogin();
    const storeId = app.getStoreId();
    this.storeId = storeId;
    this.setData({
      isLogin: isLogin,
      userInfo: app.globalData.userInfo || {}
    });
  },

  // 跳转登录
  goLogin() {
    wx.navigateTo({ url: '/pages/login/login' });
  },

  // 退出登录（与用户端一致）
  logout() {
    app.logout();
  },

  loadStoreInfo() {
    const that = this;
    if (!this.storeId) return;
    app.request({
      url: app.globalData.urlBase + '/storeApp/storeInfo/' + this.storeId,
      success(res) {
        if (res.data.code === 0) {
          that.setData({ storeInfo: res.data.data || {} });
          wx.setStorageSync('storeInfo', res.data.data);
        }
      },
      fail() {
        that.setData({
          storeInfo: {
            storeName: 'test小牛电动车回收门店（城东店）', storeImg: '', brandName: '小牛电动车',
            address: '广东省广州市天河区xxx路xxx', businessHours: '09:00-18:00', contactPerson: '张老板', contactPhone: '13800138000'
          }
        });
      }
    });
  },

  loadStoreData() {
    const that = this;
    if (!this.storeId) return;
    app.request({
      url: app.globalData.urlBase + '/storeApp/storeData/' + this.storeId,
      timeout: 10000,
      success(res) {
        if (res.data.code === 0) {
          that.setData({ storeData: res.data.data || {} });
        }
      },
      fail() {
        that.setData({
          storeData: {
            currentVehicles: 16, currentAmount: 5800, totalDealCount: 128, totalDealAmount: 38400, profitAmount: 7680
          }
        });
      }
    });
  },

  // 拨打门店电话
  callStorePhone() {
    const phone = this.data.storeInfo.contactPhone;
    if (!phone) {
      app.errorTip('暂无门店联系电话');
      return;
    }
    app.phoneCalls(phone);
  },

  // 拨打平台客服电话
  callPlatformService() {
    app.phoneCalls('4001234567');
  },

  openOnlineService() {
    wx.openCustomerServiceChat({
      extInfo: { url: 'https://service.weixin.qq.com' },
      fail: () => app.errorTip('打开在线客服失败')
    });
  },

  onPullDownRefresh() {
    if (this.data.isLogin) {
      this.loadStoreInfo();
      this.loadStoreData();
    }
    wx.stopPullDownRefresh();
  }
});
