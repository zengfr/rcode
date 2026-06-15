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
    // 模拟获取实名信息，实际项目从缓存/后台获取
    const realName = wx.getStorageSync("realName") || "张三";
    const idCardNo = wx.getStorageSync("idCardNo") || "110101199001011234";
    this.setData({
      realName,
      idCardNo
    });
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
    const { selectedRecycleTypes } = this.data;

    // 校验必填项
    if (!formData.phone) {
      wx.showToast({ title: "请输入联系电话", icon: "none" });
      return;
    }
    if (selectedRecycleTypes.length === 0) {
      wx.showToast({ title: "请选择擅长回收品类", icon: "none" });
      return;
    }

    // 模拟提交申请
    wx.showLoading({ title: "申请提交中..." });
    setTimeout(() => {
      wx.hideLoading();
      wx.showToast({ title: "回收员申请提交成功，等待审核", icon: "success" });
      // 返回上一页
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }, 2000);
  }
});