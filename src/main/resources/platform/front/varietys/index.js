// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "varietys/listall",
            data: {
                "pageNum": pageNum, "pageSize": 10,
                "cropType": $("#cropType").val(),
                "characteristics": $("#characteristics").val()
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li style="height: 40px">' +
                            '<div style="display: flex; justify-content: space-between; align-items: center; width: 80%;">' +
                                '<div style="flex: 1; display: flex; align-items: center;">' +
                                    '<a href="' + ctx + 'varietys/detail/' + v.id + '" target="_blank" style="margin-right: 8px;">' + (i+1) + '</a>' +
                                    '<a href="' + ctx + 'varietys/detail/' + v.id + '" target="_blank" style="margin-left: 12px;"><span style="margin-left: 12px;">' + v.cropType +'</span><span style="margin-left: 12px;">' + v.varietyName + '</span></a>' +
                                '</div>' +
                                '<span style="white-space: nowrap; margin-left: 16px;">' +
                                    Format(v.createtime, "yyyy-MM-dd") +
                                '</span>' +
                            '</div>' +
                        '</li>';
                        $("#list").append(li);
                    }
                }
                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.total, theme: '#1f79ff', curr: pageNum, limit: 10,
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

function sub(typeid) {
    window.location.href = ctx + "varietys?typeid=" + typeid;
}


$(function () {
    selectData();
});

$(".search_btn").on("click", function () {
    selectData();
});

//页码
var pageNum = 1;

function getPage(page) {
    pageNum = page;
    selectData();
}