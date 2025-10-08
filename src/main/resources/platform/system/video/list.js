layui.use(['form', 'layer', 'laydate', 'table', 'laytpl'], function () {
    var form = layui.form,
        layer = parent.layer === undefined ? layui.layer : top.layer,
        $ = layui.jquery,
        laydate = layui.laydate,
        laytpl = layui.laytpl,
        table = layui.table;

    //列表数据
    var tableIns = table.render({
        elem: '#list',
        url: ctx + 'system/video/list',
        cellMinWidth: 60,	//全局定义常规单元格的最小宽度，layui 2.2.1 新增
        page: true,
        id: "listTable",
        cols: [[
            {title: '序号', type: 'numbers'},
            {field: 'pics', width: 130, title: '封面图', align: "center", templet: '#pic'},
            {field: 'title', title: '标题', align: "left"},
            {field: 'readcount', width: 80, title: '浏览量', align: 'center'},
            {field: 'likecount', width: 80, title: '点赞量', align: 'center'},
            {field: 'replycount', width: 80, title: '评论量', align: 'center'},
            {field: 'createdate', width: 180, title: '发布时间', align: 'center'},
            {
                field: 'status', width: 120, title: '状态', align: 'center', templet: function (d) {
                    if (d.status == 0) {
                        return '<span style="color:#ff9f26"><i class=\'fa fa-clock-o\'></i>&nbsp;待审核</span>';
                    } else if (d.status == 1) {
                        return '<span style="color:#2cb861"><i class="fa fa-check-circle-o"></i>&nbsp;审核通过</span>';
                    } else if (d.status == 2) {
                        return '<span style="color:#ff5b47"><i class=\"fa fa-close\"></i>&nbsp;审核不通过</span>';
                    } else {
                        return '';
                    }
                }
            },
            {title: '操作', width: 150, templet: '#operation', fixed: "right", align: "center"}
        ]]
    });

    //搜索
    $(".search_btn").on("click", function () {
        table.reload("listTable", {
            page: {
                curr: 1 //重新从第 1 页开始
            },
            where: {
                title: $("#title").val(),  //搜索的关键字
                status: $("#status").val()   //搜索的关键字
            }
        });
    });

    //添加/修改
    function edit(data) {
        var op = "添加";
        var editUrl = ctx + "system/video/edit";
        if (data != null) {
            editUrl += "/" + data.id;
            op = "修改";
        }
        var index = layui.layer.open({
            title: op,
            type: 2,
            content: editUrl,
            success: function (layero, index) {
                setTimeout(function () {
                    layui.layer.tips('点击此处返回列表', '.layui-layer-setwin .layui-layer-close', {
                        tips: [3, '#17be30'],
                    });
                }, 500);
            }
        });
        layui.layer.full(index);
        //改变窗口大小时，重置弹窗的宽高，防止超出可视区域
        $(window).on("resize", function () {
            layui.layer.full(index);
        });
    }

    // 添加按钮
    $(".add_btn").click(function () {
        edit();
    })

    // 批量删除
    $(".delAll_btn").click(function () {
        var checkStatus = table.checkStatus('listTable'),
            data = checkStatus.data,
            ids = [];
        if (data.length > 0) {
            for (var i in data) {
                ids.push(data[i].id);
            }
            console.log(ids);
            layer.confirm('确定删除选中的数据？', {icon: 3, title: '提示信息'}, function (index) {
                $.post(ctx + "system/video/remove", {
                    ids: ids.join(',')  //将需要删除的id作为参数传入
                }, function (data) {
                    top.layer.msg(data.msg, {shade: 0.3, time: 1000}, function () {
                        tableIns.reload();
                        layer.close(index);
                    });
                })
            })
        } else {
            layer.msg("请选择需要删除的数据");
        }
    });

    //列表操作
    table.on('tool(list)', function (obj) {
        var layEvent = obj.event,
            data = obj.data;

        if (layEvent === 'edit') { //编辑
            edit(data);
        } else if (layEvent === 'detail') {
            var editUrl = ctx + "system/video/detail/" + data.id;
            var index = layui.layer.open({
                title: "详情",
                type: 2,
                content: editUrl,
                success: function (layero, index) {
                    setTimeout(function () {
                        layui.layer.tips('点击此处返回列表', '.layui-layer-setwin .layui-layer-close', {
                            tips: [3, '#17be30'],
                        });
                    }, 500);
                }
            });
            layui.layer.full(index);
            //改变窗口大小时，重置弹窗的宽高，防止超出可视区域
            $(window).on("resize", function () {
                layui.layer.full(index);
            });
        } else if (layEvent === 'del') { //删除
            layer.confirm('确定删除此数据？', {icon: 3, title: '提示信息'}, function (index) {
                $.post(ctx + "system/video/remove", {
                    ids: data.id  //将需要删除的id作为参数传入
                }, function (data) {
                    top.layer.msg(data.msg, {shade: 0.3, time: 1000}, function () {
                        tableIns.reload();
                        layer.close(index);
                    });
                });
            });
        }
    });
});

function showVideo(videofile) {
    top.layer.open({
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
            if (layui.jquery(".video_main") != undefined && layui.jquery(".video_main")[0] != undefined) {
                layui.jquery(".video_main")[0].pause();
            }
        }
    });
}