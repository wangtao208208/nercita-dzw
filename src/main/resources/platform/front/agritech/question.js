$(function () {
    selectData();
});

// 查询数据
function selectData() {
    $("#list").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "agritech/questionList",
            data: {
                "pageNum": pageNum, "pageSize": 10
            },
            success: function (data) {
                $("#list").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var pic='';
                        var addressDesc = "暂无";
                        if(v.smallPics != null && v.smallPics != ''){
                            pic = '<div class="Bigbmp">';
                            $.each(v.smallPics.split(","), function (i, val) {
                                pic += '<a href="'+ ctx + 'agritech/questionDetail?id='+ v.id +'" target="_blank"><img src="http://njtg.nercita.org.cn/'+ val +'" /></a>';
                            });
                            pic+='</div>';
                        }
                        if (v.address != null && v.address != "" && (typeof v.address != 'undefined')) {
                            var address = $.parseJSON(v.address);
                            addressDesc = "";
                            if (address.Province != null && (typeof address.Province != 'undefined')) addressDesc += address.Province;
                            if (address.City != null && (typeof address.City != 'undefined')) addressDesc += address.City;
                            if (address.County != null && (typeof address.County != 'undefined')) addressDesc += address.County;
                            if (address.Town != null && (typeof address.Town != 'undefined')) addressDesc += address.Town;
                        }

                        var li = '<li>' +
                            '<div class="keyword clearfix">' +
                            '</div>' +
                            '<div class="question">' +
                            '<span class="content"><a href="'+ ctx +'agritech/questionDetail?id='+ v.id +'" target="_blank"><svg t="1597648807645" style="vertical-align: middle" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="2841" width="28" height="28"><path d="M512 913.794c230.303 0 417-190.233 417-424.897S742.303 64 512 64 95 254.233 95 488.897v452.608s310.147-27.71 417-27.71zM324.663 260c24.395 18.074 71.481 61.565 91.337 85.287L385.365 382c-19.288-28.24-63.538-72.861-87.365-91.5l26.663-30.5zM727 683.717c0 58.799-18.152 72.368-90.193 78.021L607.31 764l-15.883-43.534 39.708-2.261c44.812-2.827 52.754-13.004 52.754-47.492V339.97H436V297h291v386.717zM296 372l44 1.7V764h-44V372z m115 52h199v218H411V424z m41 40v139h117V464H452z" fill="#e16531" p-id="2842"></path></svg>'+ v.content +'</a></span>' +
                            '</div>' +
                            pic +
                            '<div class="author clearfix">' +
                            '<span class="smallbmp"><img src="' + v.accountPic + '"  onerror="this.src=\'' + ctx + 'images/touxiang_img2.png\'"></span>' +
                            '<span class="name">'+ v.nickname +'</span>' +
                            '<span class="dress">地址：'+ addressDesc +'</span>' +
                            '<span class="time">'+ getTimer(v.createtime) +'</span>' +
                            '<span><i class="fa fa-eye" style="margin-right: 3px; color: #ff9a4e"></i>' + v.readcount + '</span>' +
                            '<span><i class="fa fa-commenting" style="margin-right: 3px; margin-left: 10px; color: #54a2de"></i>' + v.replyCount + '</span>' +
                            '<span><i class="fa fa-heart" style="margin-right: 3px; margin-left: 10px; color: #ff7373"></i>' + v.likeCount + '</span>' +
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
                        elem: 'change_page', count: data.total, theme: '#ff721f', curr: pageNum, limit: 10,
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