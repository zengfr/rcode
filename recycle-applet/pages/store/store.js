Page({
  data: {
    storeList: [],
    searchKey: "",
    filterStoreList: []
  },

  onLoad(options) {
    this.getStoreList();
  },

  // 获取门店列表
  getStoreList() {
    const storeList = [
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