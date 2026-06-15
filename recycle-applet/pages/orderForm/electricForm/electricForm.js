Page({
  data: {
    selectedStore: {},
    carTypeList: [
      "六个电瓶（铅酸电池）",
      "五个电瓶（铅酸电池）",
      "四个电瓶（铅酸电池）",
      "三个电瓶（铅酸电池）",
      "六个电瓶（锂电池）",
      "五个电瓶（锂电池）",
      "四个电瓶（锂电池）",
      "三个电瓶（锂电池）",
      "磷酸铁锂三元锂 (48V，60V，72V)",
      "14 寸电动自行车 (48V12A)",
      "小鲨代驾电动自行车 (锂电池)",
      "小公主电动自行车 (48V12A)"
    ],
    selectedCarType: "",
    batteryTypeList: ["铅酸 12A", "铅酸 20A", "锂电池"],
    selectedBatteryType: "",
    userInfo: {},
    idCardImgs: {},
    imgList: {
      front: "",
      side: "",
      frame: "",
      battery: "",
      supplement: ""
    },
    signatureImg: ""
  },

  onLoad(options) {
    // 获取缓存数据
    const selectedStore = wx.getStorageSync("selectedStore") || {};
    const userInfo = wx.getStorageSync("userInfo") || {};
    const idCardImgs = wx.getStorageSync("idCardImgs") || {};
    const signatureImg = wx.getStorageSync("signatureImg") || "";

    this.setData({
      selectedStore,
      userInfo,
      idCardImgs,
      signatureImg
    });
  },

  // 选择门店
  chooseStore() {
    wx.navigateTo({
      url: "/pages/store/store?from=order"
    });
  },

  // 车辆类型选择
  carTypeChange(e) {
    const index = e.detail.value;
    this.setData({
      selectedCarType: this.data.carTypeList[index]
    });
  },

  // 电池类型选择
  batteryTypeChange(e) {
    const index = e.detail.value;
    this.setData({
      selectedBatteryType: this.data.batteryTypeList[index]
    });
  },

  // 上传图片
  uploadImg(e) {
    const type = e.currentTarget.dataset.type;
    wx.chooseImage({
      count: 1,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const tempFilePath = res.tempFilePaths[0];
        // 缓存图片
        const imgList = this.data.imgList;
        imgList[type] = tempFilePath;
        this.setData({
          imgList
        });

        // 实际项目中上传到服务器
        // wx.uploadFile({
        //   url: "你的上传接口",
        //   filePath: tempFilePath,
        //   name: "file",
        //   formData: { type: type },
        //   success: (res) => {
        //     const data = JSON.parse(res.data);
        //     if (data.code === 0) {
        //       imgList[type] = data.data.url;
        //       this.setData({ imgList });
        //     }
        //   }
        // });
      }
    });
  },

  // 打开电子签名
  openSignature() {
    wx.navigateTo({
      url: "/pages/common/signature/signature"
    });
  },

  // 提交订单
  submitOrder(e) {
    const formData = e.detail.value;
    const { selectedStore, selectedCarType, selectedBatteryType, imgList, signatureImg } = this.data;

    // 校验必填项
    if (!selectedStore.name) {
      wx.showToast({ title: "请选择门店", icon: "none" });
      return;
    }
    if (!formData.frameNo) {
      wx.showToast({ title: "请输入车架号", icon: "none" });
      return;
    }
    if (!selectedCarType) {
      wx.showToast({ title: "请选择车辆类型", icon: "none" });
      return;
    }
    if (!formData.userName) {
      wx.showToast({ title: "请输入用户姓名", icon: "none" });
      return;
    }
    if (!selectedBatteryType) {
      wx.showToast({ title: "请选择电池类型", icon: "none" });
      return;
    }
    if (!formData.batteryNum) {
      wx.showToast({ title: "请输入电池数量", icon: "none" });
      return;
    }
    if (!imgList.front || !imgList.side || !imgList.frame || !imgList.battery) {
      wx.showToast({ title: "请上传完整车辆照片", icon: "none" });
      return;
    }
    if (!signatureImg) {
      wx.showToast({ title: "请完成电子签名", icon: "none" });
      return;
    }

    // 组装订单数据
    const orderData = {
      orderNo: "E" + new Date().getTime(),
      frameNo: formData.frameNo,
      storeName: selectedStore.name,
      carType: selectedCarType,
      userName: formData.userName,
      batteryType: selectedBatteryType,
      batteryNum: formData.batteryNum,
      imgList,
      signatureImg,
      createTime: new Date().toLocaleString(),
      status: "pending_quote",
      quotePrice: "",
      cancelTime: ""
    };

    // 模拟提交订单
    wx.showLoading({ title: "提交中..." });
    setTimeout(() => {
      wx.hideLoading();
      wx.showToast({ title: "订单提交成功", icon: "success" });

      // 清除缓存
      wx.removeStorageSync("selectedStore");
      wx.removeStorageSync("signatureImg");

      // 跳转订单列表
      wx.navigateTo({
        url: "/pages/order/electricOrder/electricOrder"
      });
    }, 1500);
  }
});