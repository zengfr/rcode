App({
  onLaunch() {
    this.loginCheck();
  },

  // 带日志的请求封装（页面中通过 app.request(...) 调用）
  request(options) {
    const { url, method, data, header, success, fail, complete } = options;
    console.log(`[API] >>> ${method || 'GET'} ${url}`, data || {});
    wx.request({
      url,
      method,
      data,
      header: header || { 'content-type': 'application/json' },
      success: (res) => {
        console.log(`[API] <<< ${method || 'GET'} ${url}`, res.data);
        success && success(res);
      },
      fail: (err) => {
        console.error(`[API] xxx ${method || 'GET'} ${url}`, err);
        fail && fail(err);
      },
      complete
    });
  },

  // 带日志的上传封装（页面中通过 app.uploadFile(...) 调用）
  uploadFile(options) {
    const { url, filePath, name, formData, success, fail, complete } = options;
    console.log(`[API] >>> UPLOAD ${url}`, { filePath, name, formData });
    wx.uploadFile({
      url,
      filePath,
      name,
      formData,
      success: (res) => {
        console.log(`[API] <<< UPLOAD ${url}`, res.data);
        success && success(res);
      },
      fail: (err) => {
        console.error(`[API] xxx UPLOAD ${url}`, err);
        fail && fail(err);
      },
      complete
    });
  },

  // 登录状态检查（与用户端一致，基于 userInfo 缓存）
  loginCheck() {
    let userInfo = wx.getStorageSync('userInfo');
    if (userInfo) {
      this.globalData.userInfo = userInfo;
      const storeId = wx.getStorageSync('storeId');
      if (storeId) {
        this.globalData.storeId = storeId;
      }
    }
  },

  // 判断是否登录（与用户端一致）
  isLogin() {
    let userInfo = wx.getStorageSync('userInfo');
    if (!userInfo) {
      return false;
    }
    return true;
  },

  // 退出登录（与用户端一致，清除缓存回登录页）
  logout() {
    wx.removeStorageSync('userInfo');
    wx.removeStorageSync('storeId');
    this.globalData.userInfo = null;
    this.globalData.storeId = null;
    wx.reLaunch({ url: '/pages/login/login' });
  },

  // 获取 storeId
  getStoreId() {
    if (this.globalData.storeId) return this.globalData.storeId;
    return wx.getStorageSync('storeId');
  },

  // 跳转登录页（退出登录场景，清空页面栈）
  goLogin() {
    wx.reLaunch({ url: '/pages/login/login' });
  },

  // 体验式登录引导：浏览功能后执行需要登录的操作时调用
  // 弹窗提示并跳转登录页（保留页面栈，登录后可返回继续操作）
  needLogin(callback) {
    wx.showModal({
      title: '提示',
      content: '该操作需要登录后进行，是否前往登录？',
      confirmText: '去登录',
      cancelText: '再看看',
      success: (res) => {
        if (res.confirm) {
          wx.navigateTo({ url: '/pages/login/login' });
        }
        if (callback && typeof callback === 'function') {
          callback(res.confirm);
        }
      }
    });
  },

  // 提示方法
  successTip(text) {
    wx.showToast({ title: text, icon: 'success', duration: 2000 });
  },
  errorTip(text) {
    wx.showToast({ title: text, icon: 'error', duration: 2000 });
  },
  loading() {
    wx.showLoading({ title: "加载中", mask: true });
  },
  hideLoading() {
    wx.hideLoading();
  },

  // 拨打电话
  phoneCalls(phoneNumber) {
    if (phoneNumber) {
      wx.makePhoneCall({
        phoneNumber: phoneNumber,
        fail: () => this.errorTip("拨打电话失败")
      });
    } else {
      this.errorTip("未填写联系电话");
    }
  },

  // 获取状态名称（电动车回收订单 7 状态流）
  getStatusName(status) {
    const map = {
      1: '待接单', 2: '待上门', 3: '待确认价格',
      4: '已成交', 5: '待打款', 6: '已完成', 7: '已取消'
    };
    return map[status] || '未知状态';
  },

  // 获取状态颜色（电动车回收订单 7 状态流）
  getStatusColor(status) {
    const map = {
      1: '#FF9800', 2: '#2196F3', 3: '#9C27B0',
      4: '#4CAF50', 5: '#2196F3', 6: '#1B5E20', 7: '#9E9E9E'
    };
    return map[status] || '#666666';
  },

  globalData: {
    storeId: null,
    userInfo: null,
    urlBase: "https://www.opspub.com/r2Api",
    idCardImgs: {}
  }
});
