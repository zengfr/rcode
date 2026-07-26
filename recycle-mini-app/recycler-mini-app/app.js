App({
  onLaunch() {
    // 恢复角色信息
    const userRole = wx.getStorageSync('userRole');
    if (userRole) {
      this.globalData.roleType = userRole.roleType;
      this.globalData.roleId = userRole.roleId;
      this.globalData.userId = userRole.userId;
      this.globalData.roleInfo = userRole.roleInfo;
      this.globalData.recyclerId = userRole.roleId;
    }
    // 恢复用户信息（与用户端/门店端一致）
    const userInfo = wx.getStorageSync('userInfo');
    if (userInfo) {
      this.globalData.userInfo = userInfo;
    }
    // 兼容旧缓存
    if (!this.globalData.roleId) {
      const recyclerInfo = wx.getStorageSync('recyclerInfo');
      if (recyclerInfo) {
        this.globalData.recyclerId = recyclerInfo.id;
        this.globalData.userId = recyclerInfo.userId;
        this.globalData.roleId = recyclerInfo.id;
        this.globalData.roleType = 'recycler';
        this.globalData.roleInfo = recyclerInfo;
      }
    }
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

  // 判断是否登录（基于 userInfo + userRole）
  isLogin() {
    const userInfo = wx.getStorageSync('userInfo');
    const userRole = wx.getStorageSync('userRole');
    return !!(userInfo && userRole && userRole.roleId);
  },

  // 根据角色返回 API 前缀
  getApiPrefix() {
    const roleType = this.globalData.roleType || 'recycler';
    const map = {
      recycler: '/recyclerApp',
      salesman: '/salesmanApp',
      transport: '/transportApp'
    };
    return map[roleType] || '/recyclerApp';
  },

  // 保存角色信息
  saveRoleInfo(roleType, roleInfo) {
    this.globalData.roleType = roleType;
    this.globalData.roleId = roleInfo.id;
    this.globalData.userId = roleInfo.userId;
    this.globalData.roleInfo = roleInfo;
    this.globalData.recyclerId = roleInfo.id;
    wx.setStorageSync('userRole', {
      roleType: roleType,
      roleId: roleInfo.id,
      userId: roleInfo.userId,
      roleInfo: roleInfo
    });
  },

  // 切换角色（清除缓存回首页）
  switchRole() {
    wx.removeStorageSync('userRole');
    wx.removeStorageSync('recyclerInfo');
    wx.removeStorageSync('userInfo');
    wx.removeStorageSync('token');
    this.globalData.roleType = null;
    this.globalData.roleId = null;
    this.globalData.userId = null;
    this.globalData.roleInfo = null;
    this.globalData.recyclerId = null;
    this.globalData.userInfo = null;
    wx.reLaunch({ url: '/pages/index/index' });
  },

  // 提示方法
  successTip(text) {
    wx.showToast({ title: text, icon: 'success', duration: 2000 });
  },
  errorTip(text) {
    wx.showToast({ title: text, icon: 'error', duration: 2000 });
  },
  loading() {
    wx.showLoading({ title: '加载中', mask: true });
  },
  hideLoading() {
    wx.hideLoading();
  },

  // 拨打电话
  phoneCalls(phoneNumber) {
    if (phoneNumber) {
      wx.makePhoneCall({
        phoneNumber: phoneNumber,
        fail: () => {
          wx.showToast({ title: '拨打电话失败', icon: 'none' });
        }
      });
    } else {
      wx.showToast({ title: '未填写联系电话', icon: 'none' });
    }
  },

  // 获取废品订单状态名称
  getWasteStatusName(status) {
    const map = { 1: '待接单', 2: '待上门', 3: '已完成', 4: '已取消' };
    return map[status] || '未知状态';
  },

  // 获取废品订单状态颜色
  getWasteStatusColor(status) {
    const map = { 1: '#FF9800', 2: '#2196F3', 3: '#1B5E20', 4: '#9E9E9E' };
    return map[status] || '#666666';
  },

  // 获取车辆订单状态名称
  getVehicleStatusName(status) {
    const map = {
      1: '待接单', 2: '待上门', 3: '待确认价格',
      4: '已成交', 5: '待打款', 6: '已完成', 7: '已取消'
    };
    return map[status] || '未知状态';
  },

  // 获取车辆订单状态颜色
  getVehicleStatusColor(status) {
    const map = {
      1: '#FF9800', 2: '#2196F3', 3: '#9C27B0',
      4: '#4CAF50', 5: '#2196F3', 6: '#1B5E20', 7: '#9E9E9E'
    };
    return map[status] || '#666666';
  },

  // 计算两点之间的距离
  calcDistance(lat1, lng1, lat2, lng2) {
    const R = 6371;
    const dLat = (lat2 - lat1) * Math.PI / 180;
    const dLng = (lng2 - lng1) * Math.PI / 180;
    const a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
              Math.cos(lat1 * Math.PI / 180) * Math.cos(lat2 * Math.PI / 180) *
              Math.sin(dLng / 2) * Math.sin(dLng / 2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return (R * c).toFixed(1);
  },

  globalData: {
    roleType: null,
    roleId: null,
    roleInfo: null,
    recyclerId: null,
    userId: null,
    userInfo: null,
    urlBase: 'https://www.opspub.com/r2Api',
    latitude: null,
    longitude: null,
    locationName: ''
  }
});
