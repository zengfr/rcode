const app = getApp()
Page({
  data: {
    userInfo: {},
    isRealName: false
  },

  onLoad(options) {
    this.loadMineData();
  },
  onShow() {
    // 从登录页返回后重新加载数据
    this.loadMineData();
  },
  loadMineData() {
    if(app.isLogin('1')){
        this.getUserInfo();
    }
  },

  // 获取用户信息
  getUserInfo() {
    const userInfo = wx.getStorageSync("userInfo");
    wx.request({
        url: app.globalData.urlBase + "/user/getWxUserById/"+userInfo.id,
        data: {},
        header: {"content-type": "application/json"},
        success: (res) =>  {
          let rtnData = res.data;
          const realName = rtnData.realName || rtnData.realAuthName || "";
          const idCardNo = rtnData.idCardNo || rtnData.idCard || "";
          this.setData({
            userInfo: rtnData,
            isRealName: (rtnData.isRealAuth && realName && idCardNo) ? "已认证" : "未认证"
          });
        }
    });
  },

  editUserInfo: function(){
    if(app.isLogin('1')){
      wx.navigateTo({
        url: 'psn/psn',
      });
    }
  },
  // 实名认证
  gotoRealNameAuth() {
    if (this.data.isRealName === "已认证") {
      wx.navigateTo({
        url: "/pages/common/realNameAuth/realNameAuth?mode=view"
      });
      return;
    }
    wx.navigateTo({
      url: "/pages/common/realNameAuth/realNameAuth"
    });
  },

  // 收款信息
  gotoPaymentInfo() {
    wx.showToast({
      title: "跳转收款信息页面",
      icon: "none"
    });
    // 实际项目中跳转收款信息编辑页面
  },

  // 我的发票
  gotoInvoiceList() {
    wx.navigateTo({
      url: "/pages/common/invoiceList/invoiceList"
    });
  },

  // 拨打客服电话
  callService() {
    wx.makePhoneCall({
      phoneNumber: "4001234567",
      fail: () => {
        wx.showToast({
          title: "拨打电话失败",
          icon: "none"
        });
      }
    });
  },

  // 在线客服
  openOnlineService() {
    wx.openCustomerServiceChat({
      extInfo: {
        url: "https://service.weixin.qq.com"
      },
      corpId: "", // 企业微信corpId（个人小程序无需填写）
      success: () => console.log("打开在线客服成功"),
      fail: () => {
        wx.showToast({
          title: "打开在线客服失败",
          icon: "none"
        });
      }
    });
  },

  // 关于我们
  gotoAboutUs() {
    wx.showToast({
      title: "跳转关于我们页面",
      icon: "none"
    });
  },

  // 隐私协议
  gotoPrivacy() {
    wx.showToast({
      title: "跳转隐私协议页面",
      icon: "none"
    });
  },

  // 门店申请
  gotoStoreApply() {
    wx.navigateTo({
      url: "/pages/mine/storeApply/storeApply"
    });
  },

  // 回收员申请
  gotoRecyclerApply() {
    if (!this.data.isRealName) {
      wx.showToast({
        title: "请先完成实名认证",
        icon: "none"
      });
      wx.navigateTo({
        url: "/pages/common/realNameAuth/realNameAuth"
      });
      return;
    }
    wx.navigateTo({
      url: "/pages/mine/recyclerApply/recyclerApply"
    });
  },

  // 退出登录
  logout() {
    wx.showModal({
      title: '提示',
      content: '确定要退出登录吗？',
      success: (res) => {
        if (res.confirm) {
          app.logout();
        }
      }
    });
  },

  onPullDownRefresh() {
    this.loadMineData();
    wx.stopPullDownRefresh();
  },
});