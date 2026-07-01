// pages/login/login.js
const app = getApp()
Page({

  /**
   * 页面的初始数据
   */
  data: {
    code:'',
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    // 不再预获取 code，改为每次登录时实时获取
  },
  
  //获取微信用户信息（实时获取 code，避免 code 重复使用）
  getUserInfo: function(e) {
    app.loading();

    // 第一步：实时获取微信 code
    wx.login({
      success: (loginRes) => {
        const code = loginRes.code;
        if (!code) {
          wx.hideLoading();
          wx.showToast({ title: '登录凭证获取失败，请重试', icon: 'none' });
          return;
        }

        // 第二步：获取用户信息
        wx.getUserProfile({
          desc: '登录授权', // 声明获取用户个人信息后的用途，后续会展示在弹窗中，请谨慎填写
          success: (res) => {
            wx.request({
              url:  app.globalData.urlBase+"/user/login",
              data: {
                "code": code,
                "encryptedData": res.encryptedData,
                "iv": res.iv,
                "avatarUrl": res.userInfo.avatarUrl,
                "nickName": res.userInfo.nickName,
              },
              success: (res3) =>  {
                console.log('登录接口返回:', JSON.stringify(res3.data));
                var result = res3.data;
                // 校验后端返回值
                if (result.code !== 0) {
                  wx.hideLoading();
                  wx.showToast({ title: result.msg || '登录失败', icon: 'none' });
                  console.error('登录失败, code:', result.code, 'msg:', result.msg);
                  return;
                }
                if (!result.data) {
                  wx.hideLoading();
                  wx.showToast({ title: '登录数据异常', icon: 'none' });
                  console.error('登录返回data为空:', JSON.stringify(res3));
                  return;
                }
                app.globalData.userInfo = result.data;
                wx.setStorageSync('userInfo', result.data);
                wx.hideLoading();
                wx.navigateBack({
                  delta: 1
                })
              },
              fail: function(err) {
                wx.hideLoading();
                console.error('登录请求失败:', err);
                wx.showToast({ title: '网络异常，请重试', icon: 'none' });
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
        wx.showToast({ title: '微信登录失败，请重试', icon: 'none' });
      }
    });
  },
  /**
   * 生命周期函数--监听页面初次渲染完成
   */
  onReady() {

  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow() {

  },

  /**
   * 生命周期函数--监听页面隐藏
   */
  onHide() {

  },

  /**
   * 生命周期函数--监听页面卸载
   */
  onUnload() {

  },

  /**
   * 页面相关事件处理函数--监听用户下拉动作
   */
  onPullDownRefresh() {

  },

  /**
   * 页面上拉触底事件的处理函数
   */
  onReachBottom() {

  },

  /**
   * 用户点击右上角分享
   */
  onShareAppMessage() {

  }
})