// 页面载入加载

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

    // 直播课堂
     selectLive();

    // 查询最新问题
    // selectQuestion();
    //
    // // 查询最新日志
    // selectServiceRecord();
    //
    // // 查询最新农情
    // selectAgriInfo();

    // 查询最新培训课堂数据
    selectTransgenicInfo();

    //精华文章
    industryThreads();

    // // 查询专家
    // selectExpert();
});


// 查询最新直播课堂数据
function selectLive() {
    $("#list_live").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $("#first_live").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "expertLive/list",
            data: {
                "pageNum": 1, "pageSize": 5
            },
            success: function (data) {
                $("#first_live").empty();
                $("#list_live").empty();
                if (data.rows != null) {
                    var firstitem = data.rows[0];
                    var firstvideourl=firstitem.videourl
                    var firstpicurl=firstitem.picurl
                    if (firstvideourl.indexOf("http")==-1)
                    {
                        firstvideourl= ctx+'profile/'+firstitem.videourl;
                    }
                    if (firstpicurl.indexOf("http")==-1)
                    {
                        firstpicurl= ctx+'profile/'+firstitem.picurl;
                    }
                    var first = '<div class="agrtech-living-content-border"><a href="javascript:void(0)" onclick="showVideo1(\'' +firstvideourl+'\')">' +
                        '<div class="Bigbmp" style="box-shadow:0px 0px 10px #cfcfcf;border-radius: 10px;"><img src="' +firstpicurl + '" />' +
                        '<div class="info_title">' +
                        '<h3 class="layui-timeline-title" style="color:#fff; font-size: 20px; cursor: pointer;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">' +
                        '' + firstitem.title + '</h3>' +
                        '<span style="float: left; width: 50%;">讲师：' + firstitem.name + '</span>' +
                        '<span style="float: left; width: 50%;">单位：' + firstitem.workunit + '</span>' +
                        '<span style="float: left; width: 50%;">时间：' + firstitem.livebegintime + '</span>' +
                        '<span style="float: left; width: 50%;">观看人数：' + firstitem.playcount + '</span>' +
                        '</div>' +
                        '</div>' +
                        '<div class="videoplay"><img src="'+ctx+'images/nongji-icon08.png"></div></a>' +
                        '<div class="living">推荐课堂</div>' +
                        '</div>';
                    $("#first_live").append(first);

                    for (var i = 1; i < data.rows.length; i++) {
                        var v = data.rows[i];
debugger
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

                        var li = '<li><a href="javascript:void(0)" onclick="showVideo1(\'' + videourl + '\')">' +
                            '<div class="Bigbmp" style="box-shadow:0px 0px 5px #cfcfcf;border-radius: 5px;"><img src="'+ picurl +'"></div>' +
                            '<div class="videoplay"><img src="'+ctx+'/images/nongji-icon08.png"></div>' +
                            '<h4>'+ v.title +'</h4>' +
                            '<div class="speaker"><span>主讲人：'+ v.name +'</span><span>观看人次：'+ v.playcount +'</span></div>' +
                            '</a></li>';
                        $("#list_live").append(li);
                    }
                }
            }
        }
    );
}

// 查询最新问答数据
function selectQuestion() {
    $("#list_question").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "agritech/questionList",
            data: {
                "pageNum": 1, "pageSize": 7
            },
            success: function (data) {
                $("#list_question").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var picicon = '';
                        var line = '';
                        var addressDesc = "暂无";
                        if (i + 1 == data.rows.length) {
                            line = 'border:none';
                        }
                        if (v.pics != null && v.pics != '') {
                            picicon = '<i title="该条问题包含图片" class="fa fa-picture-o" style="margin-right: 5px; color:green"></i>';
                        }
                        if (v.address != null && v.address != "" && (typeof v.address != 'undefined')) {
                            var address = $.parseJSON(v.address);
                            addressDesc = "";
                            if (address.Province != null && (typeof address.Province != 'undefined')) addressDesc += address.Province;
                            if (address.City != null && (typeof address.City != 'undefined')) addressDesc += address.City;
                            if (address.County != null && (typeof address.County != 'undefined')) addressDesc += address.County;
                            if (address.Town != null && (typeof address.Town != 'undefined')) addressDesc += address.Town;
                        }
                        var li = '<dl class="ptdt_list" style="margin-left: 0px; height: 67px;' + line + '">' +
                            '<dt><img src="' + v.accountPic + '" onerror="this.src=\'/images/touxiang_img2.png\'"></dt>' +
                            '<dd style="width:90%">' +
                            '<p style="width:75%; float: left;"><a href="' + ctx + 'agritech/questionDetail?id=' + v.id + '" target="_blank">' + picicon + cutstr(v.content, 56) + '</a></p><p style="color: #999; text-align: right">' + getTimer(v.createtime) + '</p>' +
                            '<p style="margin-top: 8px;">' +
                            '<em>' + v.nickname + '</em>' +
                            '<em><i class="fa fa-eye" style="margin-right: 3px; color: #ff9a4e"></i>' + v.readcount + '</em>' +
                            '<em><i class="fa fa-commenting" style="margin-right: 3px; color: #54a2de"></i>' + v.replyCount + '</em>' +
                            '<em><i class="fa fa-heart" style="margin-right: 3px; color: #ff7373"></i>' + v.likeCount + '</em>' +
                            '<em style="font-style: normal; color:#666; float: right; margin-right: 0px;"><i class="fa fa-map-marker" style="margin-right: 3px; color: #54a2de"></i>' + addressDesc + '</em>' +
                            '</p>' +
                            '</dd>' +
                            '</dl>';
                        $("#list_question").append(li);
                    }
                }
            }
        }
    );
}

// 查询最新日志数据
function selectServiceRecord() {
    $("#list_serviceRecord").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "agritech/serviceList",
            data: {
                "pageNum": 1, "pageSize": 7, "type": 1
            },
            success: function (data) {
                $("#list_serviceRecord").empty();
                if (data.rows != null) {
                    var firstitem = data.rows[0];
                    console.log();
                    var first = '<a href="' + ctx + 'agritech/serviceRecordDetail?id=' + firstitem.id + '" target="_blank"><img src="' + (firstitem.pics == null ? '' : firstitem.pics.split(',')[0]) + '"></a>' +
                        '<p class="title">' +
                        '<a href="' + ctx + 'agritech/serviceRecordDetail?id=' + firstitem.id + '" target="_blank">' + firstitem.content +
                        '</a></p>' +
                        '<div class="box2_con_ext">' +
                        '<p class="service_address"><i class="fa fa-map-marker"></i>' + firstitem.serviceplace + '</p>' +
                        '<p style="width:50%; float: left"><i class="fa fa-user-circle"></i>' + firstitem.nickname + '</p>' +
                        '<p style="width:50%; float: left">' + getTimer(firstitem.createtime) + '</p>' +
                        '</div>';
                    $("#first").append(first);

                    for (var i = 1; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li>' +
                            '<a href="' + ctx + 'agritech/serviceRecordDetail?id=' + v.id + '" target="_blank"><img src="' + (v.pics == null ? '' : v.pics.split(',')[0]) + '" onerror="this.src=\'' + ctx + 'images/notfound.png\'"></a>' +
                            '<div style="padding:6px 0;color:#979797">' +
                            '<h3 class="service_title">' +
                            '<a href="' + ctx + 'agritech/serviceRecordDetail?id=' + v.id + '" target="_blank">' + v.content + '</a></h3>' +
                            '<div class="box2_con_ext">' +
                            '<p class="service_address"><i class="fa fa-map-marker"></i>' + v.serviceplace + '</p>' +
                            '<p style="width:50%; float: left"><i class="fa fa-user-circle"></i>' + v.nickname + '</p>' +
                            '<p style="width:50%; float: right">' + getTimer(v.createtime) + '</p>' +
                            '</div>' +
                            '</div>' +
                            (v.typeName != '' ? '<span class="tag">' + v.typeName + '</span>' : '') +
                            '</li>';
                        $("#list_serviceRecord").append(li);
                    }
                }
            }
        }
    );
}

// 查询最新农情数据
function selectAgriInfo() {
    $("#list_agriInfo").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "agritech/agriInfoList",
            data: {
                "pageNum": 1, "pageSize": 5
            },
            success: function (data) {
                $("#list_agriInfo").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var line = '';
                        if (i + 1 == data.rows.length) {
                            line = 'border:none';
                        }
                        var li = '<li style="width: 100%; margin-bottom: 0px; padding: 15px 0 15px 10px;' + line + '">' +
                            '<div class="index_box_ddy_box_con_icon" style="height:78px; width:120px;"><a href="' + ctx + 'agritech/agriInfoDetail?id=' + v.id + '" target="_blank"><img style="height: 78px;" src="' + (v.pics == null ? '' : v.pics.split(',')[0]) + '" onerror="this.src=\'' + ctx + 'images/notfound.png\'"></a></div>' +
                            '<div class="index_box_ddy_box_con_text" style="width: 415px; margin-right: 0px;">' +
                            '<p class="lab_content1" style="line-height: ;"><a href="' + ctx + 'agritech/agriInfoDetail?id=' + v.id + '" target="_blank">' + v.content + '</a></p>' +
                            '<div class="index_box_box_jq" style="margin-top: 0px;">' +
                            '<span class="lab_content1" style="color:#666"><i class="fa fa-map-marker"></i>' + v.address + '</span>' +
                            '<span style="width: 50%; padding-right: 0px; float: left; display: block; color:#6B6B6B;"><i class="fa fa-user-circle"></i>' + v.nickname + '</span>' +
                            '<span style="width: 50%; padding-right: 0px; float: left; display: block; color:#6B6B6B; text-align: right">' + getTimer(v.createtime) + '</span>' +
                            '</div>' +
                            '</div>' +
                            (v.typename != '' ? '<span class="tag" style="margin-left: 10px; top:68px;">' + v.typename + '</span>' : '') +
                            '</li>';
                        $("#list_agriInfo").append(li);
                    }
                }
            }
        }
    );
}

//精华文章
function industryThreads() {

    $("#list_threads").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');

    $.ajax({
            type: "post",
        url: ctx + "baseinfos/list",
        data: {
            "pageNum": 1, "pageSize": 6, typeid: 4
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
                            '<div class="browse">作者：' + v.sourcename + '</div>' +
                            '<div class="browse" style="float: right">' + getTimer(v.createTime) + '</div>' +
                            '</div>' +
                            '</li>';

                        li=li.replace("<p></p>","")
                        li=li.replace("<p><p>","<p>")
                        li=li.replace("</p></p>","</p>")

                        $("#list_threads").append(li);
                    }
                }
            }
        }
    );
}

function stripHtml(html) {
    return html.replace(/<[^>]+>/g,'');
}

// 查询最新培训课堂数据
function selectTransgenicInfo() {
    $("#list_transgenicInfo").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "get",
            url: ctx + "agritech/transgenicInfoData",
            data: {
                "pageNum": 1, "pageSize": 8
            },
            success: function (data) {
                $("#list_transgenicInfo").empty();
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
                        var li = '<li onclick="showVideo(\'' +videourl + '\',\'' + v.title + '\',\'' + v.title + '\',\'' + v.readcount + '\',\'' + Format(v.createtime, 'yyyy-MM-dd') + '\',\'' + v.tag + '\')">' +
                            '<div class="Bigbmp" style="padding: 10px"><img src="' +picurl + '" onerror="this.src=\'' + ctx + 'images/notfound.png\'"></div>' +
                            '<div class="videoplay"><img src="'+ctx+'/images/nongji-icon08.png"></div>' +
                            '<h4>' + v.title + '</h4>' +
                            '<div class="time">' + Format(v.createtime, 'yyyy-MM-dd') + '</div>' +
                            '<div class="browse">观看人数：' + v.readcount + '</div>' +
                            '</li>';

                        $("#list_transgenicInfo").append(li);
                    }
                }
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

// 查询企业数据
function selectExpert() {
    $("#list_expert").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "expert/list",
            data: {
                "pageNum": 1, "pageSize": 6
            },
            success: function (data) {
                $("#list_expert").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        console.log(v);
                        var li = '<li><a href="'+ ctx +'expert/detail/'+ v.id +'" target="_blank">' +
                            '<div class="index_ddy-co_icon"><img src="' + v.photo + '" style="object-fit: contain" onerror="this.src=\'' + ctx + 'images/photo.jpg\'" /></div>' +
                            '<div class="index_ddy-co_text">' +
                            '<h1 class="index_ddy-co_title" style="width: 160px;">' + v.name + '</h1>' +
                            '<p style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;"><span style="color:#666"></span>' + v.workunit + '</p>' +
                            '</div>' +
                            '</a></li>';
                        $("#list_expert").append(li);
                    }
                }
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

function showVideo1(videofile) {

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