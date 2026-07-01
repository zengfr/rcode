const app = getApp();

Page({
  data: {
    realName: "",
    idCardNo: "",
    recycleTypeList: [
      ["废品回收", "旧设备回收", "报废机动车", "清旧货物", "电动车回收"]
    ],
    selectedRecycleTypes: []
  },

  onLoad(options) {
    // 获取实名信息（自动填充）
    this.getRealNameInfo();
  },

  // 获取实名信息
  getRealNameInfo() {
    const userInfo = wx.getStorageSync("userInfo");
    if (userInfo) {
      this.setData({
        realName: userInfo.realName || userInfo.realAuthName || "",
        idCardNo: userInfo.idCard || userInfo.idCardNo || ""
      });
    }
  },

  // 选择回收品类
  recycleTypeChange(e) {
    const indices = e.detail.value;
    const recycleTypeList = this.data.recycleTypeList[0];
    const selectedRecycleTypes = indices.map(index => recycleTypeList[index]);
    this.setData({
      selectedRecycleTypes
    });
  },

  // 提交回收员申请
  submitRecyclerApply(e) {
    const formData = e.detail.value;
    const { selectedRecycleTypes, realName, idCardNo } = this.data;

    // 校验必填项
    if (!realName) {
      wx.showToast({ title: "请先完成实名认证", icon: "none" });
      return;
    }
    if (!formData.phone) {
      wx.showToast({ title: "请输入联系电话", icon: "none" });
      return;
    }
    if (selectedRecycleTypes.length === 0) {
      wx.showToast({ title: "请选择擅长回收品类", icon: "none" });
      return;
    }

    // 获取当前用户ID
    const userInfo = wx.getStorageSync("userInfo");
    if (!userInfo || !userInfo.id) {
      wx.showToast({ title: "用户信息异常，请重新登录", icon: "none" });
      return;
    }

    wx.showLoading({ title: "申请提交中..." });

    const requestData = {
      userId: userInfo.id,
      realName: realName,
      idCard: idCardNo,
      phone: formData.phone,
      applyDesc: selectedRecycleTypes.join("、")
    };

    wx.request({
      url: app.globalData.urlBase + "/recycler/apply",
      method: "POST",
      data: requestData,
      header: { "content-type": "application/json" },
      success: (res) => {
        wx.hideLoading();
        if (res.data && res.data.realName) {
          wx.showToast({ title: "回收员申请提交成功，等待审核", icon: "success" });
          setTimeout(() => {
            wx.navigateBack();
          }, 1500);
        } else {
          wx.showToast({ title: (res.data && res.data.msg) || "提交失败", icon: "none" });
        }
      },
      fail: (err) => {
        wx.hideLoading();
        console.error("回收员申请提交失败:", err);
        wx.showToast({ title: "网络异常，请重试", icon: "none" });
      }
    });
  }
});