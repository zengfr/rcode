const app = getApp()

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

  // 上传单个图片到服务器
  uploadFileAsync(filePath) {
    return new Promise((resolve, reject) => {
      wx.uploadFile({
        url: app.globalData.urlBase + "/upload/file",
        filePath: filePath,
        name: "file",
        success: (res) => {
          console.log(res)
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

    // 获取当前用户ID
    const userInfo = wx.getStorageSync("userInfo");
    if (!userInfo || !userInfo.id) {
      wx.showToast({ title: "用户信息异常，请重新登录", icon: "none" });
      return;
    }

    wx.showLoading({ title: "提交中..." });

    // 先上传所有废品图片
    const uploadTasks = wasteImgs.map((imgPath) => this.uploadFileAsync(imgPath));

    Promise.all(uploadTasks)
      .then((imgUrls) => {
        // 组装订单数据提交到后端
        const orderData = {
          userId: userInfo.id,
          orderType: 1,  // 1=废品
          recycleType: selectedWasteTypes.join("、"),
          recycleDesc: "数量: " + (formData.wasteNum || "未填写") + ", 备注: " + (formData.remark || "无"),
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
              wx.showToast({ title: "废品回收订单提交成功", icon: "success" });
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