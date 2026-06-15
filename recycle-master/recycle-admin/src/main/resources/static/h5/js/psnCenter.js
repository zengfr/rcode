const userInfo = JSON.parse(localStorage.getItem("wechatUserInfo"));
let gzhOpenId =userInfo.gzhOpenId;

$("#avatarImg").prop('src', userInfo.avatar);
$("#nickname").text(userInfo.nickname);

if(gzhOpenId){
    getWxUser();
}

function getWxUser() {
    let config = {
        url: "/h5/wxApi/getWxUser/"+userInfo.id,
        type: "get",
        dataType: "json",
        data: {},
        success: function(res) {
            console.log(res.data);
            let wxUser = res.data;
            $("#avatar").prop('src', wxUser.avatar);
            $("#nickname").html(wxUser.nickname);
            $("#phone").html(wxUser.phone);
            let isRealAuth = wxUser.isRealAuth;
            if(isRealAuth === '未认证'){
                $(".wait-auth").css({
                    "display": "flex"
                });
                const modal = document.getElementById('authModal');
                modal.style.display = 'flex';
                // 禁止页面滚动（强制认证）
                document.body.style.overflow = 'hidden';
            }else if(isRealAuth === '待审核'){
                $(".wait-check").css({
                    "display": "flex"
                });
            }else {
                $(".auth-success").css({
                    "display": "flex"
                });
            }
        }
    };
    $.ajax(config);
}


