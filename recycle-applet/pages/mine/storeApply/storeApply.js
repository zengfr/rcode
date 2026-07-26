const app = getApp();

Page({
  data: {
    storeImgs: [],
    storeAddress: "",
    storeLatitude: null,
    storeLongitude: null,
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
          storeAddress: res.address,
          storeLatitude: res.latitude,
          storeLongitude: res.longitude
        });
      },
      fail: () => {
        wx.showToast({ title: "选择位置失败", icon: "none" });
      }
    });
  },

  // 上传图片（营业执�?身份证）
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

  // 上传单个文件到服务器，返�?Promise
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
            reject(new Error(data.msg || "上传失败"));
          }
        },
        fail: (err) => {
          reject(err);
        }
      });
    });
  },

  // 提交门店申请
  submitStoreApply(e) {
    const formData = e.detail.value;
    const { storeImgs, storeAddress, storeLatitude, storeLongitude, licenseImg, contactIdImgs } = this.data;

    // 校验必填�?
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

    // 获取当前用户ID
    const userInfo = wx.getStorageSync("userInfo");
    if (!userInfo || !userInfo.id) {
      wx.showToast({ title: "用户信息异常，请重新登录", icon: "none" });
      return;
    }

    wx.showLoading({ title: "提交..." });

    // 上传所有图片，获取图片URL
    const uploadTasks = [];

    // 上传门店图片
    storeImgs.forEach((imgPath) => {
      uploadTasks.push(this.uploadFileAsync(imgPath));
    });

    // 上传营业执照
    uploadTasks.push(this.uploadFileAsync(licenseImg));

    // 上传联系人身份证正反�?
    uploadTasks.push(this.uploadFileAsync(contactIdImgs.front));
    uploadTasks.push(this.uploadFileAsync(contactIdImgs.back));

    Promise.all(uploadTasks)
      .then((urls) => {
        // urls 顺序：storeImgs..., licenseImg, idFront, idBack
        const storeImgCount = storeImgs.length;
        const storeImgUrls = urls.slice(0, storeImgCount).join(",");
        const licenseUrl = urls[storeImgCount];
        const idFrontUrl = urls[storeImgCount + 1];
        const idBackUrl = urls[storeImgCount + 2];

        // 提交门店申请数据
        const requestData = {
          userId: userInfo.id,
          storeName: formData.storeName,
          storeImg: storeImgUrls,
          brandName: formData.brandName,
          address: storeAddress,
          latitude: storeLatitude,
          longitude: storeLongitude,
          contactName: formData.contactName,
          contactPhone: formData.storePhone,
          businessLicense: licenseUrl,
          idCardFront: idFrontUrl,
          idCardBack: idBackUrl
        };

        return new Promise((resolve, reject) => {
          app.request({
            url: app.globalData.urlBase + "/store/apply",
            method: "POST",
            data: requestData,
            header: { "content-type": "application/json" },
            success: (res) => {
              if (res.data && res.data.storeName) {
                resolve(res.data);
              } else {
                reject(new Error((res.data && res.data.msg) || "提交失败"));
              }
            },
            fail: reject
          });
        });
      })
      .then(() => {
        wx.hideLoading();
        wx.showToast({ title: "门店申请提交成功，等待审核", icon: "success" });
        setTimeout(() => {
          wx.navigateBack();
        }, 1500);
      })
      .catch((err) => {
        wx.hideLoading();
        console.error("门店申请提交失败:", err);
        wx.showToast({ title: err.message || "提交失败，请重试", icon: "none" });
      });
  }
});