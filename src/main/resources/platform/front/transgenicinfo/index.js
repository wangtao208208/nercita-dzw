// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "transgenicinfo/list",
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
                        var videourl = v.videofile;
                        if (videourl && !videourl.startsWith("http")) {
                            videourl = ctx + 'profile/' + v.videofile;  // 注意：这里也建议用 v.videofile 而不是 v.videourl
                        }

                        var picurl=v.pic
                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pic;
                        }
                        var contentText = delHtml(v.content);
                        if(contentText && contentText.length>200){
                            contentText = contentText.substring(0,200)+"...";
                        }

var li = '<li><a href="javascript:void(0)" onclick="showVideo1(\'' + videourl + '\')">' +
    '<div style="display: flex; align-items: flex-start; gap: 15px; margin-bottom: 10px;">' + // 主容器: 水平排列
        '<div style="position: relative; flex-shrink: 0;">' + // 图片容器
            '<div class="Bigbmp" style="box-shadow:0px 0px 5px #cfcfcf;border-radius: 5px;">' +
                '<img src="' + picurl + '" style="width: 150px; height: 100px; display: block; object-fit: cover;">' + // 固定尺寸
            '</div>' +
            '<div class="videoplay" style="position: absolute; top: 50%; left: 50%; transform: translate(-50%, -50%);">' +
                '<img src="' + ctx + 'images/nongji-icon08.png" style="width: 48px; height: 48px;">' + // 按钮尺寸
            '</div>' +
        '</div>' +
        '<div style="flex-grow: 1;">' + // 标题和内容容器
            '<div><h4 style="margin: 0 0 8px 0;">' + v.title + '</h4></div>' +
            '<div>' + contentText+ '</div>' +
        '</div>' +
    '</div>' +
    '<div class="speaker" style="margin-top: 5px;"><span>主讲人：' + v.author + '</span><span style="margin-left: 20px;">观看人次：' + v.readcount + '</span></div>' +
    '</a></li>';

/*                        var li = '<li class="clearfix">' +
                            '<div class="Bigbmp" style="height: 116px;width: 88px;overflow: hidden;"><a href="'+ ctx +'baseinfos/detail/'+ v.id +'" target="_blank"><img style="border-radius: 5px;" src="' +picurl+ ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'" /></a></div>' +
                            '<div class="right-body">' +
                            '<h4><a href="'+ ctx +'transgenicinfo/detail/'+ v.id +'" target="_blank">' + v.title + '</a></h4>' +
                            '<p>' + delHtml(v.content) + '</p>' +
                            '<div class="time">' + Format(v.createtime, "yyyy-MM-dd") + '</div>' +
                            '</div>' +
                            '</li>';*/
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
            url: ctx + "transgenicinfo/listTj",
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
                        var videourl = v.videofile;
                        if (videourl && !videourl.startsWith("http")) {
                            videourl = ctx + 'profile/' + v.videofile;  // 注意：这里也建议用 v.videofile 而不是 v.videourl
                        }

                        var picurl=v.pic
                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pic;
                        }
                        var contentText = delHtml(v.content);
                        if(contentText && contentText.length>200){
                            contentText = contentText.substring(0,200)+"...";
                        }

var li = '<li><a href="javascript:void(0)" onclick="showVideo1(\'' + videourl + '\')">' +
    '<div style="display: flex; align-items: flex-start; gap: 15px; margin-bottom: 10px;">' + // 主容器: 水平排列
        '<div style="position: relative; flex-shrink: 0;">' + // 图片容器
            '<div class="Bigbmp" style="box-shadow:0px 0px 5px #cfcfcf;border-radius: 5px;">' +
                '<img src="' + picurl + '" style="width: 150px; height: 100px; display: block; object-fit: cover;">' + // 固定尺寸
            '</div>' +
            '<div class="videoplay" style="position: absolute; top: 50%; left: 50%; transform: translate(-50%, -50%);">' +
                '<img src="' + ctx + 'images/nongji-icon08.png" style="width: 48px; height: 48px;">' + // 按钮尺寸
            '</div>' +
        '</div>' +
        '<div style="flex-grow: 1;">' + // 标题和内容容器
            '<div><h4 style="margin: 0 0 8px 0;">' + v.title + '</h4></div>' +
            '<div class="speaker" style="margin-top: 5px;"><span>主讲人：' + v.author + '</span></div>' +
            '<div class="speaker" style="margin-top: 5px;"><span>观看人次：' + v.readcount + '</span></div>' +
        '</div>' +
    '</div>' +
    '</a></li>';
    $("#list2").append(li);
                    }
                }
            }
        }
    );
}

function sub(typeid) {
    window.location.href = ctx + "transgenicinfo";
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


function showVideo1(videofile) {
    var uniqueId = 'videoPlayer_' + new Date().getTime();

    (function() {
        var localPlayerInstance = null;

        var index = top.layer.open({
            type: 1,
            title: "",
            area: ['800px', '600px'],
            shade: 0.5,
            shadeClose: true,
            closeBtn: true,
            id: 'LAY_layuipro_' + uniqueId,
            moveType: 1,
            content: '<video id="' + uniqueId + '" style="width:800px; height: 600px; background:#000;" controls autoplay>' +
                     '<source src="' + videofile + '" type="video/mp4" />' +
                     'Your browser does not support the video tag.' +
                     '</video>',
            success: function (layero, idx) {
                var videoElement = layero.find('#' + uniqueId)[0];
                // ✅ 关键：检查大写的 Plyr
                if (typeof Plyr !== 'undefined' && videoElement) {
                    // ✅ 关键：使用大写的 Plyr 作为构造函数
                    localPlayerInstance = new Plyr(videoElement);
                    console.log('Plyr instance created for:', uniqueId);
                } else {
                    console.warn('Plyr is not loaded or video element not found for:', uniqueId);
                    // Plyr 未加载，使用原生控件或显示错误
                }
            },
            end: function () {
                console.log('Cleaning up for:', uniqueId);

                if (localPlayerInstance) {
                    try {
                        localPlayerInstance.pause();
                        localPlayerInstance.destroy();
                    } catch (e) {
                        console.error('Failed to destroy Plyr instance:', e);
                    }
                    localPlayerInstance = null;
                }

                var video = document.getElementById(uniqueId);
                if (video) {
                    try {
                        video.pause();
                        video.src = '';
                        video.load();
                        video.remove();
                    } catch (e) {
                        console.error('Failed to clean up video element:', e);
                    }
                }
            }
        });
    })();
}