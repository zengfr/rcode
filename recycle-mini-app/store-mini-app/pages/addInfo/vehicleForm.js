const app = getApp();

Page({
  data: {
    activeTab: 'vehicle',
    // 车辆信息
    frameNo: '',
    vehicleTypeIndex: -1, vehicleType: '', vehicleTypes: ['六个电瓶', '五个电瓶', '四个电瓶', '三个电瓶'],
    modelIndex: -1, modelType: '', modelTypes: ['磷酸铁锂三元锂(48V/20V/2V)', '14寸电动自行车 (48V12A)', '小鲨代驾电动自行车(锂电池)', '小公主电动自行车 (12A)'],
    modelStyles: ['color:#F44336;', '', 'color:#F44336;', ''],
    batteryTypeIndex: -1, batteryType: '', batteryTypes: ['铅酸 12A', '铅酸 20A', '锂电池'],
    batteryCount: '',
    // 电池信息
    leadAcidCount: '', leadAcidPrice: '',
    lithiumModel: '20V50A', lithiumCount: '', lithiumPrice: '',
    // 照片
    photoFront: '', photoSide: '', photoFrame: '', photoBattery: '',
    idCardFront: '', idCardBack: '', photoSupplement: '',
    storeId: null
  },

  onLoad() {
    // 允许未登录浏览体验表单，storeId 在登录后获取
    this.storeId = app.getStoreId();
    this.setData({ storeId: this.storeId });
    // 读取身份证缓�?
    const idCardImgs = wx.getStorageSync('idCardImgs') || {};
    if (idCardImgs.front) this.setData({ idCardFront: idCardImgs.front });
    if (idCardImgs.back) this.setData({ idCardBack: idCardImgs.back });
  },

  switchTab(e) {
    this.setData({ activeTab: e.currentTarget.dataset.tab });
  },

  // Picker handlers
  onVehicleTypeChange(e) {
    const idx = e.detail.value;
    this.setData({ vehicleTypeIndex: idx, vehicleType: this.data.vehicleTypes[idx] });
  },
  onModelChange(e) {
    const idx = e.detail.value;
    this.setData({ modelIndex: idx, modelType: this.data.modelTypes[idx] });
  },
  onBatteryTypeChange(e) {
    const idx = e.detail.value;
    this.setData({ batteryTypeIndex: idx, batteryType: this.data.batteryTypes[idx] });
  },

  // Input handlers
  onFrameNoInput(e) { this.setData({ frameNo: e.detail.value }); },
  onBatteryCountInput(e) { this.setData({ batteryCount: e.detail.value }); },
  onLeadAcidCountInput(e) { this.setData({ leadAcidCount: e.detail.value }); },
  onLeadAcidPriceInput(e) { this.setData({ leadAcidPrice: e.detail.value }); },
  onLithiumModelInput(e) { this.setData({ lithiumModel: e.detail.value }); },
  onLithiumCountInput(e) { this.setData({ lithiumCount: e.detail.value }); },
  onLithiumPriceInput(e) { this.setData({ lithiumPrice: e.detail.value }); },

  // 选择本地图片
  choosePhoto(e) {
    const field = e.currentTarget.dataset.field;
    const that = this;
    wx.chooseImage({
      count: 1, sizeType: ['compressed'],
      success(res) {
        that.setData({ [field]: res.tempFilePaths[0] });
      }
    });
  },

  // 上传单张图片到服务器（Promise 封装 wx.uploadFile�?
  uploadFileAsync(filePath) {
    return new Promise((resolve, reject) => {
      app.uploadFile({
        url: app.globalData.urlBase + '/upload/file',
        filePath: filePath,
        name: 'file',
        success: (res) => {
          const data = JSON.parse(res.data);
          if (data.code === 0) {
            resolve(data.url || data.data);
          } else {
            reject(new Error(data.msg || '图片上传失败'));
          }
        },
        fail: (err) => {
          reject(err);
        }
      });
    });
  },

  // 提交订单
  submitOrder() {
    // 提交订单需要登录，未登录引导授�?
    if (!app.isLogin()) {
      app.needLogin();
      return;
    }
    // 登录后重新获�?storeId（可能从未登录浏览状态进入）
    this.storeId = app.getStoreId();
    const that = this;
    const { frameNo, vehicleType, modelType, batteryType, batteryCount,
            photoFront, photoSide, photoFrame, photoBattery,
            idCardFront, idCardBack, photoSupplement } = this.data;
    if (!frameNo.trim()) { app.errorTip('请输入车架号'); return; }
    if (!vehicleType) { app.errorTip('请选择车辆类型'); return; }
    if (!modelType) { app.errorTip('请选择具体车型'); return; }
    if (!batteryType) { app.errorTip('请选择电池类型'); return; }
    if (!batteryCount) { app.errorTip('请输入电池数'); return; }
    if (!photoFront) { app.errorTip('请上传正前脸照片'); return; }
    if (!photoSide) { app.errorTip('请上传侧前脸照片'); return; }
    if (!photoFrame) { app.errorTip('请上传车架号照片'); return; }
    if (!photoBattery) { app.errorTip('请上传电池照'); return; }

    app.loading('正在上传图片...');

    // 收集所有需要上传的图片（本地临时路径）
    const uploadTasks = [];
    uploadTasks.push(this.uploadFileAsync(photoFront));
    uploadTasks.push(this.uploadFileAsync(photoSide));
    uploadTasks.push(this.uploadFileAsync(photoFrame));
    uploadTasks.push(this.uploadFileAsync(photoBattery));

    // 身份证和补充材料（非必填，选了才上传）
    if (idCardFront) uploadTasks.push(this.uploadFileAsync(idCardFront));
    if (idCardBack) uploadTasks.push(this.uploadFileAsync(idCardBack));
    if (photoSupplement) uploadTasks.push(this.uploadFileAsync(photoSupplement));

    Promise.all(uploadTasks).then((urls) => {
      // �?个是车辆照片
      const vehiclePhotoUrls = urls.slice(0, 4);
      // 后面的是身份证和补充材料
      const idCardUrls = urls.slice(4);

      const submitData = {
        storeId: that.storeId,
        userId: wx.getStorageSync('storeInfo') ? wx.getStorageSync('storeInfo').userId : 1,
        frameNo, vehicleType, modelType, batteryType,
        batteryCount: parseInt(batteryCount),
        vehiclePhotos: JSON.stringify(vehiclePhotoUrls),
        batteryInfo: JSON.stringify({
          leadAcid4A: { count: parseInt(that.data.leadAcidCount) || 0, price: parseFloat(that.data.leadAcidPrice) || 0 },
          lithium: { model: that.data.lithiumModel, count: parseInt(that.data.lithiumCount) || 0, price: parseFloat(that.data.lithiumPrice) || 0 }
        })
      };

      // 身份证（选了才传�?
      if (idCardFront) submitData.idCardFront = idCardUrls.shift();
      if (idCardBack) submitData.idCardBack = idCardUrls.shift();
      if (photoSupplement) submitData.photoSupplement = idCardUrls.shift();

      app.loading('正在提交订单...');
      app.request({
        url: app.globalData.urlBase + '/storeApp/createOrder',
        method: 'POST', data: submitData,
        header: { 'content-type': 'application/json' },
        timeout: 10000,
        success(res) {
          app.hideLoading();
          if (res.data.code === 0) {
            app.successTip('下单成功');
            setTimeout(() => {
              wx.switchTab({ url: '/pages/order/orderList' });
            }, 1000);
          } else { app.errorTip(res.data.msg); }
        },
        fail() {
          app.hideLoading();
          app.errorTip('提交失败，请重试');
        }
      });
    }).catch((err) => {
      app.hideLoading();
      console.error('图片上传失败:', err);
      app.errorTip('图片上传失败，请重试');
    });
  }
});
