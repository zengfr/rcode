const app = getApp()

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

  // 上传单个图片到服务器
  uploadFileAsync(filePath) {
    return new Promise((resolve, reject) => {
      wx.uploadFile({
        url: app.globalData.urlBase + "/upload/file",
        filePath: filePath,
        name: "file",
        success: (res) => {
          const data = JSON.parse(res.data);
          if (data.code === 0) {
            resolve(data.url || data.data);
          } else {
            reject(new Error(data.msg || "图片上传失败"));
          }
        },
        fail: (err) => {
          reject(err);
        }
      });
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

    // 获取当前用户ID
    const userInfo = wx.getStorageSync("userInfo");
    if (!userInfo || !userInfo.id) {
      wx.showToast({ title: "用户信息异常，请重新登录", icon: "none" });
      return;
    }

    wx.showLoading({ title: "提交中..." });

    // 先上传所有车辆图片
    const uploadTasks = carImgs.map((imgPath) => this.uploadFileAsync(imgPath));

    Promise.all(uploadTasks)
      .then((imgUrls) => {
        const orderData = {
          userId: userInfo.id,
          orderType: 3,  // 3=报废机动车
          recycleType: selectedCarType,
          recycleDesc: "车牌号: " + formData.carNo + ", 品牌型号: " + formData.carModel + ", 登记日期: " + registerDate + ", 车辆状况: " + selectedCarStatus + ", 备注: " + (formData.remark || "无"),
          photosBefore: JSON.stringify(imgUrls),
          status: 1  // 1=待接单
        };

        wx.request({
          url: app.globalData.urlBase + "/order/addRecycleOrder",
          method: "POST",
          header: { "content-type": "application/json" },
          data: orderData,
          success: (res) => {
            wx.hideLoading();
            if (res.data.code === 0) {
              wx.showToast({ title: "报废机动车回收订单提交成功", icon: "success" });
              setTimeout(() => {
                wx.navigateTo({
                  url: "/pages/order/otherOrder/otherOrder"
                });
              }, 1500);
            } else {
              wx.showToast({ title: res.data.msg || "提交失败", icon: "none" });
            }
          },
          fail: () => {
            wx.hideLoading();
            wx.showToast({ title: "网络异常，请重试", icon: "none" });
          }
        });
      })
      .catch((err) => {
        wx.hideLoading();
        console.error("图片上传失败:", err);
        wx.showToast({ title: "图片上传失败，请重试", icon: "none" });
      });
  }
});