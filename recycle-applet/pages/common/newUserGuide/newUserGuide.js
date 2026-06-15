Page({
  data: {
    guideList: [
      {
        id: 1,
        imgUrl: "/images/guide/guide1.png",
        title: "步骤1：选择回收品类",
        desc: "首页选择对应回收品类，支持电动车、废品、旧设备等多种类型"
      },
      {
        id: 2,
        imgUrl: "/images/guide/guide2.png",
        title: "步骤2：填写物品信息",
        desc: "按要求填写物品详情、上传实景照片，选择上门/到店方式"
      },
      {
        id: 3,
        imgUrl: "/images/guide/guide3.png",
        title: "步骤3：提交订单等待审核",
        desc: "门店/回收员审核订单，确认报价及上门时间，全程可跟踪"
      },
      {
        id: 4,
        imgUrl: "/images/guide/guide4.png",
        title: "步骤4：完成交易获取补贴",
        desc: "物品验收后完成打款，可申请对应政府补贴及电子发票"
      }
    ]
  },

  onLoad(options) {},

  // 跳转首页
  gotoIndex() {
    wx.switchTab({
      url: "/pages/index/index"
    });
  }
});