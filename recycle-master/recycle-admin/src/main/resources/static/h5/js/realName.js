const userInfo = JSON.parse(localStorage.getItem("wechatUserInfo"));
let gzhOpenId =userInfo.gzhOpenId;
let idCardImgF ="" ,idCardImgZ ="";
$("#avatarImg").prop('src', userInfo.avatar);
$("#nickname").text(userInfo.nickname);

// 1. 身份证正面图片预览
document.getElementById('idFront').addEventListener('change', function(e) {
    const file = e.target.files[0];
    if(file) {
        const url = URL.createObjectURL(file);
        const img = document.getElementById('frontImg');
        img.src = url;
        img.style.display = 'block';
        document.querySelector('#frontBox .upload-text').style.display = 'none';
        uploadFile(file,"idFront");
    }
});

// 2. 身份证反面图片预览
document.getElementById('idBack').addEventListener('change', function(e) {
    const file = e.target.files[0];
    if(file) {
        const url = URL.createObjectURL(file);
        const img = document.getElementById('backImg');
        img.src = url;
        img.style.display = 'block';
        document.querySelector('#backBox .upload-text').style.display = 'none';
        uploadFile(file,"idBack");
    }
});

// 3. 表单提交验证
function submitAuth() {
    const realName = document.getElementById('realName').value.trim();
    const idCard = document.getElementById('idCard').value.trim();
    const phone = document.getElementById('phone').value.trim();

    if(!phone) {
        return showWarningMsg("请输入手机号！");
    }else {
        // 基础正则表达式，匹配中国大陆11位手机号码
        const regex = /^1[3-9]\d{9}$/;
        if(!regex.test(phone)){
            return showWarningMsg("手机号格式错误！");
        }
    }

    // 非空验证
    if(!realName) {return showWarningMsg("请输入真实姓名！");}
    if(!idCard) {return showWarningMsg("请输入身份证号码！");}
    // 身份证格式简单验证
    if(!/^\d{17}[\dXx]$/.test(idCard)) {return showWarningMsg("请输入正确的18位身份证号码！");}
    if(!idCardImgZ) {return showWarningMsg("请上传身份证正面照片！");}
    if(!idCardImgF) {return showWarningMsg("请上传身份证反面照片！");}
    const wxUser ={"id":userInfo.id,"phone":phone,"realName":realName,"idCard":idCard,"idCardImgF":idCardImgF,"idCardImgZ":idCardImgZ};
    saveRealName(wxUser);
}

function saveRealName(wxUser){
    var config = {
        url: "/h5/wxApi/saveRealName",
        type: "post",
        dataType: "json",
        data: wxUser,
        success: function(res) {
            if(res.code ==0){
                showSuccessMsg("实名认证提交成功！等待审核中...");
                setInterval(function () {
                    window.location.href = '/h5/wxApi/penCenter';
                }, 2500);

            }else {
                showErrorMsg(res.msg);
            }
        }
    };
    $.ajax(config);
}

function uploadFile(file,type){
    var formData = new FormData();
    formData.append('file', file);
    $.ajax({
        type: "POST",
        url:  "/h5/upload/"+gzhOpenId,
        data: formData,
        cache: false,
        contentType: false,
        processData: false,
        dataType: 'json',
        success: function(result) {
            if (result.code == 0) {
                if(type == "idBack"){
                    idCardImgF = result.data;
                }else {
                    idCardImgZ = result.data;
                }
            } else {
                showErrorMsg(result.msg);
            }
        },
        error: function(error) {
            showErrorMsg("文件上传失败");
        }
    });
}