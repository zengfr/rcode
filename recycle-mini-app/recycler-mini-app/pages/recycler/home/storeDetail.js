const app = getApp();

Page({
  data: {
    mode: 'detail',
    storeId: null,
    store: {},
    vehicles: [],
    checkedIds: [],
    selectAll: false,
    totalVehicles: 0,
    totalBatteries: 0,
    loading: true
  },

  onLoad(options) {
    if (options.mode === 'list') {
      this.setData({ mode: 'list' });
      this.loadStoreList();
    } else if (options.storeId) {
      this.setData({ storeId: options.storeId, mode: 'detail' });
      this.loadStoreDetail(options.storeId);
    }
  },

  loadStoreList() {
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/storeList',
      data: { pageNum: 1, pageSize: 50 },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const list = res.data.data.list || [];
          const lat = app.globalData.latitude;
          const lng = app.globalData.longitude;
          list.forEach(item => {
            if (lat && lng && item.latitude && item.longitude) {
              item.distance = app.calcDistance(lat, lng, item.latitude, item.longitude);
            }
          });
          this.setData({ storeList: list });
        }
      },
      complete: () => app.hideLoading()
    });
  },

  loadStoreDetail(storeId) {
    app.loading();
    const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/storeDetail/' + storeId,
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const data = res.data.data;
          const vehicles = data.vehicles || [];
          vehicles.forEach(v => {
            v._statusName = app.getVehicleStatusName(v.status);
            v._statusColor = app.getVehicleStatusColor(v.status);
          });
          this.setData({
            store: {
              storeName: data.storeName,
              brandName: data.brandName,
              address: data.address,
              businessHours: data.businessHours,
              contactPhone: data.contactPhone,
              isSelfOperated: data.isSelfOperated,
              latitude: data.latitude,
              longitude: data.longitude,
              status: data.status
            },
            vehicles: vehicles,
            loading: false
          });
          this.calcTotal();
        }
      },
      complete: () => app.hideLoading()
    });
  },

  goToStoreDetail(e) {
    const storeId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: '/pages/recycler/home/storeDetail?storeId=' + storeId
    });
  },

  toggleCheck(e) {
    const id = e.currentTarget.dataset.id;
    let checkedIds = this.data.checkedIds;
    const idx = checkedIds.indexOf(id);
    if (idx > -1) {
      checkedIds.splice(idx, 1);
    } else {
      checkedIds.push(id);
    }
    this.setData({ checkedIds });
    this.calcTotal();
  },

  toggleSelectAll() {
    const selectAll = !this.data.selectAll;
    let checkedIds = [];
    if (selectAll) {
      checkedIds = this.data.vehicles.map(v => v.id);
    }
    this.setData({ selectAll, checkedIds });
    this.calcTotal();
  },

  calcTotal() {
    const { vehicles, checkedIds } = this.data;
    let totalVehicles = checkedIds.length;
    let totalBatteries = 0;
    vehicles.forEach(v => {
      if (checkedIds.indexOf(v.id) > -1) {
        totalBatteries += v.batteryCount || 0;
      }
    });
    this.setData({ totalVehicles, totalBatteries });
  },

  confirmRecovery() {
    if (this.data.checkedIds.length === 0) {
      app.errorTip('请选择要确认回收的车辆');
      return;
    }
    const { store, checkedIds } = this.data;
    wx.showModal({
      title: '确认回收',
      content: `确认已回�?${checkedIds.length} 辆车？`,
      success: (modalRes) => {
        if (modalRes.confirm) {
          app.loading();
          const apiPrefix = app.getApiPrefix ? app.getApiPrefix() : '/recyclerApp';
          app.request({
            url: app.globalData.urlBase + apiPrefix + '/confirmRecovery',
            data: {
              vehicleIds: checkedIds,
              storeId: this.data.storeId,
              isSelfOperated: store.isSelfOperated
            },
            method: 'POST',
            success: (res) => {
              if (res.data.code === 0) {
                app.successTip(res.data.msg || '确认成功');
                setTimeout(() => wx.navigateBack(), 1500);
              } else {
                app.errorTip(res.data.msg);
              }
            },
            complete: () => app.hideLoading()
          });
        }
      }
    });
  },

  callPhone() {
    app.phoneCalls(this.data.store.contactPhone);
  },

  openNavigation() {
    const { store } = this.data;
    if (store.latitude && store.longitude) {
      wx.openLocation({
        latitude: Number(store.latitude),
        longitude: Number(store.longitude),
        name: store.storeName,
        address: store.address,
        scale: 15
      });
    } else {
      app.errorTip('暂无门店位置信息');
    }
  }
});
