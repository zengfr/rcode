Page({
  data: {
    invoiceList: []
  },

  onLoad(options) {
    this.getInvoiceList();
  },

  // 获取发票列表
  getInvoiceList() {
    const invoiceList = [
      {
        id: 1,
        invoiceNo: "INV20251223001",
        frameNo: "1234567890ABCDEF",
        orderNo: "E20251223003",
        createTime: "2025-12-23 11:00:00",
        invoiceImg: "/images/invoice.png",
        payImg: "/images/pay.png"
      },
      {
        id: 2,
        invoiceNo: "INV20251223002",
        frameNo: "0987654321FEDCBA",
        orderNo: "E20251223002",
        createTime: "2025-12-22 16:00:00",
        invoiceImg: "/images/invoice.png",
        payImg: "/images/pay.png"
      }
    ];
    this.setData({
      invoiceList
    });
  },

  // 查看发票详情
  gotoInvoiceDetail() {
    wx.showToast({
      title: "跳转发票详情页面",
      icon: "none"
    });
  }
});