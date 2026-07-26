Page({
  data: {
    orderCategoryList: [
      {
        type: "vehicle",
        name: "电动车订单",
        desc: "电动车、电池回收订单",
        icon: "/images/menu/electric.png",
        path: "/pages/order/electricOrder/electricOrder"
      },
      {
        type: "other",
        name: "其他品类订单",
        desc: "废品、旧设备、报废车、清旧货物",
        icon: "/images/menu/waste.png",
        path: "/pages/order/otherOrder/otherOrder"
      }
    ]
  },

  // 跳转到对应订单列表页
  gotoOrderList(e) {
    const path = e.currentTarget.dataset.path;
    wx.navigateTo({ url: path });
  }
});
