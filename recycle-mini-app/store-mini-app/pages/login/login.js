// pages/login/login.js
const app = getApp()

Page({
  data: {
    code: '',
  },

  onLoad(options) {
    // 不再预获�?code，改为每次登录时实时获取
  },

  onShow() {
    // 从其他页面返回时重置状�?
    const userInfo = wx.getStorageSync('userInfo');
    if (!userInfo) {
      this.setData({ code: '' });
    }
  },

  // 获取微信用户信息（实时获�?code，避�?code 重复使用�?
  getUserInfo: function (e) {
    app.loading();

    // 第一步：实时获取微信 code
    wx.login({
      success: (loginRes) => {
        const code = loginRes.code;
        if (!code) {
          wx.hideLoading();
          return app.errorTip('登录凭证获取失败，请重试');
        }

        // 第二步：获取用户信息
        wx.getUserProfile({
          desc: '登录授权',
          success: (res) => {
            app.request({
              url: app.globalData.urlBase + "/storeApp/login",
              data: {
                "code": code,
                "encryptedData": res.encryptedData,
                "iv": res.iv,
                "avatarUrl": res.userInfo.avatarUrl,
                "nickName": res.userInfo.nickName,
              },
              success: (res3) => {
                wx.hideLoading();
                if (res3.data.code === 0) {
                  const data = res3.data.data;
                  // 保存用户信息（与用户端一致，�?userInfo�?
                  wx.setStorageSync('userInfo', data.userInfo);
                  // 保存门店信息
                  if (data.storeId) {
                    wx.setStorageSync('storeId', data.storeId);
                    app.globalData.storeId = data.storeId;
                  }
                  app.globalData.userInfo = data.userInfo;
                  app.successTip('登录成功');
                  setTimeout(() => {
                    const pages = getCurrentPages();
                    if (pages.length > 1) {
                      // 从其他页面跳转来登录，返回上一页继续操�?
                      wx.navigateBack();
                    } else {
                      // 直接进入登录页，登录后进入首�?
                      wx.switchTab({ url: '/pages/order/orderList' });
                    }
                  }, 500);
                } else {
                  app.errorTip(res3.data.msg || '登录失败');
                }
              },
              fail: function (err) {
                wx.hideLoading();
                console.error('Request failed:', err);
                app.errorTip('网络请求失败');
              }
            });
          },
          fail: (err) => {
            wx.hideLoading();
            console.error(err.errMsg);
          }
        })
      },
      fail: () => {
        wx.hideLoading();
        app.errorTip('微信登录失败，请重试');
      }
    });
  },
})
