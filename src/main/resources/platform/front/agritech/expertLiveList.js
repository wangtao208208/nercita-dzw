

layui.use(['form', 'layer', 'laydate', 'table', 'laytpl'], function () {
    var form = layui.form,
        layer = parent.layer === undefined ? layui.layer : top.layer,
        $ = layui.jquery,
        laydate = layui.laydate,
        laytpl = layui.laytpl,
        table = layui.table;


    //列表操作

});
$(function () {
    selectData();
});

// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "expertLive/list",
            data: {
                "pageNum": pageNum, "pageSize": 12
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var videourl=v.videourl
                        var picurl=v.picurl
                        if (videourl.indexOf("http")==-1)
                        {
                            videourl= ctx+'profile/'+v.videourl;
                        }
                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.picurl;
                        }
                        var li = '<li><a href="javascript:void(0)" onclick="showVideo1(\'' +videourl+'\')">' +
                            '<div class="Bigbmp" style="box-shadow:0px 0px 5px #cfcfcf;border-radius: 5px;"><img src="'+ picurl +'"></div>' +
                            '<div class="videoplay" style="top:78px;"><img src="'+ctx+'images/nongji-icon08.png"></div>' +
                            '<h4 >'+ v.title +'</h4>' +
                            '<div class="speaker"><span>主讲人：'+ v.name +'</span><span>观看人次：'+ v.playcount +'</span></div>' +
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

function showLive(id) {
    layui.use(['layer'], function () {
        var layer = parent.layer === undefined ? layui.layer : top.layer;
        layer.open({
            type: 2,
            title: "",
            area: ['80%', '80%'],
            shade: 0.5,
            shadeClose: true,
            closeBtn: true,
            id: 'LAY_layuipro',
            moveType: 1,
            content: 'http://njtg.nercita.org.cn/mobile/yunlive/detail_qingyuan.shtml?id='+id
        });
    });
}

//页码
var pageNum = 1;

function getPage(page) {
    pageNum = page;
    selectData();
}

function showVideo1(videofile) {
    debugger
    top.layer.open({
        type: 1,
        title: "",
        area: ['800px', '600px'],
        shade: 0.5,
        shadeClose: true,
        closeBtn: true,
        id: 'LAY_layuipro',
        moveType: 1,
        content: '<video class="video_main" oncontextmenu="return false;" style="width:800px; background-color: #000000; height: 600px" controls="controls" autoplay="autoplay">' +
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
