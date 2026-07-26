const app = getApp();

Page({
  data: {
    currentTab: '清运中',
    tabs: ['清运中', '已清运'],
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
      this.getTabBar().setData({ selected: 1 });
    }
    this.loadTaskList();
  },

  switchTab(e) {
    const tab = e.currentTarget.dataset.tab;
    if (tab === this.data.currentTab) return;
    this.setData({ currentTab: tab, pageNum: 1, taskList: [] });
    this.loadTaskList();
  },

  loadTaskList() {
    const transportStaffId = app.globalData.roleId;
    if (!transportStaffId) return;

    const status = this.data.currentTab === '清运中'? 2 : 3;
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
          this.setData({
            taskList: list,
            hasMore: list.length >= 20,
            loading: false
          });
        }
      },
      complete: () => app.hideLoading()
    });
  },

  completeTask(e) {
    const taskId = e.currentTarget.dataset.id;
    wx.showModal({
      title: '确认完成',
      content: '确认该清运任务已完成?',
      success: (modalRes) => {
        if (modalRes.confirm) {
          const apiPrefix = app.getApiPrefix();
          app.loading();
          app.request({
            url: app.globalData.urlBase + apiPrefix + '/completeTask',
            data: {
              taskId: taskId,
              transportStaffId: app.globalData.roleId
            },
            method: 'POST',
            success: (res) => {
              if (res.data.code === 0) {
                app.successTip('清运完成');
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
  }
});
