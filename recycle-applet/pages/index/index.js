const app = getApp()
Page({
  data: {
    bannerList: [],
    menuList: []
  },
  onLoad(options) {
    // 初始化数据
    // app.getSetting();
    if(app.isLogin('1')){
        this.getHomeConfig();
      }
  },
  getHomeConfig: function() {
    wx.request({
        url: app.globalData.urlBase + "/home/config",
        data: {},
        header: {"content-type": "application/json"},
        success: (res) =>  {
          let rtnData = res.data.data;
          this.setData({
            bannerList: rtnData.imgList,
            menuList: rtnData.configList
          });
        }
    });
  },
  
  // 跳转功能菜单
  gotoMenu(e) {
    let dataId = e.currentTarget.dataset.id;
    let formPath = "";
    this.data.menuList.forEach(item => {
      if(item.id == dataId){
        formPath = item.pageUrl;
      }
    });
    //校验实名认证
    if(app.checkRealName){
      wx.navigateTo({
        url: formPath
      });
    }
  },
});