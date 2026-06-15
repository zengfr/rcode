Page({
  data: {
    idCardImgs: {
      front: "",
      back: ""
    }
  },

  // 上传身份证照片
  uploadImg(e) {
    const type = e.currentTarget.dataset.type;
    wx.chooseImage({
      count: 1,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const tempFilePath = res.tempFilePaths[0];
        const idCardImgs = this.data.idCardImgs;
        idCardImgs[type] = tempFilePath;
        this.setData({ idCardImgs });
      }
    });
  },

  // 提交实名认证
  submitRealName(e) {
    const formData = e.detail.value;
    const { front, back } = this.data.idCardImgs;

    // 校验
    if (!formData.realName) {
      wx.showToast({ title: "请输入真实姓名", icon: "none" });
      return;
    }
    if (!formData.idCardNo || formData.idCardNo.length !== 18) {
      wx.showToast({ title: "请输入有效的18位身份证号码", icon: "none" });
      return;
    }
    if (!front || !back) {
      wx.showToast({ title: "请上传身份证正反面照片", icon: "none" });
      return;
    }

    // 模拟提交实名认证（实际项目对接后台接口校验）
    wx.showLoading({ title: "审核中..." });
    setTimeout(() => {
      wx.hideLoading();
      // 缓存实名状态和身份证信息
      wx.setStorageSync("isRealName", true);
      wx.setStorageSync("idCardImgs", this.data.idCardImgs);
      // 同步全局数据
      const app = getApp();
      app.globalData.isRealName = true;
      app.globalData.idCardImgs = this.data.idCardImgs;

      wx.showToast({ title: "实名认证成功", icon: "success" });
      // 返回上一页
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }, 2000);
  }
});