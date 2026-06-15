const userInfo = JSON.parse(localStorage.getItem("wechatUserInfo"));
let gzhOpenId =userInfo.gzhOpenId;
let storeImg ="" ,businessLicense ="",longitude ="",latitude ="";
// 打开地图弹窗
function openMap() {
    const backUrl = encodeURIComponent(location.href.split('#')[0]);
    const mapUrl = `https://apis.map.qq.com/tools/locpicker?search=1&type=1&backurl=${backUrl}&key=${$("#mapKey").val()}&referer=myh5`;
    document.getElementById("mapFrame").src = mapUrl;
    document.getElementById("mask").style.display = "block";
    setTimeout(() => {
        document.getElementById("popup").classList.add("show");
    }, 10);
}

// 关闭弹窗
function closeMap() {
    document.getElementById("popup").classList.remove("show");
    setTimeout(() => {
        document.getElementById("mask").style.display = "none";
        document.getElementById("mapFrame").src = "";
    }, 300);
}

// 监听地址选择
window.addEventListener("message", function (e) {
    try {
        const data = typeof e.data === "string" ? JSON.parse(e.data) : e.data;
        if (data && data.latlng) {
            // 名称：data.poiname
            // 地址：data.poiaddress
            // 纬度：data.latlng.lat
            // 经度：data.latlng.lng
            longitude = data.latlng.lng;
            latitude = data.latlng.lat;
            $("address").val(data.poiaddress);
            $("longitude").val(data.latlng.lng);//经度
            $("latitude").val(data.latlng.lat);//纬度
            closeMap();
        }

    } catch (err) {
        console.log("解析地址失败", err);
    }
}, false);

$(function () {

    // 图片上传预览
    function previewImage(input, previewDom,type) {
        input.change(function () {
            let file = this.files[0];
            if (file) {
                let reader = new FileReader();
                reader.onload = function (e) {
                    previewDom.attr('src', e.target.result).show();
                    previewDom.siblings('.icon').hide();
                }
                reader.readAsDataURL(file);
                uploadFile(file,type);
            }
        });
    }

    // 绑定图片预览
    previewImage($("#storeImg"), $("#storeImgPreview"),"storeImg");
    previewImage($("#businessLicense"), $("#businessLicensePreview"),"");

    // 注册表单提交验证
    $("#registerForm").submit(function (e) {
        e.preventDefault();
        let storeName = $("#storeName").val().trim();
        let address = $("#address").val().trim();
        let contactPhone = $("#contactPhone").val().trim();
        let contactName = $("#contactName").val().trim();
        let idCard = $("#idCard").val().trim();

        // 基础非空验证
        if (!storeName) {
            return showWarningMsg("请输入门店名称");
        }
        if (!address) {
            return showWarningMsg("请输入门店位置");
        }
        if (!contactPhone) {
            return showWarningMsg("请输入联系电话");
        }
        if (!contactName) {
            return showWarningMsg("请输入联系人");
        }

        if (!storeImg) {
            return showWarningMsg("请上传门店图片");
        }
        if (!businessLicense) {
            return showWarningMsg("请上传营业执照");
        }

        const storeInfo ={"gzhOpenId":gzhOpenId,"storeName":storeName,"storeImg":storeImg,"brandName":brandName
            ,"address":address
            ,"latitude":latitude
            ,"latitude":latitude
            ,"contactName":contactName
            ,"contactPhone":contactPhone
            ,"businessLicense":businessLicense

        };
        saveStoreInfo(storeInfo);

    });

});


function saveStoreInfo(storeInfo){
    var config = {
        url: "/h5/store/saveStoreInfo",
        type: "post",
        dataType: "json",
        data: storeInfo,
        success: function(res) {
            if(res.code ==0){
                showSuccessMsg("提交成功！等待审核中...");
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
                if(type == "storeImg"){
                    storeImg = result.data;
                }else {
                    businessLicense = result.data;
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