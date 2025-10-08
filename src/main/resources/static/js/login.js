layui.use(['form', 'layer', 'jquery'], function () {
    var form = layui.form,
        layer = parent.layer === undefined ? layui.layer : top.layer
    $ = layui.jquery;

    //登录按钮
    form.on("submit(login)", function (data) {
        login();
        return false;
    })

    //表单输入效果
    $(".loginBody .input-item").click(function (e) {
        e.stopPropagation();
        $(this).addClass("layui-input-focus").find(".layui-input").focus();
    })
    $(".loginBody .layui-form-item .layui-input").focus(function () {
        $(this).parent().addClass("layui-input-focus");
    })
    $(".loginBody .layui-form-item .layui-input").blur(function () {
        $(this).parent().removeClass("layui-input-focus");
        if ($(this).val() != '') {
            $(this).parent().addClass("layui-input-active");
        } else {
            $(this).parent().removeClass("layui-input-active");
        }
    })
});

//登陆验证
function login() {
    layer.msg("正在验证登录，请稍后...", {icon: 16, shade: 0.5, shadeClose: false, time:false});
    $(".layui-btn").text("登录中...").attr("disabled", "disabled").addClass("layui-disabled");
    var username = $.common.trim($("input[name='username']").val());
    var password = $.common.trim($("input[name='password']").val());
    var validateCode = $("input[name='validateCode']").val();
    var rememberMe = $("input[name='rememberMe']").is(':checked');
    $.ajax({
        type: "post",
        url: ctx + "login",
        data: {
            "username": username,
            "password": password,
            "validateCode": validateCode,
            "rememberMe": rememberMe
        },
        success: function (r) {
            if (r.code == 0) {
                location.href = ctx + 'system';
            } else {
                $.modal.closeLoading();
                $('.imgcode').click();
                $("input[name='validateCode']").val("");
                layer.msg("登录失败：" + r.msg, {icon: 5, shade: 0.5, shadeClose: true, time: 2000});
                $(".layui-btn").text("登录").removeAttr("disabled").removeClass("layui-disabled");
            }
        }
    });
}

$(function () {
    $('.imgcode').click(function () {
        var url = ctx + "captcha/captchaImage?type=" + captchaType + "&s=" + Math.random();
        $(".imgcode").attr("src", url);
    });

    $('#rem').mouseover(function () {
        remebermetip();
    });
});

function codetip() {
    layer.tips('点击刷新验证码', '.imgcode', {
        tips: [1, '#17be30'],
        time: 1000
    });
}

function remebermetip() {
    layer.tips('勾选后保持登录1个月', '.layui-form-checkbox', {
        tips: [2, '#17be30'],
        time: 3000
    });
}