$(function() {
    $('.clean-btn').click(function() {
        localStorage.removeItem("wechatUserInfo");
        window.location.href = window.location.href;
    });
    getWxConfig();
});

function getWxConfig(){
    $.ajax({
        url: '/h5/wxApi/getSignData',
        data: {"url": window.location.href.split('#')[0]},
        method: 'post',
        success(res) {
            var configData = res.data;
            if (res.code == 0) {
                wx.config({
                    debug: false,
                    appId: configData.appId, //appId通过微信服务号后台查看
                    timestamp: configData.timestamp, //生成签名的时间戳
                    nonceStr: configData.nonceStr, //生成签名的随机字符串
                    signature: configData.signature, //签名
                    jsApiList: [
                        'checkJsApi',
                        'updateAppMessageShareData',
                        'updateTimelineShareData',
                        'onMenuShareAppMessage', // 旧的接口，即将废弃(网上说是要把旧接口也填上去，不然注册会失败)
                        'onMenuShareTimeline', // 旧的接口，即将废弃
                        'onMenuShareQQ', // 旧接口，分享给QQ好友
                        'onMenuShareQZone' // 旧接口，分享到QQ空间
                    ] // 必填，需要使用的JS接口列表，所有JS接口列表见附录2
                });
                shareOpt();
                // 配置失败的回调
                wx.error(function(res) {
                    console.log('微信配置错误:', res);
                });
            }
        },
    })
}


function shareOpt(){
    let pageUrl= window.location.href.split('#')[0];
    let shareTitle = "收立宝";
    let describe = $("#describe").val();
    let webUrl  = window.location.origin;
    let shareImg = webUrl+$('#shareImg').val();
    if(webUrl.includes("voteDetail")){shareImg = $('#shareImg').val();}
    wx.ready(function() {
        // 分享给朋友
        wx.updateAppMessageShareData({
            title: shareTitle, // 分享标题
            desc: describe, // 分享描述
            link: pageUrl, // 分享链接，必须与当前页面对应的公众号 JS 接口安全域名一致
            imgUrl: shareImg, // 分享图标
            success: function(res) {
                // 分享成功后的回调函数
            },
        });
        // 分享给朋友圈
        wx.updateTimelineShareData({
            title: shareTitle, // 分享标题
            desc: describe, // 分享描述
            link: pageUrl, // 分享链接，必须与当前页面对应的公众号 JS 接口安全域名一致
            imgUrl: shareImg, // 分享图标
            success: function(res) {
                // 分享成功后的回调函数
            },
        });
        wx.onMenuShareTimeline({
            title: shareTitle, // 分享标题
            desc: describe, // 分享描述
            link: pageUrl, // 分享链接，该链接域名或路径必须与当前页面对应的公众号JS安全域名一致
            imgUrl: shareImg, // 分享图标
            success: function () {
                // 用户点击了分享后执行的回调函数
            },
        });
        //分享给朋友
        wx.onMenuShareAppMessage({
            title: shareTitle, // 分享标题
            desc: describe, // 分享描述
            link: pageUrl, // 分享链接，该链接域名或路径必须与当前页面对应的公众号JS安全域名一致
            imgUrl: shareImg, // 分享图标
            success: function () {

            }
        });
    });
}