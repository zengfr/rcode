Page({
  data: {
    ctx: null, // 画布上下文
    isDrawing: false, // 是否正在绘制
    canvasWidth: 0, // 画布宽度
    canvasHeight: 0 // 画布高度
  },

  onLoad(options) {
    // 获取系统信息，初始化画布
    this.initCanvas();
  },

  // 初始化画布
  initCanvas() {
    const systemInfo = wx.getSystemInfoSync();
    const canvasWidth = systemInfo.windowWidth - 30;
    const canvasHeight = 200;

    this.setData({
      canvasWidth,
      canvasHeight
    });

    // 获取画布上下文
    const query = wx.createSelectorQuery();
    query.select('#signatureCanvas')
      .fields({ node: true, size: true })
      .exec((res) => {
        const canvas = res[0].node;
        const ctx = canvas.getContext('2d');
        // 设置画布尺寸
        const dpr = systemInfo.pixelRatio;
        canvas.width = res[0].width * dpr;
        canvas.height = res[0].height * dpr;
        ctx.scale(dpr, dpr);

        // 初始化画笔样式
        ctx.strokeStyle = '#333333';
        ctx.lineWidth = 3;
        ctx.lineCap = 'round';
        ctx.lineJoin = 'round';
        this.setData({
          ctx
        });
      });
  },

  // 触摸开始
  touchStart(e) {
    this.setData({ isDrawing: true });
    const { ctx } = this.data;
    const x = e.touches[0].x;
    const y = e.touches[0].y;
    // 开始绘制路径
    ctx.beginPath();
    ctx.moveTo(x, y);
  },

  // 触摸移动
  touchMove(e) {
    if (!this.data.isDrawing) return;
    const { ctx } = this.data;
    const x = e.touches[0].x;
    const y = e.touches[0].y;
    // 绘制线条
    ctx.lineTo(x, y);
    ctx.stroke();
  },

  // 触摸结束
  touchEnd() {
    this.setData({ isDrawing: false });
  },

  // 清空签名
  resetSignature() {
    const { ctx, canvasWidth, canvasHeight } = this.data;
    // 清空画布
    ctx.clearRect(0, 0, canvasWidth, canvasHeight);
  },

  // 确认签名
  confirmSignature() {
    const query = wx.createSelectorQuery();
    query.select('#signatureCanvas')
      .fields({ node: true, size: true })
      .exec((res) => {
        const canvas = res[0].node;
        // 将画布转为临时图片
        wx.canvasToTempFilePath({
          canvas: canvas,
          x: 0,
          y: 0,
          width: this.data.canvasWidth,
          height: this.data.canvasHeight,
          destWidth: this.data.canvasWidth,
          destHeight: this.data.canvasHeight,
          success: (res) => {
            // 缓存签名图片
            wx.setStorageSync("signatureImg", res.tempFilePath);
            wx.showToast({ title: "签名成功", icon: "success" });
            // 返回下单页面
            setTimeout(() => {
              wx.navigateBack();
            }, 1000);
          },
          fail: () => {
            wx.showToast({ title: "签名保存失败", icon: "none" });
          }
        });
      });
  }
});