const app = getApp();

Component({
  data: {
    selected: 0,
    list: []
  },

  lifetimes: {
    attached() {
      this.updateTabList();
    }
  },

  pageLifetimes: {
    show() {
      this.updateTabList();
      // 自动根据当前页面路径设置选中状态
      this.syncSelected();
    }
  },

  methods: {
    updateTabList() {
      const roleType = app.globalData.roleType || 'recycler';
      let tabList = [];

      if (roleType === 'salesman') {
        tabList = [
          {
            pagePath: '/pages/salesman/home/home',
            text: '首页',
            iconPath: '/images/tab/home.png',
            selectedIconPath: '/images/tab/home1.png'
          },
          {
            pagePath: '/pages/salesman/mine/mine',
            text: '我的',
            iconPath: '/images/tab/mine.png',
            selectedIconPath: '/images/tab/mine1.png'
          }
        ];
      } else if (roleType === 'transport') {
        tabList = [
          {
            pagePath: '/pages/transport/home/home',
            text: '首页',
            iconPath: '/images/tab/home.png',
            selectedIconPath: '/images/tab/home1.png'
          },
          {
            pagePath: '/pages/transport/order/order',
            text: '订单',
            iconPath: '/images/tab/order.png',
            selectedIconPath: '/images/tab/order1.png'
          },
          {
            pagePath: '/pages/transport/mine/mine',
            text: '我的',
            iconPath: '/images/tab/mine.png',
            selectedIconPath: '/images/tab/mine1.png'
          }
        ];
      } else {
        // recycler (default)
        tabList = [
          {
            pagePath: '/pages/recycler/home/home',
            text: '首页',
            iconPath: '/images/tab/home.png',
            selectedIconPath: '/images/tab/home1.png'
          },
          {
            pagePath: '/pages/recycler/order/orderList',
            text: '订单',
            iconPath: '/images/tab/order.png',
            selectedIconPath: '/images/tab/order1.png'
          },
          {
            pagePath: '/pages/recycler/mine/mine',
            text: '我的',
            iconPath: '/images/tab/mine.png',
            selectedIconPath: '/images/tab/mine1.png'
          }
        ];
      }

      this.setData({ list: tabList });
    },

    // 根据当前页面路由自动匹配选中 tab
    syncSelected() {
      const pages = getCurrentPages();
      if (pages.length === 0) return;
      const currentRoute = '/' + pages[pages.length - 1].route;
      const index = this.data.list.findIndex(item => item.pagePath === currentRoute);
      if (index >= 0 && index !== this.data.selected) {
        this.setData({ selected: index });
      }
    },

    // 外部调用：手动设置选中 tab（兼容 getTabBar 调用方式）
    setSelected(index) {
      this.setData({ selected: index });
    },

    switchTab(e) {
      const index = e.currentTarget.dataset.index;
      const item = this.data.list[index];
      const url = item.pagePath;
      // 使用 reLaunch 支持非 tabBar 页面（业务员/清运人员页面不在 app.json tabBar 中）
      wx.reLaunch({ url });
    }
  }
});
