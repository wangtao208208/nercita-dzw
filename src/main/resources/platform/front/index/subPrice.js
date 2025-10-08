// 查询数据
function selectData() {
    $("#list").html('<td colspan="4"><div class="loader"><span></span><span></span><span></span><span></span></div></td>');
    $.ajax({
            type: "post",
            url: ctx + "subPrice/list",
            data: {
                "pageNum": pageNum, "pageSize": 15
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<tr data-index="0" class="">' +
                            '<td data-field="id" data-key="1-0-0" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-0">' + v.title + '</div>' +
                            '</td>' +
                            '<td data-field="username" data-key="1-0-1" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-1" style="color: red;">' + v.price + v.unit + '</div>' +
                            '</td>' +
                            '<td data-field="city" data-key="1-0-3" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-3">' + Format(v.createdate, 'yyyy-MM-dd') + '</div>' +
                            '</td>' +
                            '<td data-field="sign" data-key="1-0-4" data-minwidth="100" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-4">' + v.address + '</div>' +
                            '</td>' +
                            '</tr>';
                        $("#list").append(li);
                    }
                }
                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.total, theme: '#ff721f', curr: pageNum, limit: 15,
                        layout: ['count', 'prev', 'page', 'next', 'skip'],
                        jump: function (obj, first) {
                            if (!first) {
                                getPage(obj.curr);
                            }
                        }
                    });
                });
            }
        }
    );
}


$(function () {
    selectData();
});

//页码
var pageNum = 1;

function getPage(page) {
    pageNum = page;
    selectData();
}