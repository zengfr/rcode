Page({
  data: {
    // 车辆类型列表
    carTypeList: ["小型轿车", "大型货车", "小型货车", "客车", "摩托车", "其他机动车"],
    selectedCarType: "",
    // 车辆状况列表
    carStatusList: ["正常停放", "无法行驶", "事故损毁", "水淹车辆", "火灾损毁", "其他"],
    selectedCarStatus: "",
    registerDate: "",
    carImgs: []
  },

  // 选择车辆类型
  carTypeChange(e) {
    const index = e.detail.value;
    this.setData({
      selectedCarType: this.data.carTypeList[index]
    });
  },

  // 选择登记日期
  registerDateChange(e) {
    this.setData({
      registerDate: e.detail.value
    });
  },

  // 选择车辆状况
  carStatusChange(e) {
    const index = e.detail.value;
    this.setData({
      selectedCarStatus: this.data.carStatusList[index]
    });
  },

  // 上传车辆图片
  uploadCarImg() {
    const { carImgs } = this.data;
    if (carImgs.length >= 4) {
      wx.showToast({ title: "最多只能上传4张图片", icon: "none" });
      return;
    }

    wx.chooseImage({
      count: 4 - carImgs.length,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const newImgs = carImgs.concat(res.tempFilePaths);
        this.setData({
          carImgs: newImgs
        });
      }
    });
  },

  // 删除车辆图片
  deleteImg(e) {
    const index = e.currentTarget.dataset.index;
    const carImgs = this.data.carImgs;
    carImgs.splice(index, 1);
    this.setData({
      carImgs
    });
  },

  // 提交订单
  submitOrder(e) {
    const formData = e.detail.value;
    const { selectedCarType, selectedCarStatus, registerDate, carImgs } = this.data;

    // 校验必填项
    if (!selectedCarType) {
      wx.showToast({ title: "请选择车辆类型", icon: "none" });
      return;
    }
    if (!formData.carNo) {
      wx.showToast({ title: "请输入车牌号码", icon: "none" });
      return;
    }
    if (!formData.carModel) {
      wx.showToast({ title: "请输入车辆品牌型号", icon: "none" });
      return;
    }
    if (!registerDate) {
      wx.showToast({ title: "请选择车辆登记日期", icon: "none" });
      return;
    }
    if (!selectedCarStatus) {
      wx.showToast({ title: "请选择车辆状况", icon: "none" });
      return;
    }
    if (carImgs.length === 0) {
      wx.showToast({ title: "请上传车辆照片", icon: "none" });
      return;
    }

    // 组装订单数据
    const orderData = {
      orderNo: "C" + new Date().getTime(),
      recycleType: selectedCarType,
      carNo: formData.carNo,
      carModel: formData.carModel,
      registerDate: registerDate,
      carStatus: selectedCarStatus,
      remark: formData.remark || "无",
      carImgs,
      createTime: new Date().toLocaleString(),
      status: "pending_receive"
    };

    // 模拟提交订单
    wx.showLoading({ title: "提交中..." });
    setTimeout(() => {
      wx.hideLoading();
      wx.showToast({ title: "报废机动车回收订单提交成功", icon: "success" });
      // 跳转其他订单列表
      setTimeout(() => {
        wx.navigateTo({
          url: "/pages/order/otherOrder/otherOrder"
        });
      }, 1500);
    }, 1500);
  }
});