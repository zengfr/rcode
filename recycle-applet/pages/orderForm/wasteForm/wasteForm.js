Page({
  data: {
    wasteTypeList: [
      ["废纸", "废金属", "废塑料", "废玻璃", "废家电", "其他废品"]
    ],
    selectedWasteTypes: [],
    visitDate: "",
    visitTime: "",
    wasteImgs: []
  },

  // 选择废品类型
  wasteTypeChange(e) {
    const indices = e.detail.value;
    const wasteTypeList = this.data.wasteTypeList[0];
    const selectedWasteTypes = indices.map(index => wasteTypeList[index]);
    this.setData({
      selectedWasteTypes
    });
  },

  // 选择日期
  dateChange(e) {
    this.setData({
      visitDate: e.detail.value
    });
  },

  // 选择时间
  timeChange(e) {
    this.setData({
      visitTime: e.detail.value
    });
  },

  // 上传废品图片
  uploadWasteImg() {
    const { wasteImgs } = this.data;
    if (wasteImgs.length >= 3) {
      wx.showToast({ title: "最多只能上传3张图片", icon: "none" });
      return;
    }

    wx.chooseImage({
      count: 3 - wasteImgs.length,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const newImgs = wasteImgs.concat(res.tempFilePaths);
        this.setData({
          wasteImgs: newImgs
        });
      }
    });
  },

  // 删除废品图片
  deleteImg(e) {
    const index = e.currentTarget.dataset.index;
    const wasteImgs = this.data.wasteImgs;
    wasteImgs.splice(index, 1);
    this.setData({
      wasteImgs
    });
  },

  // 提交订单
  submitOrder(e) {
    const formData = e.detail.value;
    const { selectedWasteTypes, visitDate, visitTime, wasteImgs } = this.data;

    // 校验必填项
    if (selectedWasteTypes.length === 0) {
      wx.showToast({ title: "请选择废品类型", icon: "none" });
      return;
    }
    if (!visitDate) {
      wx.showToast({ title: "请选择上门日期", icon: "none" });
      return;
    }
    if (!visitTime) {
      wx.showToast({ title: "请选择上门时间段", icon: "none" });
      return;
    }
    if (wasteImgs.length === 0) {
      wx.showToast({ title: "请上传废品照片", icon: "none" });
      return;
    }

    // 组装订单数据
    const orderData = {
      orderNo: "W" + new Date().getTime(),
      recycleType: selectedWasteTypes.join("、"),
      visitTime: `${visitDate} ${visitTime}`,
      wasteNum: formData.wasteNum || "未填写",
      remark: formData.remark || "无",
      wasteImgs,
      createTime: new Date().toLocaleString(),
      status: "pending_receive"
    };

    // 模拟提交订单
    wx.showLoading({ title: "提交中..." });
    setTimeout(() => {
      wx.hideLoading();
      wx.showToast({ title: "废品回收订单提交成功", icon: "success" });
      // 跳转其他订单列表
      setTimeout(() => {
        wx.navigateTo({
          url: "/pages/order/otherOrder/otherOrder"
        });
      }, 1500);
    }, 1500);
  }
});