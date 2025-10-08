layui.use(['form', 'layer', 'layedit', 'laydate', 'upload'], function () {
    var form = layui.form
    layer = parent.layer === undefined ? layui.layer : top.layer,
        laypage = layui.laypage,
        upload = layui.upload,
        layedit = layui.layedit,
        laydate = layui.laydate,
        $ = layui.jquery;

    //创建一个编辑器
    var editIndex = layedit.build('description', {
        height: '300',
        uploadImage: {
            url: ctx + "main/uploads",
        }
    });

    form.on("select(type)", function (data) {
        window.location.href = ctx + "system/topic/edit?type=" + data.value;
    });

    form.on("submit(subOK)", function (data) {
        layedit.sync(editIndex);
        //弹出loading
        var index = top.layer.msg('数据提交中，请稍候', {icon: 16, time: false, shade: 0.8});
        // 提交信息
        $.post(ctx + "system/topic/editSave", $('#dataform').serializeArray(), function (data) {
            top.layer.close(index);
            top.layer.msg("操作成功！");
            layer.closeAll("iframe");
            //刷新父页面
            parent.location.reload();
        });
        return false;
    });

    //执行一个laydate实例
    lay('.datetime').each(function () {
        laydate.render({
            elem: this //指定元素
            , type: 'date'
        });
    });

    /*图片上传*/
    upload.render({
        elem: '#img_upload',
        url: ctx + "main/uploads",
        accept: 'file',
        exts: 'jpg|png|gif|bmp|jpeg',
        size: 10 * 1024,
        multiple: true,
        before: function (obj) {
            layer.load(2, {shade: [0.1, '#000']});
            obj.preview(function (index, file, result) {
                $("#img_logo").show();
                $("#img_logo").attr('src', result); //图片链接（base64）
            });
        },
        done: function (data) { //上传后的回调
            layer.closeAll('loading'); //关闭loading
            var index = top.layer.msg(data.msg, {shade: 0.3, time: 1000}, function () {
                $('#pic').val(data.url);
                layer.close(index);
            });
        }
    });

    /*视频上传*/
    upload.render({
        elem: '#video_upload',
        url: ctx + "main/uploads",
        accept: 'file',
        exts: 'mp4|flv',
        size: 1024 * 1024,
        multiple: false,
        before: function (obj) {
            layer.load(2, {shade: [0.1, '#000']});
        },
        done: function (data) { //上传后的回调
            layer.closeAll('loading'); //关闭loading
            $(".video_panel").show();
            $("#video_logo").attr('src', $("#pic").val()); //图片链接（base64）
            var index = top.layer.msg(data.msg, {shade: 0.3, time: 1000}, function () {
                $('#video').val(data.url);
                layer.close(index);
            });
        }
    });
});

function showVideo() {
    var videofile = $("#video").val();
    layer.open({
        type: 1,
        title: "",
        area: ['300px', '500px'],
        shade: 0.5,
        shadeClose: true,
        closeBtn: true,
        id: 'LAY_layuipro',
        moveType: 1,
        content: '<video class="video_main" oncontextmenu="return false;" style="width:300px; background-color: #000000; height: 500px" controls="controls" autoplay="autoplay">' +
            '<source src="' + videofile + '" type="video/mp4" />' +
            '</video>',
        success: function () {
            plyr.setup();
        }, cancel: function () {
            if ($(".video_main") != undefined && $(".video_main")[0] != undefined) {
                $(".video_main")[0].pause();
            }
        }
    });
}