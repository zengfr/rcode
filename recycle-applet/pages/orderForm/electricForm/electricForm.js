const app = getApp()

Page({
  data: {
    selectedStore: {},
    carTypeList: [
      "六个电瓶（铅酸电池）",
      "五个电瓶（铅酸电池）",
      "四个电瓶（铅酸电池）",
      "三个电瓶（铅酸电池）",
      "六个电瓶（锂电电池）",
      "五个电瓶（锂电电池）",
      "四个电瓶（锂电电池）",
      "三个电瓶（锂电电池）",
      "磷酸铁锂三元锂(48V/10V/2V)",
      "14 寸电动自行车 (48V12A)",
      "小鲨代驾电动自行车(锂电池)",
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
    // 获取缓存数据（首次加载）
    const selectedStore = wx.getStorageSync("selectedStore") || {};
    const userInfo = wx.getStorageSync("userInfo") || {};
    const idCardImgs = wx.getStorageSync("idCardImgs") || {};

    this.setData({
      selectedStore,
      userInfo,
      idCardImgs
    });
  },

  onShow() {
    // 每次页面显示时重新读取签名（从签名页 navigateBack 返回后会触发�?
    const signatureImg = wx.getStorageSync("signatureImg") || "";
    this.setData({ signatureImg });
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
    console.log('[electricForm] 选择图片类型:', type);
    wx.chooseImage({
      count: 1,
      sizeType: ["original", "compressed"],
      sourceType: ["album", "camera"],
      success: (res) => {
        const tempFilePath = res.tempFilePaths[0];
        console.log('[electricForm] 选择图片成功 type=' + type + ', tempFilePath=' + tempFilePath);
        // 缓存图片
        const imgList = this.data.imgList;
        imgList[type] = tempFilePath;
        this.setData({
          imgList
        });
      },
      fail: (err) => {
        console.error('[electricForm] 选择图片失败 type=' + type, err);
      }
    });
  },

  // 打开电子签名
  openSignature() {
    wx.navigateTo({
      url: "/pages/common/signature/signature"
    });
  },

  // 图片加载失败处理
  onImgError(e) {
    const type = e.currentTarget.dataset.type;
    const errMsg = e.detail && e.detail.errMsg ? e.detail.errMsg : '未知错误';
    console.error('[electricForm] 图片加载失败 type=' + type + ', errMsg=' + errMsg + ', src=' + (e.currentTarget.dataset.src || ''));
  },

  // 上传单个图片到服务器
  uploadFileAsync(filePath) {
    return new Promise((resolve, reject) => {
      const uploadUrl = app.globalData.urlBase + "/upload/file";
      console.log('[electricForm] uploadFileAsync 开始上�? filePath=' + filePath + ', uploadUrl=' + uploadUrl);
      app.uploadFile({
        url: uploadUrl,
        filePath: filePath,
        name: "file",
        success: (res) => {
          console.log('[electricForm] uploadFileAsync 上传响应 statusCode=' + res.statusCode + ', data=' + res.data);
          try {
            const data = JSON.parse(res.data);
            if (data.code === 0) {
              let imgUrl = data.url || data.data;
              console.log('[electricForm] uploadFileAsync 上传成功, 原始返回URL=' + imgUrl);
              if (imgUrl && imgUrl.startsWith('http://')) {
                imgUrl = imgUrl.replace('http://', 'https://');
                console.log('[electricForm] uploadFileAsync HTTP→HTTPS转换后URL=' + imgUrl);
              }
              resolve(imgUrl);
            } else {
              console.error('[electricForm] uploadFileAsync 上传失败, code=' + data.code + ', msg=' + data.msg);
              reject(new Error(data.msg || "图片上传失败"));
            }
          } catch (e) {
            console.error('[electricForm] uploadFileAsync 解析响应异常', e, 'rawData=' + res.data);
            reject(new Error('解析响应失败'));
          }
        },
        fail: (err) => {
          console.error('[electricForm] uploadFileAsync 网络异常', err);
          reject(err);
        }
      });
    });
  },

  // 提交订单
  submitOrder(e) {
    const formData = e.detail.value;
    const { selectedStore, selectedCarType, selectedBatteryType, imgList, signatureImg } = this.data;

    // 校验必填�?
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
      wx.showToast({ title: "请输入用户名", icon: "none" });
      return;
    }
    if (!selectedBatteryType) {
      wx.showToast({ title: "请选择电池类型", icon: "none" });
      return;
    }
    if (!formData.batteryNum) {
      wx.showToast({ title: "请输入电池数", icon: "none" });
      return;
    }
    if (!imgList.front || !imgList.side || !imgList.frame || !imgList.battery) {
      wx.showToast({ title: "请上传完整车辆照", icon: "none" });
      return;
    }
    if (!signatureImg) {
      wx.showToast({ title: "请完成电子签名", icon: "none" });
      return;
    }
    if (!selectedStore.id) {
      wx.showToast({ title: "门店信息异常，请重新选择", icon: "none" });
      return;
    }

    // 获取当前用户ID
    const userInfo = wx.getStorageSync("userInfo");
    if (!userInfo || !userInfo.id) {
      wx.showToast({ title: "用户信息异常，请重新登录", icon: "none" });
      return;
    }

    wx.showLoading({ title: "提交..." });

    // 上传所有图片（车辆正面、侧面、车架号、电池、补充照片、签名）
    const uploadTasks = [];
    const imgTypes = ["front", "side", "frame", "battery", "supplement"];
    imgTypes.forEach((type) => {
      if (imgList[type]) {
        uploadTasks.push(this.uploadFileAsync(imgList[type]));
      }
    });
    // 上传签名图片
    uploadTasks.push(this.uploadFileAsync(signatureImg));

    Promise.all(uploadTasks)
      .then((urls) => {
        // urls按上传顺序排列，最后一个是签名图片
        const signatureUrl = urls[urls.length - 1];
        const vehiclePhotoUrls = urls.slice(0, urls.length - 1);
        console.log('[electricForm] 所有图片上传完成 vehiclePhotoUrls=', vehiclePhotoUrls, 'signatureUrl=', signatureUrl);

        const orderData = {
          userId: userInfo.id,
          storeId: selectedStore.id,
          frameNo: formData.frameNo,
          vehicleType: selectedCarType,
          batteryType: selectedBatteryType,
          batteryCount: Number(formData.batteryNum),
          vehiclePhotos: JSON.stringify(vehiclePhotoUrls),
          status: 1  // 1=待报�?
        };

        app.request({
          url: app.globalData.urlBase + "/order/addOrderVehicle",
          method: "POST",
          header: { "content-type": "application/json" },
          data: orderData,
          success: (res) => {
            wx.hideLoading();
            console.log('[electricForm] 订单提交响应:', res.data);
            if (res.data.code === 0) {
              wx.showToast({ title: "订单提交成功", icon: "success" });
              // 清除缓存
              wx.removeStorageSync("selectedStore");
              wx.removeStorageSync("signatureImg");
              // 跳转订单列表
              setTimeout(() => {
                wx.navigateTo({
                  url: "/pages/order/electricOrder/electricOrder"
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
        console.error('[electricForm] 图片上传失败:', err.message || err);
        wx.showToast({ title: "图片上传失败，请重试", icon: "none" });
      });
  }
});