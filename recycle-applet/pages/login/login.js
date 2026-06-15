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
    wx.login({
      success: res => {
        this.setData({code:res.code})
      }
    });
  },
  
  //获取微信用户信息
  getUserInfo: function(e) {
    app.loading();
    // 推荐使用wx.getUserProfile获取用户信息，开发者每次通过该接口获取用户个人信息均需用户确认，
    // 开发者妥善保管用户快速填写的头像昵称，避免重复弹窗
    console.log(app.globalData.urlBase);
    wx.getUserProfile({
      desc: '登录授权', // 声明获取用户个人信息后的用途，后续会展示在弹窗中，请谨慎填写
      success: (res) => {
        wx.request({
          url:  app.globalData.urlBase+"/user/login",
          data: {
            "code": this.data.code,
            "encryptedData": res.encryptedData,
            "iv": res.iv,
            "avatarUrl": res.userInfo.avatarUrl,
            "nickName": res.userInfo.nickName,
          },
          success: (res3) =>  {
            wx.setStorageSync('userInfo', res3.data.data);
            wx.hideLoading();
            wx.navigateBack({
              delta: 1
            })
          },
          fail: function(err) {
            console.error('Request failed:', err);
          }
        });
      },
      fail: (err) => {
        console.error(err.errMsg); 
        }
    })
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