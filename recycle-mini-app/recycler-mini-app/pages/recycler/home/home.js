const app = getApp();

Page({
  data: {
    locationName: '定位...',
    wastePendingCount: 0,
    evStoreCount: 0,
    recyclerId: null,
    isLoading: true
  },

  onLoad() {
    const recyclerId = app.globalData.roleId || app.globalData.recyclerId;
    this.setData({ recyclerId });
    this.getLocation();
    this.loadData();
  },

  onShow() {
    if (typeof this.getTabBar === 'function' && this.getTabBar()) {
      this.getTabBar().setData({ selected: 0 });
    }
    this.loadData();
  },

  // 获取定位
  getLocation() {
    wx.getLocation({
      type: 'gcj02',
      success: (res) => {
        app.globalData.latitude = res.latitude;
        app.globalData.longitude = res.longitude;
        // 逆地理编码获取地�?
        app.request({
          url: 'https://apis.map.qq.com/ws/geocoder/v1/',
          data: {
            location: `${res.latitude},${res.longitude}`,
            key: 'YOUR_TENCENT_MAP_KEY'
          },
          success: (geoRes) => {
            if (geoRes.data.status === 0) {
              const addr = geoRes.data.result.formatted_addresses.recommend || geoRes.data.result.address;
              this.setData({ locationName: addr });
              app.globalData.locationName = addr;
            } else {
              this.setData({ locationName: `${res.latitude.toFixed(2)},${res.longitude.toFixed(2)}` });
            }
          },
          fail: () => {
            this.setData({ locationName: `定位成功${res.latitude.toFixed(2)},${res.longitude.toFixed(2)}，解析地址失败` });
          }
        });
      },
      fail: () => {
        this.setData({ locationName: '请授权定位' });
      }
    });
  },

  // 加载数据
  loadData() {
    const recyclerId = app.globalData.roleId || app.globalData.recyclerId;
    if (!recyclerId) {
      this.setData({ isLoading: false });
      return;
    }

    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';

    // 加载废品待接单数�?
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/wasteOrderList',
      data: { pageNum: 1, pageSize: 1 },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          this.setData({ wastePendingCount: res.data.data.total || 0 });
        }
      }
    });

    // 加载电动车门店数�?
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/storeList',
      data: { pageNum: 1, pageSize: 1 },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          this.setData({ evStoreCount: res.data.data.total || 0 });
        }
      },
      complete: () => {
        this.setData({ isLoading: false });
      }
    });
  },

  // 进入电动车回收门店列�?
  goToEvStoreList() {
    wx.navigateTo({
      url: '/pages/recycler/home/storeDetail?mode=list'
    });
  },

  // 进入废品回收订单列表
  goToWasteOrderList() {
    wx.navigateTo({
      url: '/pages/recycler/home/wasteOrderDetail?mode=list'
    });
  },

  // 停止下拉刷新
  onPullDownRefresh() {
    this.loadData();
    wx.stopPullDownRefresh();
  }
});
