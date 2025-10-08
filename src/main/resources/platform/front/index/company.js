// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "companyInfo/list",
            data: {
                "pageNum": pageNum, "pageSize": 12, typeid: typeid
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li><a href="'+ ctx +'companyInfo/detail/'+ v.id +'" target="_blank">' +
                            '<div class="Bigbmp"><img src="' + v.pic + '" onerror="this.src=\'' + ctx + 'images/company.jpg\'" /></div>' +
                            '<h4>'+ v.name +'</h4>' +
                            '<div class="name"><span style="color:#666">联系人：</span>' + v.linkman + '</div>' +
                            '<div class="name"><span style="color:#666">联系方式：</span>' + v.phone + '</div>' +
                            '<div class="name" style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;"><span style="color:#666">主要产业：</span>' + v.industry + '</div>' +
                            '</a></li>';
                        $("#list").append(li);
                    }
                }

                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.total, theme: '#ff721f', curr: pageNum, limit: 12,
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