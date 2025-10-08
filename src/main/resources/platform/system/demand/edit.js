layui.use(['form', 'layer', 'layedit', 'laydate', 'upload'], function () {
    var form = layui.form
    layer = parent.layer === undefined ? layui.layer : top.layer,
        laypage = layui.laypage,
        upload = layui.upload,
        layedit = layui.layedit,
        laydate = layui.laydate,
        $ = layui.jquery;

    //创建一个编辑器
    var editIndex = layedit.build('content', {
        height: '300',
        uploadImage: {
            url: ctx + "main/uploads",
        }
    });

    form.on("select(pid)", function (data) {
         $("#cropsname").val(data.elem[data.elem.selectedIndex].text);
         $("#demandname").val(data.elem[data.elem.selectedIndex].text);
    });

    $(function () {
        // $.ajax({
        //     type: 'post',
        //     url: ctx + "system/boardIndustry/list",
        //     data: {"isshow": 0},
        //     dataType: 'json',
        //     success: function (data) {
        //
        //         $("#pid").html("<option value=''>请选择品种</option>");
        //         $.each(data.rows, function (key, val) {
        //             var option = $("<option>").val(val.id).text(val.name);
        //             $("#pid").append(option);
        //         });
        //
        //         $("#pid").find("option[value="+ pid +"]").prop("selected", true);
        //         form.render('select');
        //     }
        // });
    });

    form.on("submit(subOK)", function (data) {
        layedit.sync(editIndex);
        //弹出loading
        var index = top.layer.msg('数据提交中，请稍候', {icon: 16, time: false, shade: 0.8});
        // 提交信息
        $.post(ctx + "system/demand/editSave", $('#dataform').serializeArray(), function (data) {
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
                $('#images').val(data.url);
                layer.close(index);
            });
        }
    });
});