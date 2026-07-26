const app = getApp()

Page({
  data: {
    // 设备类型列表
    deviceTypeList: [
      ["办公设备", "工业设备", "农业设备", "家电设备", "通讯设备", "其他设备"]
    ],
    selectedDeviceTypes: [],
    // 使用年限列表
    serviceLifeList: ["1年以上", "1-3年", "3-5年", "5-10年", "10年以上"],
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
      wx.showToast({ title: "最多只能上3张图", icon: "none" });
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

  // 上传单个图片到服务器
  uploadFileAsync(filePath) {
    return new Promise((resolve, reject) => {
      app.uploadFile({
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
    const { selectedDeviceTypes, selectedServiceLife, visitDate, visitTime, deviceImgs } = this.data;

    // 校验必填�?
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
      wx.showToast({ title: "请选择上门时间", icon: "none" });
      return;
    }
    if (deviceImgs.length === 0) {
      wx.showToast({ title: "请上传设备照", icon: "none" });
      return;
    }

    // 获取当前用户ID
    const userInfo = wx.getStorageSync("userInfo");
    if (!userInfo || !userInfo.id) {
      wx.showToast({ title: "用户信息异常，请重新登录", icon: "none" });
      return;
    }

    wx.showLoading({ title: "提交..." });

    // 先上传所有设备图�?
    const uploadTasks = deviceImgs.map((imgPath) => this.uploadFileAsync(imgPath));

    Promise.all(uploadTasks)
      .then((imgUrls) => {
        const orderData = {
          userId: userInfo.id,
          orderType: 2,  // 2=旧设�?
          recycleType: selectedDeviceTypes.join(","),
          recycleDesc: "品牌: " + formData.deviceBrand + ", 使用年限: " + selectedServiceLife + ", 备注: " + (formData.remark || ""),
          photosBefore: JSON.stringify(imgUrls),
          scheduledTime: visitDate + " " + visitTime,
          status: 1  // 1=待接�?
        };

        app.request({
          url: app.globalData.urlBase + "/order/addRecycleOrder",
          method: "POST",
          header: { "content-type": "application/json" },
          data: orderData,
          success: (res) => {
            wx.hideLoading();
            if (res.data.code === 0) {
              wx.showToast({ title: "旧设备回收订单提交成交", icon: "success" });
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