$(function () {
    selectData();
});

// 查询数据
function selectData() {
    $("#list_threads").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            // url: ctx + "api/threadListData",
            // data: {
            //     pageNo: pageNum, pageSize: 10
            // },
           url: ctx + "baseinfos/list",
           data: {
            "pageNum": pageNum, "pageSize": 10, typeid: 4
           },
            success: function (data) {
                $("#list_threads").empty();

                var list = data.rows;
                if (list != null) {
                    for (var i = 0; i < list.length; i++) {
                        var v = list[i];
                        var li = '<li>' +
                            // '<div class="publisher"><span>' + v.name + '</span><b>' + getTimer(v.createTime) + '</b></div>' +
                            '<h4><a target="_blank" href="'+ ctx +'baseinfos/detail/'+ v.id +'" target="_blank"><svg t="1597823160274" style="vertical-align: middle" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="2107" width="24" height="24"><path d="M868.8 64.4v895.5L510.6 736 152.4 959.8V109.1c0-24.7 20-44.8 44.8-44.8h671.6z" fill="#FF4432" p-id="2108"></path><path d="M557 641.7c33.5 0 50.2-18.1 50.2-54.4V526h121.2v-32.3H607.3v-9.2l89.4-56.7v-31.3H458.4v31.3h181.1l-67.3 43.3v22.6H433.5V526h138.7v55.8c0 17.2-8 25.8-24 25.8-23.4 0-49.2-1.2-77.4-3.7 2.5 13.2 4.5 25.7 6 37.3 34.1 0.3 60.9 0.5 80.2 0.5z m-157.6 0.9V413.5c12.4-18.1 24.4-37.5 35.9-58.1H722v-32.3H452.4c3.5-6.9 7.1-14 10.6-21.2h-36.4c-3.5 7.2-7.1 14.3-10.8 21.2H289.7v32.3h107.8c-34.1 56.7-74.7 104-121.7 142 6.1 8.3 13.4 18.6 21.7 30.9 23.4-19.7 45.6-42.3 66.8-68v182.3h35.1z m209.2-342V267h119.8v-32.3H608.6v-41.5h-35v41.5H445.5v-41h-35v41H288.8V267h121.7v28.6h35V267h128.1v33.6h35z" fill="#FFFFFF" p-id="2109"></path></svg>' + v.title + '</a></h4>' +
                            '<p>' +
                            '' + stripHtml(v.content) + '</p>' +
                            '<div class="identification clearfix">' +
                            // '<div class="carefullychosen">精选文章</div>' +
                            '<div class="browse">来源：' + v.sourcename + '</div>' +

                            '<div class="browse" style="float: right">' + getTimer(v.createTime) + '</div>' +
                            '</div>' +
                            '</li>';
                        li=li.replace("<p></p>","")
                        li=li.replace("<p><p>","<p>")
                        li=li.replace("</p></p>","</p>")
                        $("#list_threads").append(li);
                    }
                }

                // 数据分页
                layui.use(['laypage', 'layer'], function () {
                    var laypage = layui.laypage, layer = layui.layer;
                    //自定义样式
                    laypage.render({
                        elem: 'change_page', count: data.rows.length, theme: '#ff721f', curr: pageNum, limit: 10,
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

function stripHtml(html) {
    return html.replace(/<[^>]+>/g,'');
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