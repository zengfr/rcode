
$(function() {
    //初始化页面时验证是否记住了密码
    if ($.cookie("rememberme") == "true") {
        $("#rememberme").attr("checked", true);
        $("#username").val($.cookie("username"));
        $("#password").val($.cookie("pwd"));
    }
    validateKickout();
    $('.imgcode').click(function() {
        var url = ctx + "captcha/captchaImage?type=" + captchaType + "&s=" + Math.random();
        $(".imgcode").attr("src", url);
    });
});

document.addEventListener('keydown', function(event) {
    if (event.key === 'Enter' || event.keyCode === 13) { // 检查是否按下Enter键
        $('.login-btn').click();
    }
});

$('.login-btn').click(function() {
    var username = $.common.trim($("#username").val());
    var password = $.common.trim($("#password").val());
    var validateCode = $("input[name='validateCode']").val();
    var rememberMe = $("input[name='rememberme']").is(':checked');
    if($.common.isEmpty(username)) {
        $.modal.msgWarning("请输入您的登录账号");
        return false;
    }
    if($.common.isEmpty(password) ) {
        $.modal.msgWarning("请输入登录密码");
        return false;
    }
    if($.common.isEmpty(validateCode) && captchaEnabled) {
        $.modal.msgWarning("请输入您的验证码");
        return false;
    }

    $.modal.loading($("#btnSubmit").data("loading"));
    saveUserInfo(username,password,rememberMe);
    $.ajax({
        type: "post",
        url: ctx + "ajaxLogin",
        data: {
            "username": username,
            "password": password,
            "validateCode": validateCode,
            "rememberMe": rememberMe
        },
        success: function(r) {
            if (r.code == web_status.SUCCESS) {
                location.href = ctx + 'index';
            } else {
                $('.imgcode').click();
                $(".code").val("");
                $.modal.msg(r.msg);
            }
            $.modal.closeLoading();
        }
    });
});
//保存用户信息
function saveUserInfo(username,pwd,rememberMe) {
    if (rememberMe) {
        $.cookie("rememberme", "true", { expires: 90 }); // 存储一个带90天期限的 cookie
        $.cookie("username", username, { expires: 90 }); // 存储一个带90天期限的 cookie
        $.cookie("pwd", pwd, { expires: 90 }); // 存储一个带90天期限的 cookie
    }else {
        $.cookie("rememberme", "false", { expires: -1 });
        $.cookie("username", '', { expires: -1 });
        $.cookie("pwd", '', { expires: -1 });
    }
}

function validateKickout() {
    if (getParam("kickout") == 1) {
        layer.alert("<font color='red'>您已在别处登录，请您修改密码或重新登录</font>", {
            icon: 0,
            title: "系统提示"
        },
        function(index) {
            //关闭弹窗
            layer.close(index);
            if (top != self) {
                top.location = self.location;
            } else {
                var url = location.search;
                if (url) {
                    var oldUrl = window.location.href;
                    var newUrl = oldUrl.substring(0, oldUrl.indexOf('?'));
                    self.location = newUrl;
                }
            }
        });
    }
}

function getParam(paramName) {
    var reg = new RegExp("(^|&)" + paramName + "=([^&]*)(&|$)");
    var r = window.location.search.substr(1).match(reg);
    if (r != null) return decodeURI(r[2]);
    return null;
}