$(function () {
    selectData();
});

// 查询数据
function selectData(servicetype) {
    if(servicetype == undefined){
        servicetype = '';
    }
    var lis = document.getElementsByTagName('li');
    for(i=0;i<lis.length;i++) {
        lis[i].className ='';
    }
    document.getElementById('li_'+servicetype).className ='current';

    $.ajax({
            type: "post",
            url: ctx + "agritech/serviceList",
            data: {
                "pageNum": pageNum, "pageSize": 12, type: 1, "servicetype": servicetype
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li class="clearfix"><a href="'+ ctx +'agritech/serviceRecordDetail?id='+ v.id +'" target="_blank">' +
                            '<div class="Bigbmp"><img src="' + (v.pics == null ? '' : "http://njtg.nercita.org.cn/"+v.pics.split(',')[0]) + '" onerror="this.src=\'' + ctx + 'images/notfound.png\'"></div>' +
                            '<p>' + v.content + '</p>' +
                            '<div class="category">' + (v.typeName != '' ? '类型：' + v.typeName + '</span>' : '') + '</div>' +
                            '<div class="time">' + getTimer(v.createtime) + '</div>' +
                            '<div class="smallbmp"><img src="' + v.photo + '"  onerror="this.src=\'' + ctx + 'images/touxiang_img2.png\'"></div>' +
                            '<div class="name">' + v.nickname + '</div>' +
                            '<div class="dress" title="'+ v.serviceplace +'">地址：' + v.serviceplace + '</div>' +
                            // '<div class="videoplay">02:36</div>' +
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