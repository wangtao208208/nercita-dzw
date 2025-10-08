layui.use(['form', 'layer', 'laydate', 'table', 'laytpl'], function () {
    var form = layui.form,
        layer = parent.layer === undefined ? layui.layer : top.layer,
        $ = layui.jquery,
        laydate = layui.laydate,
        laytpl = layui.laytpl,
        table = layui.table;

    //icon动画
    $(".panel a").hover(function () {
        $(this).find(".fa").addClass("layui-anim-scaleSpring");
    }, function () {
        $(this).find(".fa").removeClass("layui-anim-scaleSpring");
    });
    $(".panel a").click(function () {
        parent.addTab($(this));
    });


    // 通知通告列表数据
    table.render({
        elem: '#list_tz',
        url: ctx + 'notice/list?noticeType=1',
        cellMinWidth: 60,	//全局定义常规单元格的最小宽度，layui 2.2.1 新增
        page: false,
        limit: 7,
        id: "listTable_tz",
        cols: [[
            {title: '', align: "left", templet: '#detail'},
            {field: 'createTime', title: '', align: 'right', templet: '<div>{{ format(d.createTime,"yyyy-MM-dd")}}</div>', width: 110}
        ]],
        done: function (res, curr, count) {
            $('#notice thead').css({'display': 'none'});
            $('#notice .layui-border-box').css({'border': 'none'});
            $('#notice .layui-table td').css({'border': 'none', 'border-bottom': '#e6e6e6 solid 1px'});
            $('#notice .layui-table-header').css({'display': 'none'});
        }
    });

    // 列表数据
    table.render({
        elem: '#list_zc',
        url: ctx + 'notice/list?noticeType=2',
        cellMinWidth: 60,	//全局定义常规单元格的最小宽度，layui 2.2.1 新增
        page: false,
        limit: 7,
        id: "listTable_cz",
        cols: [[
            {title: '', align: "left", templet: '#detail'},
            {field: 'createTime', title: '', align: 'right', templet: '<div>{{ format(d.createTime,"yyyy-MM-dd")}}</div>', width: 110}
        ]],
        done: function (res, curr, count) {
            $('#notice thead').css({'display': 'none'});
            $('#notice .layui-border-box').css({'border': 'none'});
            $('#notice .layui-table td').css({'border': 'none', 'border-bottom': '#e6e6e6 solid 1px'});
            $('#notice .layui-table-header').css({'display': 'none'});
        }
    });

    //列表操作
    table.on('tool(list_tz)', function (obj) {
        detail(obj);
    });
    table.on('tool(list_zc)', function (obj) {
        detail(obj);
    });

    function detail(obj) {
        var layEvent = obj.event,
            data = obj.data;

        if (layEvent === 'detail') {
            var editUrl = ctx + "notice/detail/" + data.noticeId;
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
        }
    }
});
