const app = getApp()

Page({
  data: {
    // 货物类型列表
    goodsTypeList: [
      ["旧家具", "旧家电", "装修垃圾", "办公旧物", "住宅杂物", "其他货物"]
    ],
    selectedGoodsTypes: [],
    goodsAddress: "",
    visitDate: "",
    visitTime: "",
    goodsImgs: []
  },

  // 选择货物类型
  goodsTypeChange(e) {
    const indices = e.detail.value;
    const goodsTypeList = this.data.goodsTypeList[0];
    const selectedGoodsTypes = indices.map(index => goodsTypeList[index]);
    this.setData({
      selectedGoodsTypes
    });
  },

  // 选择货物地址
  chooseGoodsLocation() {
    wx.chooseLocation({
      success: (res) => {
        this.setData({
          goodsAddress: res.address
        });
      },
      fail: () => {
        wx.showToast({ title: "选择位置失败", icon: "none" });
      }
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

  // 上传货物图片
  uploadGoodsImg() {
    const { goodsImgs } = this.data;
    if (goodsImgs.length >= 3) {
      wx.showToast({ title: "最多只能上传3张图片", icon: "none" });
      return;
    }

    wx.chooseImage({
      count: 3 - goodsImgs.length,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const newImgs = goodsImgs.concat(res.tempFilePaths);
        this.setData({
          goodsImgs: newImgs
        });
      }
    });
  },

  // 删除货物图片
  deleteImg(e) {
    const index = e.currentTarget.dataset.index;
    const goodsImgs = this.data.goodsImgs;
    goodsImgs.splice(index, 1);
    this.setData({
      goodsImgs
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
    const { selectedGoodsTypes, goodsAddress, visitDate, visitTime, goodsImgs } = this.data;

    // 校验必填项
    if (selectedGoodsTypes.length === 0) {
      wx.showToast({ title: "请选择货物类型", icon: "none" });
      return;
    }
    if (!formData.goodsNum) {
      wx.showToast({ title: "请输入货物数量/体积", icon: "none" });
      return;
    }
    if (!goodsAddress) {
      wx.showToast({ title: "请选择货物所在地址", icon: "none" });
      return;
    }
    if (!visitDate) {
      wx.showToast({ title: "请选择上门清理日期", icon: "none" });
      return;
    }
    if (!visitTime) {
      wx.showToast({ title: "请选择上门清理时间段", icon: "none" });
      return;
    }
    if (goodsImgs.length === 0) {
      wx.showToast({ title: "请上传货物照片", icon: "none" });
      return;
    }

    // 获取当前用户ID
    const userInfo = wx.getStorageSync("userInfo");
    if (!userInfo || !userInfo.id) {
      wx.showToast({ title: "用户信息异常，请重新登录", icon: "none" });
      return;
    }

    wx.showLoading({ title: "提交中..." });

    // 先上传所有货物图片
    const uploadTasks = goodsImgs.map((imgPath) => this.uploadFileAsync(imgPath));

    Promise.all(uploadTasks)
      .then((imgUrls) => {
        const orderData = {
          userId: userInfo.id,
          orderType: 4,  // 4=清旧货物
          recycleType: selectedGoodsTypes.join("、"),
          recycleDesc: "数量/体积: " + formData.goodsNum + ", 地址: " + goodsAddress + ", 备注: " + (formData.remark || "无"),
          photosBefore: JSON.stringify(imgUrls),
          scheduledTime: visitDate + " " + visitTime,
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
              wx.showToast({ title: "清旧货物回收订单提交成功", icon: "success" });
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