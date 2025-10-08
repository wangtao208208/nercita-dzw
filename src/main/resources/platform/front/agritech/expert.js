$(function () {
    selectData();
});

// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "expert/list",
            data: {
                "pageNum": pageNum, "pageSize": 18
            },
            success: function (data) {
                $("#list").empty();

                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li><a href="'+ ctx +'expert/detail/'+ v.id +'" target="_blank">' +
                            '<div class="Bigbmp"><img src="' + v.photo + ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'""></div>' +
                            '<h4>' + v.name + ' ' + v.workunit + '</h4>' +
                            // '<div class="price" style="font-size: 14px">' + v.name + '</div>' +
                            '</a></li>';
                        $("#list").append(li);
                    }
                }
                // if (data.rows != null) {
                //     for (var i = 0; i < data.rows.length; i++) {
                //         var v = data.rows[i];
                //         var li = '<li style="margin-bottom: 30px;"><a href="'+ ctx +'expert/detail/'+ v.id +'" target="_blank">' +
                //             '<div class="index_ddy-co_icon"><img src="' + v.photo + '" style="object-fit: contain" onerror="this.src=\'' + ctx + 'images/photo.jpg\'" /></div>' +
                //             '<div class="index_ddy-co_text">' +
                //             '<h1 class="index_ddy-co_title" style="width: 160px;">' + v.name + '</h1>' +
                //             '<p style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;"><span style="color:#666"></span>' + v.workunit + '</p>' +
                //             '</div>' +
                //             '</a></li>';
                //         $("#list").append(li);
                //     }
                // }

                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.total, theme: '#ff721f', curr: pageNum, limit: 18,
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