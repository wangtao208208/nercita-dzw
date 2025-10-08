layui.use(['form', 'layer', 'layedit', 'laydate', 'upload'], function () {
    var form = layui.form
    layer = parent.layer === undefined ? layui.layer : top.layer,
        laypage = layui.laypage,
        upload = layui.upload,
        layedit = layui.layedit,
        laydate = layui.laydate,
        $ = layui.jquery;

    //用于同步编辑器内容到textarea
    layedit.sync(editIndex);

    form.on("submit(subOK)", function (data) {
        //弹出loading
        var index = top.layer.msg('数据提交中，请稍候', {icon: 16, time: false, shade: 0.8});
        // 提交信息
        $.post(ctx + "notice/editSave", {
            noticeTitle: $("#noticeTitle").val(),
            noticeContent: layedit.getContent(editIndex),
            createTime: $("#createTime").val(),
            noticeType: $("#noticeType").val(),
            noticeId: $("#noticeId").val()
        }, function (data) {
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

    //创建一个编辑器
    var editIndex = layedit.build('noticeContent', {
        height: 500,
        uploadImage: {
            url: "../../json/newsImg.json"
        }
    });
});