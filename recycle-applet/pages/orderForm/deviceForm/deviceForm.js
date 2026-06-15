Page({
  data: {
    // 设备类型列表
    deviceTypeList: [
      ["办公设备", "工业设备", "农业设备", "家电设备", "通讯设备", "其他设备"]
    ],
    selectedDeviceTypes: [],
    // 使用年限列表
    serviceLifeList: ["1年以内", "1-3年", "3-5年", "5-10年", "10年以上"],
    selectedServiceLife: "",
    visitDate: "",
    visitTime: "",
    deviceImgs: []
  },

  // 选择设备类型
  deviceTypeChange(e) {
    const indices = e.detail.value;
    const deviceTypeList = this.data.deviceTypeList[0];
    const selectedDeviceTypes = indices.map(index => deviceTypeList[index]);
    this.setData({
      selectedDeviceTypes
    });
  },

  // 选择使用年限
  serviceLifeChange(e) {
    const index = e.detail.value;
    this.setData({
      selectedServiceLife: this.data.serviceLifeList[index]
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

  // 上传设备图片
  uploadDeviceImg() {
    const { deviceImgs } = this.data;
    if (deviceImgs.length >= 3) {
      wx.showToast({ title: "最多只能上传3张图片", icon: "none" });
      return;
    }

    wx.chooseImage({
      count: 3 - deviceImgs.length,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const newImgs = deviceImgs.concat(res.tempFilePaths);
        this.setData({
          deviceImgs: newImgs
        });
      }
    });
  },

  // 删除设备图片
  deleteImg(e) {
    const index = e.currentTarget.dataset.index;
    const deviceImgs = this.data.deviceImgs;
    deviceImgs.splice(index, 1);
    this.setData({
      deviceImgs
    });
  },

  // 提交订单
  submitOrder(e) {
    const formData = e.detail.value;
    const { selectedDeviceTypes, selectedServiceLife, visitDate, visitTime, deviceImgs } = this.data;

    // 校验必填项
    if (selectedDeviceTypes.length === 0) {
      wx.showToast({ title: "请选择设备类型", icon: "none" });
      return;
    }
    if (!formData.deviceBrand) {
      wx.showToast({ title: "请输入设备品牌", icon: "none" });
      return;
    }
    if (!selectedServiceLife) {
      wx.showToast({ title: "请选择设备使用年限", icon: "none" });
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
    if (deviceImgs.length === 0) {
      wx.showToast({ title: "请上传设备照片", icon: "none" });
      return;
    }

    // 组装订单数据
    const orderData = {
      orderNo: "D" + new Date().getTime(),
      recycleType: selectedDeviceTypes.join("、"),
      deviceBrand: formData.deviceBrand,
      serviceLife: selectedServiceLife,
      visitTime: `${visitDate} ${visitTime}`,
      remark: formData.remark || "无",
      deviceImgs,
      createTime: new Date().toLocaleString(),
      status: "pending_receive"
    };

    // 模拟提交订单
    wx.showLoading({ title: "提交中..." });
    setTimeout(() => {
      wx.hideLoading();
      wx.showToast({ title: "旧设备回收订单提交成功", icon: "success" });
      // 跳转其他订单列表
      setTimeout(() => {
        wx.navigateTo({
          url: "/pages/order/otherOrder/otherOrder"
        });
      }, 1500);
    }, 1500);
  }
});