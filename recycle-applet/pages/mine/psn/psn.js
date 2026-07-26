// pages/mine/psn/psn.js
const app = getApp();
Page({

  /**
   * 页面的初始数据
   */
  data: {
    phoneNum:"",
    nickName:"",
    avatarUrl:"",
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    var userInfo = wx.getStorageSync('userInfo');
    this.setData({
      nickName: userInfo.nickname,
      avatarUrl: userInfo.avatar,
    });
  },
  bindNickName: function(v) {
    this.data.nickName = v.detail.value;
  },
  bindPhoneNum: function(v) {
    this.data.phoneNum = v.detail.value;
  },
  
  onChooseAvatar(e) {
    var detail = e.detail.avatarUrl ;
    var that = this.data;
    app.uploadFile({
      url: app.globalData.urlBase+"/upload/avatar",
      filePath: detail,
      name: 'file',
      formData: {"openId": that.userInfo.openid},
      success: res => {
        let rtn = JSON.parse(res.data);
        this.setData({
          avatarUrl:rtn.data,
        })
      }
    })
  },

  //获取手机�?
  getPhoneNumber(e) {
    app.request({
      url: app.globalData.urlBase+"/user/getPhoneNumber",
      data: {"code":  e.detail.code},
      success: (res3) =>  {
        var rtnData = res3.data;
        if(rtnData.code ==0){
          this.setData({
            phoneNum: rtnData.data.phone_info.phoneNumber
          });
        }else{
          app.errorTip(rtnData.msg);
        }
    }
    });
  },
  //提交
  submitBtn: function(){
    var that = this.data;
    if(!that.nickName){app.errorTip("请输入昵称");return;}
    if(!that.phoneNum){app.errorTip("请获取手机号");return;}
    var params = {
      "id": that.userInfo.id,
      "openid": that.userInfo.openid,
      "nickname":that.nickName,
      "avatar":that.avatarUrl,
      "phone": that.phoneNum
    };
    app.loading();
    app.request({
      url: app.globalData.urlBase + "/user/updateWxUser",
      data: params,
      method: 'POST',
      header: { "Content-Type": "application/json;charset=UTF-8"},
      success: res => {
        var rtnData = res.data;
        if (rtnData.code ==0) {
          wx.hideLoading();
          app.successTip("操作成功");
          setTimeout(function() {
            wx.navigateBack({delta: 1});
          }, 1500);
        } else {
          app.errorTip("操作失败");
        }
      },
      fail: fail => {
        app.errorTip("提交失败");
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
    let userInfo = wx.getStorageSync('userInfo');
    this.setData({
      userInfo: userInfo,
      phoneNum: userInfo.phoneNum,
      nickName: userInfo.nickName
    });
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
   * 页面上拉触底事件的处理函�?
   */
  onReachBottom() {

  },

  /**
   * 用户点击右上角分�?
   */
  onShareAppMessage() {

  }
})