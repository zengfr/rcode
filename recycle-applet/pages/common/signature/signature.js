Page({
  data: {
    isDrawing: false
  },

  onLoad(options) {
    this.initCanvas();
  },

  // 初始化画布
  initCanvas() {
    const systemInfo = wx.getSystemInfoSync();
    const dpr = systemInfo.pixelRatio;
    const query = wx.createSelectorQuery();

    query.select('#signatureCanvas')
      .fields({ node: true, size: true })
      .exec((res) => {
        if (!res || !res[0]) {
          console.error('获取画布节点失败');
          return;
        }

        const canvas = res[0].node;
        const ctx = canvas.getContext('2d');

        // 使用 CSS 布局的实际尺寸（与 WXSS 中的 300rpx 对应）
        const displayWidth = res[0].width;
        const displayHeight = res[0].height;

        // 设置画布物理像素尺寸（保证清晰度）
        canvas.width = displayWidth * dpr;
        canvas.height = displayHeight * dpr;
        ctx.scale(dpr, dpr);

        // 初始化画笔样式
        ctx.strokeStyle = '#333333';
        ctx.lineWidth = 3;
        ctx.lineCap = 'round';
        ctx.lineJoin = 'round';

        // 关键：ctx/canvas 存储在实例上，不放入 data（原生对象不可序列化）
        this.ctx = ctx;
        this.canvas = canvas;
        this.canvasWidth = displayWidth;
        this.canvasHeight = displayHeight;
        this.dpr = dpr;
      });
  },

  // 触摸开始（使用 catch 阻止事件冒泡）
  touchStart(e) {
    if (!this.ctx) return;
    this.data.isDrawing = true;

    const point = e.touches[0];
    this.ctx.beginPath();
    this.ctx.moveTo(point.x, point.y);

    // 先画一个点，解决点击不出痕迹的问题
    this.ctx.lineTo(point.x + 0.1, point.y + 0.1);
    this.ctx.stroke();
  },

  // 触摸移动
  touchMove(e) {
    if (!this.data.isDrawing || !this.ctx) return;

    const point = e.touches[0];
    this.ctx.lineTo(point.x, point.y);
    this.ctx.stroke();
  },

  // 触摸结束
  touchEnd() {
    this.data.isDrawing = false;
  },

  // 清空签名
  resetSignature() {
    if (!this.ctx) return;
    this.ctx.clearRect(0, 0, this.canvasWidth, this.canvasHeight);
  },

  // 确认签名
  confirmSignature() {
    if (!this.canvas) {
      wx.showToast({ title: "画布未初始化", icon: "none" });
      return;
    }

    wx.canvasToTempFilePath({
      canvas: this.canvas,
      x: 0,
      y: 0,
      width: this.canvasWidth,
      height: this.canvasHeight,
      destWidth: this.canvasWidth * this.dpr,
      destHeight: this.canvasHeight * this.dpr,
      success: (res) => {
        wx.setStorageSync("signatureImg", res.tempFilePath);
        wx.showToast({ title: "签名成功", icon: "success" });
        setTimeout(() => {
          wx.navigateBack();
        }, 1000);
      },
      fail: (err) => {
        console.error("签名保存失败:", err);
        wx.showToast({ title: "签名保存失败", icon: "none" });
      }
    });
  }
});