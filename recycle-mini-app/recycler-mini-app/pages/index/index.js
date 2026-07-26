const app = getApp();

Page({
  data: {
    code: '',
    roleType: '',
    roleIndex: -1,
    loading: false,
    roleList: [
      { label: '回收员', value: 'recycler' },
      { label: '业务员', value: 'salesman' },
      { label: '清运人员', value: 'transport' }
    ]
  },

  onLoad() {
    // 检测是否已有登录缓�?
    const userRole = wx.getStorageSync('userRole');
    if (userRole && userRole.roleType && userRole.roleId) {
      app.globalData.roleType = userRole.roleType;
      app.globalData.roleId = userRole.roleId;
      app.globalData.userId = userRole.userId;
      app.globalData.roleInfo = userRole.roleInfo;
      this.navigateToRole(userRole.roleType);
    }
  },

  onShow() {
    // 从其他页面返回时，重置登录状态（确保退出后重新登录时状态干净�?
    const userRole = wx.getStorageSync('userRole');
    if (!userRole || !userRole.roleId) {
      // 未登录状态：清空残留数据
      this.setData({ roleType: '', roleIndex: -1, code: '', loading: false });
    }
  },

  // 角色选择�?
  onRoleChange(e) {
    const index = parseInt(e.detail.value);
    this.setData({
      roleIndex: index,
      roleType: this.data.roleList[index].value
    });
  },

  // 微信登录（实时获�?code，避�?code 被重复使用）
  doLogin() {
    const { roleType } = this.data;

    if (!roleType) {
      return app.errorTip('请选择角色');
    }

    // 防止重复点击
    if (this.data.loading) return;

    this.setData({ loading: true });
    app.loading();

    // 第一步：实时获取微信 code（每次登录都获取全新 code，杜�?code 重复使用�?
    wx.login({
      success: (loginRes) => {
        const code = loginRes.code;
        if (!code) {
          this.setData({ loading: false });
          app.hideLoading();
          return app.errorTip('登录凭证获取失败，请重试');
        }

        // 第二步：获取用户信息（encryptedData + iv�?
        wx.getUserProfile({
          desc: '登录授权',
          success: (profileRes) => {
            // 第三步：调用回收员端登录接口
            app.request({
              url: app.globalData.urlBase + '/recyclerApp/login',
              data: {
                code: code,
                encryptedData: profileRes.encryptedData,
                iv: profileRes.iv,
                avatarUrl: profileRes.userInfo.avatarUrl,
                nickName: profileRes.userInfo.nickName,
                roleType: roleType
              },
              success: (res) => {
                app.hideLoading();
                if (res.data.code === 0) {
                  const data = res.data.data;
                  // 检查是否需要申请角�?
                  if (data.needApply || !data.roleId) {
                    const roleNameMap = { recycler: '回收员', salesman: '业务员', transport: '清运人员' };
                    app.errorTip('您还不是' + roleNameMap[roleType] + '，请先申请');
                    this.setData({ loading: false });
                    return;
                  }

                  // 保存角色信息到全局和缓�?
                  app.saveRoleInfo(roleType, {
                    id: data.roleId,
                    userId: data.userId,
                    realName: data.realName,
                    phone: data.phone,
                    status: data.status,
                    isOnline: data.isOnline
                  });

                  // 保存 userInfo（与用户�?门店端一致）
                  wx.setStorageSync('userInfo', data.userInfo);
                  app.globalData.userInfo = data.userInfo;

                  app.successTip('登录成功');
                  setTimeout(() => {
                    this.navigateToRole(roleType);
                  }, 500);
                } else {
                  this.setData({ loading: false });
                  app.errorTip(res.data.msg || '登录失败');
                }
              },
              fail: () => {
                this.setData({ loading: false });
                app.hideLoading();
                app.errorTip('网络请求失败');
              }
            });
          },
          fail: (err) => {
            this.setData({ loading: false });
            app.hideLoading();
            console.error(err.errMsg);
          }
        });
      },
      fail: () => {
        this.setData({ loading: false });
        app.hideLoading();
        app.errorTip('微信登录失败，请重试');
      }
    });
  },

  // 跳转对应角色首页
  navigateToRole(roleType) {
    this.setData({ loading: false });
    const routeMap = {
      recycler: '/pages/recycler/home/home',
      salesman: '/pages/salesman/home/home',
      transport: '/pages/transport/home/home'
    };
    const url = routeMap[roleType] || '/pages/recycler/home/home';
    if (roleType === 'recycler') {
      wx.switchTab({ url });
    } else {
      wx.reLaunch({ url });
    }
  },

  // 清空缓存重新登录
  clearAndRetry() {
    wx.removeStorageSync('userRole');
    wx.removeStorageSync('userInfo');
    wx.removeStorageSync('token');
    wx.removeStorageSync('recyclerInfo');
    this.setData({ roleType: '', roleIndex: -1, code: '', loading: false });
  }
});
