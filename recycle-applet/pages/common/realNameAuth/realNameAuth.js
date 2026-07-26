Page({
  data: {
    mode: "form", // form | view
    realName: "",
    idCardNo: "",
    idCardImgs: {
      front: "",
      back: ""
    }
  },

  onLoad(options) {
    if (options.mode === "view") {
      const userInfo = wx.getStorageSync("userInfo") || {};
      this.setData({
        mode: "view",
        realName: userInfo.realName || "",
        idCardNo: userInfo.idCardNo || ""
      });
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

    const userInfo = wx.getStorageSync("userInfo") || {};
    const app = getApp();

    wx.showLoading({ title: "提交中..." });

    app.request({
      url: app.globalData.urlBase + "/user/realName",
      method: "POST",
      data: {
        id: userInfo.id,
        openid: userInfo.openid || userInfo.openId,
        realName: formData.realName,
        idCard: formData.idCardNo,
        isRealAuth: "已认证"
      },
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        if (res.code === 0) {
          // 缓存到本地
          wx.setStorageSync("isRealName", true);
          wx.setStorageSync("idCardImgs", { front, back });
          userInfo.realName = formData.realName;
          userInfo.idCardNo = formData.idCardNo;
          wx.setStorageSync("userInfo", userInfo);
          app.globalData.isRealName = true;
          app.globalData.idCardImgs = { front, back };
          app.globalData.userInfo = userInfo;

          wx.showToast({ title: "实名认证成功", icon: "success" });
          setTimeout(() => {
            wx.navigateBack();
          }, 1500);
        } else {
          wx.showToast({ title: res.msg || "提交失败", icon: "none" });
        }
      },
      fail: (err) => {
        wx.hideLoading();
        console.error("实名认证提交失败", err);
        wx.showToast({ title: "网络异常，请重试", icon: "none" });
      }
    });
  }
});