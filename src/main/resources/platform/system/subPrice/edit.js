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

    form.on('select(ptitle)', function (data) {
        gettitles(data.value);
    });

    function gettitles(ptitle){
        $.ajax({
            type: 'post',
            url: ctx + "system/subPrice/typeList",
            data: {"ptitle": ptitle},
            dataType: 'json',
            success: function (data) {

                $("#title").html("<option value=''>请选择品种</option>");
                $.each(data, function (key, val) {
                    var option = $("<option>").val(val).text(val);
                    $("#title").append(option);
                });

                $("#title").find("option[value='"+ title +"']").prop("selected", true);
                form.render('select');
            }
        });
    }

    $(function () {
        gettitles(ptitle);
    });

    form.on("submit(subOK)", function (data) {
        layedit.sync(editIndex);
        //弹出loading
        var index = top.layer.msg('数据提交中，请稍候', {icon: 16, time: false, shade: 0.8});
        // 提交信息
        $.post(ctx + "system/subPrice/editSave", $('#dataform').serializeArray(), function (data) {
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
});