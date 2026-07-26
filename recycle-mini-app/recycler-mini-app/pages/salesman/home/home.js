const app = getApp();

Page({
  data: {
    currentTab: '待审核',
    tabs: ['待审核', '已通过', '已拒单'],
    storeList: [],
    loading: true,
    pageNum: 1,
    hasMore: true
  },

  onLoad() {
    this.loadStoreList();
  },

  onShow() {
    if (typeof this.getTabBar === 'function' && this.getTabBar()) {
      this.getTabBar().setData({ selected: 0 });
    }
    this.loadStoreList();
  },

  switchTab(e) {
    const tab = e.currentTarget.dataset.tab;
    if (tab === this.data.currentTab) return;
    this.setData({ currentTab: tab, pageNum: 1, storeList: [] });
    this.loadStoreList();
  },

  loadStoreList() {
    const apiPrefix = app.getApiPrefix();
    app.loading();
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/storeReviewList',
      data: {
        applyStatus: this.data.currentTab,
        pageNum: this.data.pageNum,
        pageSize: 20
      },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const list = res.data.data.list || [];
          this.setData({
            storeList: list,
            hasMore: list.length >= 20,
            loading: false
          });
        }
      },
      complete: () => app.hideLoading()
    });
  },

  loadMore() {
    if (!this.data.hasMore) return;
    this.setData({ pageNum: this.data.pageNum + 1 });
    this.loadStoreList();
  },

  onPullDownRefresh() {
    this.setData({ pageNum: 1, storeList: [] });
    this.loadStoreList();
    wx.stopPullDownRefresh();
  },

  onReachBottom() {
    this.loadMore();
  },

  // 获取定位
  getLocation() {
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
  }
});
