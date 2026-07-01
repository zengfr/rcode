Page({
  data: {
    storeList: [],
    searchKey: "",
    filterStoreList: []
  },

  onLoad(options) {
    this.getStoreList();
  },

  // 模拟数据（仅接口失败时兜底使用）
  mockStoreData() {
    return [
      {
        id: 1,
        name: "小牛电动车回收门店（城东店）",
        status: "营业中",
        businessTime: "08:00-20:00",
        distance: "1.2",
        address: "XX市XX区城东街道XX路100号",
        phone: "13800138000",
        latitude: 30.5928,
        longitude: 114.3055
      },
      {
        id: 2,
        name: "雅迪电动车回收门店（城西店）",
        status: "休息中",
        businessTime: "08:00-20:00",
        distance: "2.5",
        address: "XX市XX区城西街道XX路200号",
        phone: "13900139000",
        latitude: 30.5828,
        longitude: 114.2955
      },
      {
        id: 3,
        name: "爱玛电动车回收门店（城南店）",
        status: "营业中",
        businessTime: "08:00-21:00",
        distance: "3.1",
        address: "XX市XX区城南街道XX路300号",
        phone: "13700137000",
        latitude: 30.5728,
        longitude: 114.3155
      }
    ];
  },

  // 获取门店列表（优先走接口，失败时兜底使用模拟数据）
  getStoreList() {
    const app = getApp();
    wx.request({
      url: app.globalData.urlBase + "/store/list",
      method: "GET",
      data: { status: "已通过" },
      header: { "content-type": "application/json" },
      success: (res) => {
        if (res.data && res.data.code === 0 && res.data.data) {
          const apiData = res.data.data.map(item => ({
            id: item.id,
            name: item.storeName,
            status: item.status === "已通过" ? "营业中" : item.status,
            businessTime: item.businessHours || "",
            distance: app.getDistance(item.latitude, item.longitude),
            address: item.address || "",
            phone: item.contactPhone || "",
            latitude: item.latitude,
            longitude: item.longitude
          }));
          this.setData({
            storeList: apiData,
            filterStoreList: apiData
          });
        } else {
          // 接口返回异常，使用模拟数据兜底
          this.useMockData();
        }
      },
      fail: () => {
        // 接口请求失败，使用模拟数据兜底
        this.useMockData();
      }
    });
  },

  // 兜底：使用模拟数据
  useMockData() {
    const storeList = this.mockStoreData();
    this.setData({
      storeList,
      filterStoreList: storeList
    });
  },

  // 搜索门店
  searchStore(e) {
    const key = e.detail.value.trim();
    this.setData({
      searchKey: key
    });

    // 过滤门店
    const filterList = this.data.storeList.filter(store => {
      return store.name.toLowerCase().includes(key.toLowerCase());
    });
    this.setData({
      filterStoreList: filterList
    });
  },

  // 门店导航
  gotoNavigation(e) {
    const store = e.currentTarget.dataset.store;
    wx.openLocation({
      latitude: parseFloat(store.latitude),
      longitude: parseFloat(store.longitude),
      name: store.name,
      address: store.address,
      scale: 18
    });
  },

  // 拨打电话
  makePhoneCall(e) {
    const phone = e.currentTarget.dataset.phone;
    wx.makePhoneCall({
      phoneNumber: phone,
      fail: () => {
        wx.showToast({
          title: "拨打电话失败",
          icon: "none"
        });
      }
    });
  },

  // 立即下单（缓存门店信息）
  gotoOrder(e) {
    const store = e.currentTarget.dataset.store;
    wx.setStorageSync("selectedStore", store);
    wx.setStorageSync("orderType", "electric");
    this.checkRealName();
  },

  // 校验实名
  checkRealName() {
    const isRealName = wx.getStorageSync("isRealName") || false;
    if (!isRealName) {
      wx.navigateTo({
        url: "/pages/common/realNameAuth/realNameAuth"
      });
      return;
    }
    wx.navigateTo({
      url: "/pages/orderForm/electricForm/electricForm"
    });
  },
});