const app = getApp()
Page({
  data: {
    bannerList: [],
    menuList: [],
    locationName: '定位�?..'
  },
  onLoad(options) {
    // 初始化数�?
    this.getLocation();
    this.loadHomeData();
  },
  onShow() {
    // 从登录页返回后重新加载数�?
    this.loadHomeData();
  },

  // 获取定位
  getLocation() {
    let that = this;
    wx.getLocation({
      type: 'gcj02',
      success: (res) => {
        app.globalData.latitude = res.latitude;
        app.globalData.longitude = res.longitude;
        app.request({
          url: 'https://apis.map.qq.com/ws/geocoder/v1/',
          data: {
            location: `${res.latitude},${res.longitude}`,
            key: 'YOUR_TENCENT_MAP_KEY'
          },
          success: (geoRes) => {
            if (geoRes.data.status === 0) {
              const addr = geoRes.data.result.formatted_addresses.recommend || geoRes.data.result.address;
              that.setData({ locationName: addr });
              app.globalData.locationName = addr;
            } else {
              that.setData({ locationName: `${res.latitude.toFixed(2)},${res.longitude.toFixed(2)}` });
            }
          },
          fail: () => {
            that.setData({ locationName: `定位成功${res.latitude.toFixed(2)},${res.longitude.toFixed(2)}，解析地址失败` });
          }
        });
      },
      fail: () => {
        that.setData({ locationName: '请授权定位' });
      }
    });
  },
  loadHomeData() {
    if (app.isLogin('1')) {
      this.getHomeConfig();
    }
  },
  getHomeConfig: function() {
    app.request({
        url: app.globalData.urlBase + "/home/config",
        data: {},
        header: {"content-type": "application/json"},
        success: (res) =>  {
          console.log(res);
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