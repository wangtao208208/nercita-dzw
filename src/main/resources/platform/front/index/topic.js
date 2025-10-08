// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "topic/list",
            data: {
                "pageNum": pageNum, "pageSize": 6, typeid: typeid
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var click='';
                        if(v.type == 2){
                            click = 'onclick=showVideo(\''+ v.linkUrl +'\')';
                        }
                        var li = '<li>' +
                            '<div class="Bigbmp"><img '+click+' style="cursor: pointer" src="'+ v.pic +'"></div>' +
                            '<h4 class="gradient">'+ v.title +'</h4>' +
                            '</li>';
                        $("#list").append(li);
                    }
                }

                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.total, theme: '#ff721f', curr: pageNum, limit: 6,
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

// 视频播放
function showVideo(videofile) {
    layui.use(['layer'], function () {
        var layer = parent.layer === undefined ? layui.layer : top.layer;
        layer.open({
            type: 1,
            title: "",
            area: ['500px', '90%'],
            shade: 0.8,
            closeBtn: true,
            id: 'LAY_layuipro',
            moveType: 1,
            content: '<video class="video_main" oncontextmenu="return false;" style="width:500px;" controls="controls" autoplay="autoplay">' +
                '<source src="' + videofile + '" type="video/mp4" />' +
                '</video>',
            success: function () {
                $(".video_main").css("height", $("#LAY_layuipro").height());
                //plyr.setup();
            }, cancel: function () {
                if ($(".video_main") != undefined && $(".video_main")[0] != undefined) {
                    $(".video_main")[0].pause();
                }
            }
        });
    });
}

//页码
var pageNum = 1;

function getPage(page) {
    pageNum = page;
    selectData();
}