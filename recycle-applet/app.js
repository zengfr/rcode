App({
    onLaunch() {
        // this.getSetting();
        // this.loginCheck();
    },

    // 带日志的请求封装（页面中通过 app.request(...) 调用）
    request(options) {
        const { url, method, data, header, success, fail, complete } = options;
        console.log(`[API] >>> ${method || 'GET'} ${url}`, data || {});
        wx.request({
            url,
            method,
            data,
            header: header || { 'content-type': 'application/json' },
            success: (res) => {
                console.log(`[API] <<< ${method || 'GET'} ${url}`, res.data);
                success && success(res);
            },
            fail: (err) => {
                console.error(`[API] xxx ${method || 'GET'} ${url}`, err);
                fail && fail(err);
            },
            complete
        });
    },

    // 带日志的上传封装（页面中通过 app.uploadFile(...) 调用）
    uploadFile(options) {
        const { url, filePath, name, formData, success, fail, complete } = options;
        console.log(`[API] >>> UPLOAD ${url}`, { filePath, name, formData });
        wx.uploadFile({
            url,
            filePath,
            name,
            formData,
            success: (res) => {
                console.log(`[API] <<< UPLOAD ${url}`, res.data);
                success && success(res);
            },
            fail: (err) => {
                console.error(`[API] xxx UPLOAD ${url}`, err);
                fail && fail(err);
            },
            complete
        });
    },
// 模拟登录判断角色
loginCheck() {
    // 实际项目：请求后端接口获取身份
    //用户类型：普通用户 回收员 业务员 清运员
    const userType ="业务员";
    this.globalData.role = userType;
  },
  //获取定位
  //判断是否获得了用户地理位置授权
  getSetting: function() {
    let that = this;
    wx.getSetting({
        success: (res) => {
            // 查看位置权限的状态 如果是首次授权(undefined)或者之前拒绝授权(false)            
            if (res.authSetting['scope.userLocation'] == false) {
                //之前拒绝授权(false)
                that.openConfirm()
            } else {
                //如果是首次授权则弹出授权窗口进行授权，如果之前进行了授权，则获取地理位置信息
                that.getLocation()
            }
        }
    })
  },
  openConfirm: function() {
    let that = this;
    wx.showModal({
        content: '检测到您没打开定位权限，是否去设置打开？',
        confirmText: "确认",
        cancelText: "取消",
        success: function(res) {
            console.log(res);
            //点击“确认”时打开设置页面
            if (res.confirm) {
                console.log('用户点击确认')
                wx.openSetting({
                    success: (res) => {
                        that.getLocation()
                    }
                })
            } else {
                console.log('用户点击取消')
            }
        }
    });
  },
  getLocation: function() {
    wx.getLocation({
        type: 'gcj02',
        altitude: true,
        success: function(res) {
          wx.setStorageSync('wx.latitude', res.latitude);
          wx.setStorageSync('wx.longitude', res.longitude);
        },
        fail: function(res) {
          console.log("---未授权---");
          wx.openSetting({})
        },
        complete: function(res) {},
    })
  },

  getDistance: function(lat2,lng2) {
    // lat1用户的纬度
    var lat1 = wx.getStorageSync('wx.latitude');
    // lng1用户的经度
    var lng1 =  wx.getStorageSync('wx.longitude');
    // lat2商家的纬度
    // lng2商家的经度
    var radLat1 = this.Rad(lat1);
    var radLat2 = this.Rad(lat2);
    var a = radLat1 - radLat2;
    var b = this.Rad(lng1) - this.Rad(lng2);
    var s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2) + Math.cos(radLat1) * Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
    s = s * 6378.137;
    s = Math.round(s * 10000) / 10000;
    s = s.toFixed(2) + 'km' //保留两位小数
    return s
  },
  Rad: function(d) { //根据经纬度判断距离
    return d * Math.PI / 180.0;
  },

  //打开地图
  openLocation:function(lat,lng,shopName,address) {
    wx.openLocation({
      latitude:Number(lat),
      longitude:Number(lng),
      scale: 18,
      name:shopName,
      address:address,
      success: function(res) {
        
      },
      fail: function(res) {
        
      },
    })
  },

  //打电话
  phoneCalls: function(phoneNumber) {
    if(phoneNumber){
      wx.makePhoneCall({
        phoneNumber: phoneNumber,
        success: function() {
            console.log("拨打电话成功！");
        },
        fail: function() {
            console.log("拨打电话失败！");
        }
      });
    }else{
      app.errorTip("未填写联系电话！");
    }
  },

  //判断是否实名
  checkRealName() {
    const isRealName = this.globalData.isRealName;
    if (!isRealName) {
      wx.showToast({
        title: "请先完成实名认证",
        icon: "none"
      });
      wx.navigateTo({
        url: "/pages/common/realNameAuth/realNameAuth"
      });
      return;
    }else{return true;}
  },
  //判断是否登录
  isLogin(type) {
    let userInfo = wx.getStorageSync('userInfo');
    if(!userInfo){
      wx.showToast({
        title: '请先登录！',
        icon: 'error',
      });
      setTimeout(function() {
        wx.navigateTo({ url: '/pages/login/login' });
      }, 1000);
      return false;
    }else{
      return true;
    }
  },

  // 退出登录（清除缓存回登录页）
  logout() {
    wx.removeStorageSync('userInfo');
    this.globalData.userInfo = {};
    this.globalData.isRealName = false;
    wx.reLaunch({ url: '/pages/login/login' });
  },
  successTip: function(text){
    wx.showToast({
      title: text,
      icon: 'success',
      duration: 2000
    });
  },
  errorTip: function(text){
    wx.showToast({
      title: text,
      icon: 'error',
      duration: 2000
    });
  },
  Load: function() {
      wx.showLoading({
          title: "加载中",
          mask: "true"
      }), setTimeout(function() {
          wx.hideLoading();
      }, 1e3);
  },
  loading: function() {
    wx.showLoading({
        title: "加载中",
        mask: "true"
    })
  },
  // 全局数据
  globalData: {
    role: '普通用户',
    userInfo: {},
    isRealName: true,
    urlBase: "https://www.opspub.com/r2Api",
    // urlBase: "http://localhost:8092/r2Api",
    idCardImgs: {}
  }
});