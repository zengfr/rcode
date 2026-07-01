const app = getApp();

Component({
  properties: {
    phoneNumber: {
      type: String,
      value: '400-xxx-xxxx'
    }
  },
  methods: {
    callPhone() {
      app.phoneCalls(this.properties.phoneNumber);
    },
    openCustomerService() {
      wx.openCustomerServiceChat({
        extInfo: { url: '' },
        corpId: '',
        success: () => {},
        fail: () => {
          app.errorTip('客服功能暂不可用');
        }
      });
    }
  }
});
