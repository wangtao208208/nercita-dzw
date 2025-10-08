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
        url: ctx + 'system/topic/list',
        cellMinWidth: 60,	//全局定义常规单元格的最小宽度，layui 2.2.1 新增
        page: true,
        id: "listTable",
        cols: [[
            {title: '序号', type: 'numbers'},
            {field: 'pic', width: 130, title: '封面图', align: "center", templet: '#pic'},
            {
                width: 120, title: '类型', align: 'center', templet: function (d) {
                    if (d.type == 0) {
                        return '<span style="color:#23b443"><i class="fa fa-file-text"></i>&nbsp;文章</span>';
                    } else if (d.type == 1) {
                        return '<span style="color:#2386ff"><i class=\"fa fa-list\"></i>&nbsp;专题</span>';
                    } else if (d.type == 2) {
                        return '<span style="color:#2cb8a8"><i class="fa fa-video-camera"></i>&nbsp;视频</span>';
                    } else if (d.type == 3) {
                        return '<span style="color:#b66276"><i class=\"fa fa-link\"></i>&nbsp;外链</span>';
                    } else {
                        return '';
                    }
                }
            },
            {field: 'title', title: '标题', align: "left"},
            {field: 'clickNum', width: 80, title: '浏览量', align: 'center'},
            {field: 'createtime', width: 180, title: '发布时间', align: 'center'},
            {
                field: 'enable', width: 120, title: '状态', align: 'center', templet: function (d) {
                    if (d.enable == 1) {
                        return '<span style="color:#2cb861"><i class="fa fa-check-circle-o"></i>&nbsp;启用</span>';
                    } else if (d.enable == 0) {
                        return '<span style="color:#ff5b47"><i class=\"fa fa-close\"></i>&nbsp;禁用</span>';
                    } else {
                        return '';
                    }
                }
            },
            {title: '操作', width: 220, templet: '#operation', fixed: "right", align: "right"}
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
        var editUrl = ctx + "system/topic/edit";
        if (data != null) {
            editUrl += "/" + data.id + "?type=" + data.type;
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
                $.post(ctx + "system/topic/remove", {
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
            var editUrl = ctx + "system/topic/detail/" + data.id + "?type=" + data.type;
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
                $.post(ctx + "system/topic/remove", {
                    ids: data.id  //将需要删除的id作为参数传入
                }, function (data) {
                    top.layer.msg(data.msg, {shade: 0.3, time: 1000}, function () {
                        tableIns.reload();
                        layer.close(index);
                    });
                });
            });
        } else if (layEvent === 'list') { //专题
            window.location.href = ctx + "system/baseinfos?typeid=" + data.id+"&source=topic";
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