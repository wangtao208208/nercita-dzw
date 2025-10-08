$(function () {
    selectData();
});

// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "agritech/transgenicInfoData",
            data: {
                "pageNum": pageNum, "pageSize": 16
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var videourl=v.videofile
                        var picurl=v.pic
                        if (videourl.indexOf("http")==-1)
                        {
                            videourl= ctx+'profile/'+v.videofile;
                        }
                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pic;
                        }
                        var li = '<li onclick="showVideo(\'' + videourl + '\',\'' + v.title + '\',\'' + v.title + '\',\'' + v.readcount + '\',\'' + Format(v.createtime, 'yyyy-MM-dd') + '\',\'' + v.tag + '\')">' +
                            '<div class="Bigbmp" style="padding: 10px"><img src="' + picurl + '" onerror="this.src=\'' + ctx + 'images/notfound.png\'"></div>' +
                            '<div class="videoplay"><img src="'+ctx+'images/nongji-icon08.png"></div>' +
                            '<h4>' + v.title + '</h4>' +
                            '<div class="time">' + Format(v.createtime, 'yyyy-MM-dd') + '</div>' +
                            '<div class="browse">观看人数：' + v.readcount + '</div>' +
                            '</li>';

                        $("#list").append(li);
                    }
                }

                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.total, theme: '#ff721f', curr: pageNum, limit: 16,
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

function showVideo(videofile, title, content, readcount, createtime, tag) {
    layui.use(['layer'], function () {
        var layer = parent.layer === undefined ? layui.layer : top.layer;
        layer.open({
            type: 1,
            title: "",
            area: ['70%', '500px'],
            shade: 0.5,
            shadeClose: true,
            closeBtn: true,
            id: 'LAY_layuipro',
            moveType: 1,
            content: '<video class="video_main" oncontextmenu="return false;" style="width:70%; float: left; background-color: #000000; height: 500px" controls="controls" autoplay="autoplay">' +
                '<source src="' + videofile + '" type="video/mp4" />' +
                '</video>' +
                '<div style="width:28%; float: left; padding: 30px 1%;">' +
                '<div style="width: 100%; font-size: 20px; font-weight: bold; line-height: 30px;">' + title + '</div>' +
                '<div style="width: 100%; font-size: 14px; color: #666; line-height: 30px;">日期：' + createtime + '&nbsp;&nbsp;&nbsp;&nbsp;浏览数：' + createtime + '</div>' +
                '<div style="width: 100%; font-size: 14px; color: #666; line-height: 30px;">类别：' + tag + '</div>' +
                '<div style="width: 100%; font-size: 14px; color: #666; line-height: 30px;">简介：' + (content == 'null' || content == '' ? '暂无' : content) + '</div>' +
                '</div>',
            success: function () {

            }, cancel: function () {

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