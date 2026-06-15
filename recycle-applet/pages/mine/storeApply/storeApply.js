Page({
  data: {
    storeImgs: [],
    storeAddress: "",
    licenseImg: "",
    contactIdImgs: {
      front: "",
      back: ""
    }
  },

  // 上传门店图片
  uploadStoreImg() {
    const { storeImgs } = this.data;
    if (storeImgs.length >= 3) {
      wx.showToast({ title: "最多只能上传3张图片", icon: "none" });
      return;
    }

    wx.chooseImage({
      count: 3 - storeImgs.length,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const newImgs = storeImgs.concat(res.tempFilePaths);
        this.setData({
          storeImgs: newImgs
        });
      }
    });
  },

  // 删除门店图片
  deleteImg(e) {
    const index = e.currentTarget.dataset.index;
    const storeImgs = this.data.storeImgs;
    storeImgs.splice(index, 1);
    this.setData({
      storeImgs
    });
  },

  // 选择门店位置
  chooseStoreLocation() {
    wx.chooseLocation({
      success: (res) => {
        this.setData({
          storeAddress: res.address
        });
      },
      fail: () => {
        wx.showToast({ title: "选择位置失败", icon: "none" });
      }
    });
  },

  // 上传图片（营业执照/身份证）
  uploadImg(e) {
    const type = e.currentTarget.dataset.type;
    wx.chooseImage({
      count: 1,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const tempFilePath = res.tempFilePaths[0];
        if (type === "license") {
          this.setData({
            licenseImg: tempFilePath
          });
        } else if (type === "idFront") {
          const contactIdImgs = this.data.contactIdImgs;
          contactIdImgs.front = tempFilePath;
          this.setData({ contactIdImgs });
        } else if (type === "idBack") {
          const contactIdImgs = this.data.contactIdImgs;
          contactIdImgs.back = tempFilePath;
          this.setData({ contactIdImgs });
        }
      }
    });
  },

  // 提交门店申请
  submitStoreApply(e) {
    const formData = e.detail.value;
    const { storeImgs, storeAddress, licenseImg, contactIdImgs } = this.data;

    // 校验必填项
    if (!formData.storeName) {
      wx.showToast({ title: "请输入门店名称", icon: "none" });
      return;
    }
    if (storeImgs.length === 0) {
      wx.showToast({ title: "请上传门店图片", icon: "none" });
      return;
    }
    if (!storeAddress) {
      wx.showToast({ title: "请选择门店位置", icon: "none" });
      return;
    }
    if (!licenseImg) {
      wx.showToast({ title: "请上传营业执照", icon: "none" });
      return;
    }
    if (!formData.storePhone) {
      wx.showToast({ title: "请输入门店电话", icon: "none" });
      return;
    }
    if (!formData.contactName) {
      wx.showToast({ title: "请输入门店联系人", icon: "none" });
      return;
    }
    if (!contactIdImgs.front || !contactIdImgs.back) {
      wx.showToast({ title: "请上传联系人身份证正反面", icon: "none" });
      return;
    }
    if (!formData.brandName) {
      wx.showToast({ title: "请输入所属品牌", icon: "none" });
      return;
    }

    // 模拟提交申请
    wx.showLoading({ title: "提交中..." });
    setTimeout(() => {
      wx.hideLoading();
      wx.showToast({ title: "门店申请提交成功，等待审核", icon: "success" });
      // 返回上一页
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }, 2000);
  }
});