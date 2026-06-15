Component({
    data: {
      selected: 0,
      tabList: [] // 动态菜单
    },
    lifetimes: {
      attached() {
        // 从全局获取角色（登录时赋值）
        const role = getApp().globalData.role; 
        this.setTabList(role);
      }
    },
    methods: {
      // 根据角色设置菜单
      setTabList(role) {
        let tabList = [];
        if (role === '业务员') {
          tabList = [
            {pagePath: "pages/index/index",text: "首页",iconPath: "images/tab/home.png",selectedIconPath: "images/tab/home1.png"},
            {pagePath: "pages/mine/mine",text: "我的",iconPath: "images/tab/mine.png",selectedIconPath: "images/tab/mine1.png"}
          ];
        } else if(role === '回收员'){
          tabList = [
            {pagePath: "pages/index/index",text: "首页",iconPath: "images/tab/home.png",selectedIconPath: "images/tab/home1.png"},
            {pagePath: "pages/order/electricOrder/electricOrder",text: "我的订单",iconPath: "images/tab/order.png",selectedIconPath:"images/tab/order1.png"},
            {pagePath: "pages/mine/mine",text: "我的",iconPath: "images/tab/mine.png",selectedIconPath: "images/tab/mine1.png"}
          ];
        } else if(role === '清运员'){
            tabList = [
              {pagePath: "pages/mine/mine",text: "我的",iconPath: "images/tab/mine.png",selectedIconPath: "images/tab/mine1.png"}
            ];
        }else{
            tabList = [
                {pagePath: "pages/index/index",text: "首页",iconPath: "images/tab/home.png",selectedIconPath: "images/tab/home1.png"},
                {pagePath: "pages/store/store",text: "电动车门店",iconPath: "images/tab/store.png",selectedIconPath: "images/tab/store1.png"},
                {pagePath: "pages/order/electricOrder/electricOrder",text: "我的订单",iconPath: "images/tab/order.png",selectedIconPath:"images/tab/order1.png"},
                {pagePath: "pages/mine/mine",text: "我的",iconPath: "images/tab/mine.png",selectedIconPath: "images/tab/mine1.png"}
              ];
        }
        this.setData({ tabList });
      },
      // 切换tab
      switchTab(e) {
        const path = e.currentTarget.dataset.path;
        wx.switchTab({ url: path });
      }
    }
  });