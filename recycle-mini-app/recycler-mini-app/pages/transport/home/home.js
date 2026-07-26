const app = getApp();

Page({
  data: {
    currentTab: 'pending',  // pending / progress / completed
    taskList: [],
    loading: true,
    pageNum: 1,
    hasMore: true
  },

  onLoad() {
    this.loadTaskList();
  },

  onShow() {
    if (typeof this.getTabBar === 'function' && this.getTabBar()) {
      this.getTabBar().setData({ selected: 0 });
    }
    this.loadTaskList();
  },

  // Tab 状态映�?
  getStatusMap() {
    return { pending: 1, progress: 2, completed: 3 };
  },

  // Tab 切换
  switchTab(e) {
    const tab = e.currentTarget.dataset.tab;
    if (tab === this.data.currentTab) return;
    this.setData({ currentTab: tab, pageNum: 1, taskList: [] });
    this.loadTaskList();
  },

  // 获取测试兜底数据（按当前tab返回不同数据
  getTestTaskList() {
    const testData = {
      pending: [
        {
          id: 1001, status: 1,
          task_no: 'QY-20260624-001',
          store_name: 'test小牛电动车回收门店（城东店）',
          vehicle_count: 5, battery_count: 12,
          scheduled_time: '2026-06-25 09:00',
          create_time: '2026-06-24 08:30'
        },
        {
          id: 1002, status: 1,
          task_no: 'QY-20260624-002',
          store_name: 'test雅迪电动车回收门店（城南店）',
          vehicle_count: 3, battery_count: 8,
          scheduled_time: '2026-06-25 14:00',
          create_time: '2026-06-24 09:15'
        }
      ],
      progress: [
        {
          id: 2001, status: 2,
          task_no: 'QY-20260623-003',
          store_name: 'test爱玛电动车回收门店（城北店）',
          vehicle_count: 4, battery_count: 10,
          scheduled_time: '2026-06-24 10:00',
          create_time: '2026-06-23 16:00'
        }
      ],
      completed: [
        {
          id: 3001, status: 3,
          task_no: 'QY-20260622-004',
          store_name: 'test台铃电动车回收门店（城西店）',
          vehicle_count: 6, battery_count: 15,
          scheduled_time: '2026-06-23 08:00',
          create_time: '2026-06-22 14:00'
        },
        {
          id: 3002, status: 3,
          task_no: 'QY-20260621-005',
          store_name: 'test绿源电动车回收门店（城东店）',
          vehicle_count: 2, battery_count: 5,
          scheduled_time: '2026-06-22 11:00',
          create_time: '2026-06-21 09:30'
        }
      ]
    };
    return testData[this.data.currentTab] || [];
  },

  loadTaskList() {
    const transportStaffId = app.globalData.roleId;
    if (!transportStaffId) return;

    const statusMap = this.getStatusMap();
    const status = statusMap[this.data.currentTab];

    const apiPrefix = app.getApiPrefix();
    app.loading();
    app.request({
      url: app.globalData.urlBase + apiPrefix + '/transportTaskList',
      data: {
        transportStaffId: transportStaffId,
        status: status,
        pageNum: this.data.pageNum,
        pageSize: 20
      },
      method: 'GET',
      success: (res) => {
        if (res.data.code === 0) {
          const list = res.data.data.list || [];
          if (list.length > 0) {
            this.setData({
              taskList: list,
              hasMore: list.length >= 20,
              loading: false
            });
          } else {
            // 接口返回空数据，使用测试数据兜底
            this.setData({
              taskList: this.getTestTaskList(),
              hasMore: false,
              loading: false
            });
          }
        } else {
          // 接口返回错误，使用测试数据
          this.setData({
            taskList: this.getTestTaskList(),
            hasMore: false,
            loading: false
          });
        }
      },
      fail: () => {
        // 接口请求失败，使用测试数据兜
        this.setData({
          taskList: this.getTestTaskList(),
          hasMore: false,
          loading: false
        });
      },
      complete: () => app.hideLoading()
    });
  },

  acceptTask(e) {
    const taskId = e.currentTarget.dataset.id;
    wx.showModal({
      title: '确认接取',
      content: '确认接取该清运任务？',
      success: (modalRes) => {
        if (modalRes.confirm) {
          const apiPrefix = app.getApiPrefix();
          app.loading();
          app.request({
            url: app.globalData.urlBase + apiPrefix + '/acceptTask',
            data: {
              taskId: taskId,
              transportStaffId: app.globalData.roleId
            },
            method: 'POST',
            success: (res) => {
              if (res.data.code === 0) {
                app.successTip('接取成功');
                this.setData({ pageNum: 1, taskList: [] });
                this.loadTaskList();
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

  loadMore() {
    if (!this.data.hasMore) return;
    this.setData({ pageNum: this.data.pageNum + 1 });
    this.loadTaskList();
  },

  onPullDownRefresh() {
    this.setData({ pageNum: 1, taskList: [] });
    this.loadTaskList();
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
