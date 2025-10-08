// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "baseinfos/list",
            data: {
                "pageNum": pageNum, "pageSize": 10, typeid: typeid,
                "title": $("#title").val(),
                "content": $("#content").val()
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];

                        var picurl=v.pic

                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pic;
                        }
                        var li = '<li class="clearfix">' +
                            '<div class="Bigbmp" style="height: 116px;width: 88px;overflow: hidden;"><a href="'+ ctx +'baseinfos/detail/'+ v.id +'" target="_blank"><img style="border-radius: 5px;" src="' +picurl+ ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'" /></a></div>' +
                            '<div class="right-body">' +
                            '<h4><a href="'+ ctx +'baseinfos/detail/'+ v.id +'" target="_blank">' + v.title + '</a></h4>' +
                            '<p>' + delHtml(v.content) + '</p>' +
                            '<div class="time">' + Format(v.createtime, "yyyy-MM-dd") + '</div>' +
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

function selectData2() {
    $("#list2").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "baseinfos/listTj",
            data: {
                "pageNum": pageNum, "pageSize": 10, typeid: typeid,
                "title": $("#title").val(),
                "content": $("#content").val()
            },
            success: function (data) {
                $("#list2").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];

                        var picurl=v.pic

                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pic;
                        }
                        var li = '<li class="clearfix">' +
                            '<div style="display: flex; gap: 10px; margin-bottom: 10px;">' +
                            '<div class="Bigbmp" style="height: 116px;width: 88px;overflow: hidden;"><a href="'+ ctx +'baseinfos/detail/'+ v.id +'" target="_blank"><img style="border-radius: 5px;" src="' +picurl+ ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'" /></a></div>' +
                            '<div class="right-body">' +
                            '<h4><a href="'+ ctx +'baseinfos/detail/'+ v.id +'" target="_blank">' + v.title + '</a></h4>' +
                            '<div class="time">' + Format(v.createtime, "yyyy-MM-dd") + '</div>' +
                            '</div>' +
                            '</div>'
                            '</li>';
                        $("#list2").append(li);
                    }
                }
            }
        }
    );
}

function sub(typeid) {
    window.location.href = ctx + "baseinfos?typeid=" + typeid;
}

function tixi(typeid) {
    window.location.href = ctx + "baseinfos/tixi?typeid=" + typeid;
}

function renwu(typeid) {
    if (typeid==5)
    window.location.href = ctx + "baseinfos/renwu?typeid=" + typeid;
    else
        window.location.href = ctx + "agritech/expert";

}

$(function () {
    selectData();
    selectData2();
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