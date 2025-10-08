
$(function () {
    selectData();
});

// 查询数据
function selectData() {

    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "disease/listData",
            data: {
                "pageNum": pageNum, "pageSize": 10
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];

                        var picurl=v.pics
                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pics;
                        }
                        var li = '<li><a href="'+ ctx +'disease/detail/'+ v.id +'" target="_blank">' +
                            '<div class="Bigbmp"><img src="' + picurl + ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'""></div>' +
                            '<h4>' + v.name + '</h4>' +
                            '<div class="price" style="font-size: 14px">' + v.symptoms + '</div>' +
                            '</a></li>';
                        $("#list").append(li);
                    }
                }

                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.total, theme: '#ff721f', curr: pageNum, limit: 10,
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



//页码
var pageNum = 1;

function getPage(page) {
    pageNum = page;
    selectData();
}