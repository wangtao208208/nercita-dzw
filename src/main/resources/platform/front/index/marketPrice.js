// 查询数据
function selectData() {
    $("#list").html('<td colspan="4"><div class="loader"><span></span><span></span><span></span><span></span></div></td>');
    $.ajax({
        type: "post",
        url: ctx + "api/marketPrice",
        data: {
            "pageNum": pageNum, "pageSize": 15
        },
            success: function (data) {
                $("#list").empty();
                if (data.data != null) {
                    for (var i = 0; i < data.data.length; i++) {
                        var v = data.data[i];
                        var li = '<tr data-index="0" class="">' +
                            '<td data-field="id" data-key="1-0-0" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-0">' + v.productName + '</div>' +
                            '</td>' +
                            '<td data-field="username" data-key="1-0-1" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-1" style="color: red;">' + v.price + v.priceUnit + '</div>' +
                            '</td>' +
                            '<td data-field="city" data-key="1-0-3" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-3">' + formatTime(v.issuanceTime/1000, 'Y-M-D') + '</div>' +
                            '</td>' +
                            '<td data-field="sign" data-key="1-0-4" data-minwidth="100" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-4">' + v.market + '</div>' +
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