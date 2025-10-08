// 页面载入加载
$(function () {
    // 查询最新数据
    //selectInfos(1);

    // 根据用户推荐
    selectVarietysByUser(10176);

    // 查询实用技术
    selectBaseInfos('100');

    // 查询最新供应/需求
    //selectDemand();
    selectVarietys();

    // 最新本地价格
    selectLocalPrice($("#list_price_first"), 1);

    // 市场价格
    selectMarket($("#list_price_second"));

    // // 清远优品
    // selectProduct();

    // 查询最新问题
    selectQuestion();

    // // 查询最新日志
    //selectServiceRecord();
    selectTransgenicinfo();

    // 查询最新农情
    //selectAgriInfo();

    // 获取首页问题积分排行榜
    getQuesScoreIndex();

    // 小视频
    // serviceVideo();
    //
    // // 企业查询
    // selectCompany();
    //
    // // 清远名片
    // selectTopic();

    // 查询问答排行
  //  selectQuestionOrder();

    // 饼图
    quesCountTag();
});


// 查询最新数据
function selectVarietysByUser(accoundId) {
    $.ajax({
            type: "post",
            url: ctx + "varietys/list",
            data: {
                "pageNum": 1, "pageSize": 5, "accountId": accoundId
            },
            success: function (data) {
                $("#list_infos").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        // ✅ 安全地获取 characteristics 的前 30 个字符
                         var content = v.characteristics ? v.characteristics.toString() : '';
                         var displayText = content.substring(0, 30);
                         // 如果原字符串超过30个字符，可以加省略号
                         if (content.length > 30) {
                             displayText += '...';
                         }
                        var li = '<a href="'+ctx+'varietys/detail/'+ v.id +'" target="_blank"><i></i>' + displayText + '</a>';
                        $("#list_infos").append(li);
                    }

                    $('.dowebok').liMarquee();
                }
            }
        }
    );
}


// 查询最新数据
function selectInfos(typeids) {
    $.ajax({
            type: "post",
            url: ctx + "baseinfos/list",
            data: {
                "pageNum": 1, "pageSize": 5, "typeids": typeids
            },
            success: function (data) {
                $("#list_infos").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<a href="'+ctx+'baseinfos/detail/'+ v.id +'" target="_blank"><i></i>' + v.title + '</a>';
                        $("#list_infos").append(li);
                    }

                    $('.dowebok').liMarquee();
                }
            }
        }
    );
}

// 查询三农资讯数据
function selectBaseInfos(typeids) {
    $.ajax({
            type: "post",
            url: ctx + "baseinfos/list",
            data: {
                "pageNum": 1, "pageSize": 4, "typeids": typeids
            },
            success: function (data) {
                $("#list_baseinfos").empty();
                if (data.rows != null) {
                    var first = data.rows[0];

                    var firstpicurl=first.pic

                    if (firstpicurl.indexOf("http")==-1)
                    {
                        firstpicurl= ctx+'profile/'+first.pic;
                    }
                    $("#first_baseinfos").html('<div class="i nfo_main" style="position: relative;"><div class="Bigbmp"><img style="border-radius: 5px; object-fit: cover; width:100%; height: 330px" src="' + firstpicurl + ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'" /></div>' +
                        '<div class="info_title">' +
                        '<a href="'+ctx+'baseinfos/detail/'+ first.id +'" target="_blank"><h3 class="layui-timeline-title" style="color:#fff; cursor: pointer;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">' +
                        ''+ first.title +'</h3>' +
                        '<span>'+ cutstr(delHtml(first.content), 120) +'</span></a>' +
                        '</div></div>');

                    for (var i = 1; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var picurl=v.pic

                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pic;
                        }
                        var li = '' +
                            '<li style="float: left;  margin:10px 0 10px 10px; width: 700px;"><a href="'+ctx+'baseinfos/detail/'+ v.id +'" target="_blank">' +
                            '<div class="layui-timeline-content layui-text" style="width: 20%; float: left; padding-left: 0px;"><img style="border-radius: 5px; object-fit: cover; width:100%; height: 97px" src="' + picurl + ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'" /></div>' +
                            '<div class="layui-timeline-content layui-text" style="width: 78%; float: right;  padding-left: 0px;">' +
                            '<h3 class="layui-timeline-title" style="color:#fff; margin-top:5px; cursor: pointer;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">' +
                            ''+ v.title +'</h3>' +
                            '<p style="color:#f5f5f5; line-height: 24px;">'+ cutstr(delHtml(v.content), 150) +'</p>' +
                            '</div></a>' +
                            '</li>';
                        $("#list_baseinfos").append(li);
                    }
                }
            }
        }
    );
}

// 查询最新供应/需求
function selectDemand(type) {
    $.ajax({
            type: "post",
            url: ctx + "demand/list",
            data: {
                "pageNum": 1, "pageSize": 4, type: type
            },
            success: function (data) {
                $("#list_demand").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var icon = '<svg style="vertical-align: middle;" t="1597459983967" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="4675" width="22" height="22"><path d="M438.63893333 402.4832h64.3968v-104.3328h36.9408v104.3328H629.33333333v-104.3328h36.4416v104.3328h66.3936v34.944h-66.3936V554.24h80.3712v34.4448H424.66133333V554.24h78.3744v-116.8128h-64.3968v-34.944z m101.3376 151.7568H629.33333333v-116.8128h-89.3568V554.24z m104.3328 52.9152c41.9328 46.9248 73.8816 88.3584 96.3456 123.3024l-31.9488 21.9648c-22.9632-37.9392-54.4128-80.3712-93.8496-127.296l29.4528-17.9712z m-126.2976 3.4944l32.9472 15.4752c-25.9584 48.9216-56.9088 91.3536-92.352 127.296l-30.9504-22.464c34.944-33.4464 65.3952-73.3824 90.3552-120.3072zM349.78133333 474.368a647.1552 647.1552 0 0 1-54.4128 63.8976l-11.9808-37.9392c54.4128-60.9024 93.8496-130.2912 118.8096-208.1664l33.9456 15.4752a594.4896 594.4896 0 0 1-49.4208 110.3232V753.92H349.78133333V474.368z" fill="#FF4D4F" p-id="4676"></path><path d="M591.89333333 49.9328l299.3472 172.8384a133.8816 133.8816 0 0 1 66.9504 115.9488v345.6384a133.8816 133.8816 0 0 1-66.9504 115.9488l-299.328 172.8a133.8816 133.8816 0 0 1-133.9008 0l-299.328-172.8A133.9008 133.9008 0 0 1 91.73333333 684.3392V338.7392a133.9008 133.9008 0 0 1 66.9504-115.968l299.328-172.8a133.8816 133.8816 0 0 1 133.9008 0zM853.01333333 244.832L591.89333333 94.112a133.8816 133.8816 0 0 0-133.9008 0L196.94933333 244.8128a133.8816 133.8816 0 0 0-66.9312 115.9488v301.5168a133.9008 133.9008 0 0 0 66.9312 115.9488l261.0816 150.72a133.8816 133.8816 0 0 0 133.9008 0l261.0816-150.7392a133.8624 133.8624 0 0 0 66.9504-115.9296V360.7808a133.8816 133.8816 0 0 0-66.9504-115.9488z" fill="#FF4D4F" p-id="4677"></path></svg>';
                        if(v.type == 1){
                            icon = '<svg t="1598321484022" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="4248" width="22" height="22"><path d="M512 1024C229.376 1024 0 794.624 0 512S229.376 0 512 0 1024 229.376 1024 512 794.624 1024 512 1024z m0-983.04C253.952 40.96 40.96 253.952 40.96 512S253.952 983.04 512 983.04 983.04 770.048 983.04 512 770.048 40.96 512 40.96z" p-id="4249" fill="#1296db"></path><path d="M765.952 479.232v36.864h-241.664l-20.48 40.96h221.184v126.976c0 32.768-16.384 49.152-49.152 49.152h-40.96l-8.192-36.864h36.864c16.384 0 20.48-8.192 20.48-24.576v-81.92h-94.208v135.168h-40.96v-135.168h-86.016v135.168h-40.96v-135.168H344.064v143.36h-40.96v-180.224h155.648l20.48-40.96H258.048v-36.864h507.904z m-32.768-253.952v32.768H532.48v36.864h221.184v118.784h-40.96V327.68H532.48v126.976h-40.96V327.68H311.296v86.016h-40.96V294.912H491.52v-32.768H294.912v-36.864h438.272z m-270.336 135.168v28.672H344.064v-28.672h118.784z m0 57.344v28.672H344.064v-28.672h118.784z m217.088-57.344v28.672h-118.784v-28.672h118.784z m4.096 57.344v28.672h-118.784v-28.672h118.784z" p-id="4250" fill="#1296db"></path></svg>';
                        }
                        var picurl=v.images

                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.images;
                        }
                        var li = '<li>' +
                            '<div class="index_box_ddy_box_con_icon"><a href="'+ ctx +'product/demandDetail/'+ v.id +'" target="_blank"><img src="' +picurl+ '" onerror="this.src=\'' + ctx + 'images/notfound.png\'" /></a></div>' +
                            '<div class="index_box_ddy_box_con_text" style="width:240px; margin-right: 0px;"><a href="'+ ctx +'product/demandDetail/'+ v.id +'" target="_blank"><p class="lab_content1" title="'+ v.title +'">' +
                            icon + v.title + '</p></a>' +
                            '<div class="index_box_box_jq">' +
                            '<span class="lab_content1"><i class="fa fa-money"></i>价格：<label style="color: #ff6229">' + v.price + (v.unit == null ? '元' : v.unit) + '</label></span>' +
                            '<span class="lab_content1"><i class="fa fa-info-circle"></i>数量：'+ v.supplydemandnumber + (v.numberunit == null ? '' : v.numberunit) +'</span>' +
                            '<span class="lab_content1"><i class="fa fa-calendar-o"></i>时间：' + Format(v.createdate, 'yyyy-MM-dd') + '</span>' +
                            '<a class="button" href="'+ ctx +'product/demandDetail/'+ v.id +'" target="_blank"><i class="fa fa-phone"></i>立即联系</a></div>' +
                            '</div>' +
                            '</li>';
                        $("#list_demand").append(li);
                    }
                }
            }
        }
    );
}

// 查询最新本地价格
function selectLocalPrice(id, pageNum) {
    $.ajax({
            type: "post",
            url: ctx + "subPrice/list",
            data: {
                "pageNum": pageNum, "pageSize": 5
            },
            success: function (data) {
                $(id).empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<tr data-index="0" class="">' +
                            '<td data-field="id" data-key="1-0-0" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-0">' + v.title + '</div>' +
                            '</td>' +
                            '<td data-field="username" data-key="1-0-1" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-1" style="color: red;">' + v.price + v.unit + '</div>' +
                            '</td>' +
                            '<td data-field="city" data-key="1-0-3" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-3">' + Format(v.createdate, 'yyyy-MM-dd') + '</div>' +
                            '</td>' +
                            '<td data-field="sign" data-key="1-0-4" data-minwidth="100" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-4">' + cutstr(v.address, 22) + '</div>' +
                            '</td>' +
                            '</tr>';
                        $(id).append(li);
                    }
                }
            }
        }
    );
}

// 市场价格
function selectMarket(id) {
    $.ajax({
            type: "post",
            url: ctx + "api/marketPrice",
            data: {
                "pageNum": 1, "pageSize": 5
            },
            success: function (data) {
                $(id).empty();
                if (data.data != null) {
                    for (var i = 0; i < data.data.length; i++) {
                        var v = data.data[i];
                        var li = '<tr data-index="0" class="">' +
                            '<td data-field="id" data-key="1-0-0" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-0">' + v.productName + '</div>' +
                            '</td>' +
                            '<td data-field="username" data-key="1-0-1" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-1" style="color: red;">' + v.price + v.priceUnit + '</div>' +
                            '</td>' +
                            '<td data-field="city" data-key="1-0-3" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-3">' + formatTime(v.issuanceTime/1000, 'Y-M-D') + '</div>' +
                            '</td>' +
                            '<td data-field="sign" data-key="1-0-4" data-minwidth="100" class="">' +
                            '<div class="layui-table-cell laytable-cell-1-0-4">' + cutstr(v.market, 22)+ '</div>' +
                            '</td>' +
                            '</tr>';
                        $(id).append(li);
                    }
                }
            }
        }
    );
}

// 查询优品数据
function selectProduct() {
    $.ajax({
            type: "post",
            url: ctx + "product/listData",
            data: {
                "pageNum": 1, "pageSize": 10, "isHot": 1
            },
            success: function (data) {
                $("#list_product").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li><a href="'+ ctx +'product/detail/'+ v.id +'" target="_blank"><img src="' + v.pics + '" />' +
                            '<div><p>' + cutstr(v.name, 20) + '</p><span>' + v.price.toFixed(2) + (v.unit == null ? '' : v.unit) + '</span></div>' +
                            '<p class="afdasf" style="color:#fff">立即联系</p></a>' +
                            '</li>';
                        $("#list_product").append(li);
                    }
                }
            }
        }
    );
}

// 查询最新问答数据
function selectQuestion() {
    $.ajax({
            type: "post",
            url: ctx + "agritech/questionList",
            data: {
                "pageNum": 1, "pageSize": 4
            },
            success: function (data) {
                $("#list_question").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var picicon='';
                        var line = '';
                        var addressDesc = "暂无";
                        if (i + 1 == data.rows.length) {
                            line = 'border:none';
                        }
                        if(v.pics != null && v.pics != ''){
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

                        var li = '<dl class="ptdt_list" style="' + line + '">' +
                            '<dt><img src="' + v.accountPic + '" onerror="this.src=ctx+\'/images/touxiang_img2.png\'"></dt>' +
                            '<dd>' +
                            '<p style="width:72%; float: left;"><a href="'+ ctx + 'agritech/questionDetail?id='+ v.id +'" target="_blank">' + picicon + cutstr(v.content, 56) + '</a></p><p style="color: #999; text-align: right">' + getTimer(v.createtime) + '</p>' +
                            '<p style="margin-top: 8px;">' +
                            '<em>' + v.nickname + '</em>' +
                            '<em><i class="fa fa-eye" style="margin-right: 3px; color: #ff9a4e"></i>' + v.readcount + '</em>' +
                            '<em><i class="fa fa-commenting" style="margin-right: 3px; color: #54a2de"></i>' + v.replyCount + '</em>' +
                            '<em><i class="fa fa-heart" style="margin-right: 3px; color: #ff7373"></i>' + v.likeCount + '</em>' +
                            '<em style="font-style: normal; color:#666; float: right;margin-right: 0px;"><i class="fa fa-map-marker" style="margin-right: 3px; color: #54a2de"></i>' + addressDesc + '</em>' +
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
//selectServiceRecord();
// 查询最新日志数据
function selectServiceRecord() {
    $.ajax({
            type: "post",
            url: ctx + "agritech/serviceList",
            data: {
                "pageNum": 1, "pageSize": 8, "type":1
            },
            success: function (data) {
                $("#list_serviceRecord").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li style="width: 280px;">' +
                            '<a href="'+ ctx +'agritech/serviceRecordDetail?id='+ v.id +'" target="_blank"><img src="' + (v.pics == null ? '' : "http://njtg.nercita.org.cn/"+v.pics.split(',')[0]) + '"></a>' +
                            '<div style="padding:6px 0;color:#979797">' +
                            '<h3 class="service_title">' +
                            '<a href="'+ ctx +'agritech/serviceRecordDetail?id='+ v.id +'" target="_blank">' + v.content + '</a></h3>' +
                            '<div class="box2_con_ext">' +
                            '<p class="service_address"><i class="fa fa-map-marker"></i>' + v.serviceplace + '</p>' +
                            '<p style="width:50%; float: left"><i class="fa fa-user-circle"></i>' + v.nickname + '</p>' +
                            '<p style="width:50%; float: left">' + getTimer(v.createtime) + '</p>' +
                            '</div>' +
                            '</div>' +
                            (v.typename != '' ? '<span class="tag">' + v.typeName + '</span>' : '') +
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
    $.ajax({
            type: "post",
            url: ctx + "agritech/agriInfoList",
            data: {
                "pageNum": 1, "pageSize": 6
            },
            success: function (data) {
                $("#list_agriInfo").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var address='青海省';
                        if(v.address != null){
                            address=v.address;
                        }
                        var li = '<li>' +
                            '<div class="index_box_ddy_box_con_icon"><a href="'+ ctx +'agritech/agriInfoDetail?id='+ v.id +'" target="_blank"><img src="' + (v.pics == null ? '' : "http://njtg.nercita.org.cn/"+v.pics.split(',')[0]) + '"></a></div>' +
                            '<div class="index_box_ddy_box_con_text">' +
                            '<p class="lab_content2"><a href="'+ ctx +'agritech/agriInfoDetail?id='+ v.id +'" target="_blank">' + v.content + '</a></p>' +
                            '<div class="index_box_box_jq">' +
                            '<span class="lab_content1"><i class="fa fa-map-marker"></i>' +address + '</span>' +
                            '<span style="width: 50%; padding-right: 0px; float: left; display: block; color:#6B6B6B;"><i class="fa fa-user-circle"></i>' + v.nickname + '</span>' +
                            '<span style="width: 50%; padding-right: 0px; float: left; display: block; color:#6B6B6B; text-align: right">' + getTimer(v.createtime) + '</span>' +
                            '</div>' +
                            '</div>' +
                            (v.typename != '' ? '<span class="tag">' + v.typename + '</span>' : '') +
                            '</li>';
                        $("#list_agriInfo").append(li);
                    }
                }
            }
        }
    );
}

// 获取首页问题积分排行榜
function getQuesScoreIndex() {
    $.ajax({
        type: "GET",
        url: ctx + "front/scoreList",
        data: {},
        dataType: "json",
        success: function (data) {
            var score = new Array();
            var user = new Array();
            var accoundids = new Array();
            $.each(data.result,
                function (i, v) {
                    score[i] = Math.round(v.score);
                    user[i] = v.nickName;
                    accoundids[i] = v.accountid;
                });
            var myChart = echarts.init(document.getElementById('score_list'));
            window.onresize = function () {
                myChart.resize();
            };
            option = {

                tooltip: {
                    trigger: 'item'
                },
                toolbox: {
                    show: false,
                    feature: {
                        dataView: {
                            show: true,
                            readOnly: false
                        },
                        restore: {
                            show: true
                        },
                        saveAsImage: {
                            show: true
                        }
                    }
                },
                calculable: true,
                grid: {
                    borderWidth: 0,
                    x: 60,
                    x2: 30,
                    y: 40,
                    y2: 50
                },
                yAxis: [{
                    type: 'value',
                    show: true
                }],
                xAxis: [{
                    type: 'category',
                    show: true,
                    data: user,
                    // inverse: true,
                    //设置字体倾斜
                    axisLabel: {
                        interval: 0,
                        rotate: -25,
                        //倾斜度 -90 至 90 默认为0
                        textStyle: {
                            color: "#666"
                        }
                    }
                }],
                series: [{
                    type: 'bar',
                    itemStyle: {
                        normal: {
                            color: function (params) {
                                var colorList = ['#C1232B', '#B5C334', '#FCCE10', '#E87C25', '#27727B', '#FE8463', '#9BCA63', '#FAD860', '#F3A43B', '#60C0DD', '#D7504B', '#C6E579', '#F4E001', '#F0805A', '#26C0C0', '#C1232B', '#B5C334', '#FCCE10', '#E87C25', '#27727B', '#FE8463', '#9BCA63', '#FAD860', '#F3A43B', '#60C0DD', '#D7504B', '#C6E579', '#F4E001', '#F0805A', '#26C0C0'];
                                return colorList[params.dataIndex]
                            },
                            label: {
                                show: true,
                                textStyle: {
                                    fontSize: '11',
                                    fontFamily: '微软雅黑',
                                },
                                position: 'top',
                                formatter: function (params) {
                                    var val = params.value;
                                    return val;
                                }
                            }
                        }
                    },
                    data: score
                }]
            };

            // 使用刚指定的配置项和数据显示图表。
            myChart.setOption(option);
            myChart.on('click',
                function (param) {
                    if (typeof param.dataIndex != 'undefined') {
                        var accoundid = accoundids[param.dataIndex];
                        showScoreDetail(accoundid, 1);
                    }
                });
        }
    });
}

// 查询最新小视频
function serviceVideo() {

    $("#servicevideo").html("");
    $("#firstvideo").html("");
    $.ajax({
            type: "post",
            url: ctx + 'video/list',
            data: {
                "pageNum": 1, "pageSize": 7
            },
            success: function (data) {
                var list = data.rows;
                if (list != null) {
                    var firstitem = list[0];
                    var first = '<div class="Springplowing_video_content" style=" border-radius: 5px;">' +
                        '<video id="cg_player" muted="true" oncontextmenu="return false;" width="469" height="305" style="object-fit: cover;" controlsList="nodownload" poster="' + firstitem.pics + '" controls="controls" autoplay="autoplay" loop>' +
                        '<source src="' + firstitem.video + '" type="video/mp4" />' +
                        '</video>' +
                        '</div>' +
                        '<div class="Springplowing_video_user" id="lab_user"><i class="fa fa-eye" style="margin-right: 5px; color: #666"></i>' + firstitem.readcount + '</div>' +
                        '<div class="Springplowing_video_time" id="lab_createtime"><i class="fa fa-calendar" style="margin-right: 5px;"></i>' + Format(firstitem.createdate, 'yyyy-MM-dd') + '</div>' +
                        '<div class="Springplowing_video_site"><a id="lab_site" style="color:#333333; cursor: pointer;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;" onclick="showVideo(\'' + firstitem.video + '\')">' + firstitem.title + '</a></div>';
                    $("#firstvideo").append(first);

                    for (var i = 1; i < list.length; i++) {
                        var item = list[i];
                        var li = '<li>' +
                            '<div class="Springplowing_video_content" style="border-radius: 5px; cursor: pointer" onclick="showVideo(\'' + item.video + '\')">' +
                            '<img width="222" height="120" src="' + item.pics + '"  style="object-fit: cover;" />' +
                            '<div class="icon_autoplay"><img src="/images/play.png" style="transition: all 0.3s;"></div>' +
                            '</div>' +
                            '<div class="Springplowing_video_user"><i class="fa fa-eye" style="margin-right: 5px; color: #666"></i>' + item.readcount + '</div>' +
                            '<div class="Springplowing_video_time"><i class="fa fa-calendar" style="margin-right: 5px;"></i>' + Format(item.createdate, 'yyyy-MM-dd') + '</div>' +
                            '<div class="Springplowing_video_site" title="' + item.title + '"><a style="color:#333333; cursor: pointer;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;" onclick="showVideo(\'' + item.video + '\')">' + ((item.title == '' || item.title == null) ? '' : item.title) + '</a></div>' +
                            '</li>';
                        $("#servicevideo").append(li);

                    }
                }
            }
        }
    );
}

// 查询企业数据
function selectCompany() {
    $.ajax({
            type: "post",
            url: ctx + "companyInfo/list",
            data: {
                "pageNum": 1, "pageSize": 4
            },
            success: function (data) {
                $("#list_company").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li><a href="'+ ctx +'companyInfo/detail/'+ v.id +'" target="_blank">' +
                            '<div class="index_ddy-co_icon"><img src="' + v.pic + '" style="object-fit: cover" onerror="this.src=\'' + ctx + 'images/company.jpg\'" /></div>' +
                            '<div class="index_ddy-co_text">' +
                            '<h1 class="index_ddy-co_title">' + v.name + '</h1>' +
                            '<p><span style="color:#666">联系人：</span>' + v.linkman + '</p>' +
                            '<p><span style="color:#666">联系方式：</span>' + v.phone + '</p>' +
                            '<p style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;"><span style="color:#666"></span>' + v.industry + '</p>' +
                            '</div>' +
                            '</a></li>';
                        $("#list_company").append(li);
                    }
                }
            }
        }
    );
}

// 查询名片数据
function selectTopic() {
    $.ajax({
            type: "post",
            url: ctx + "topic/list",
            data: {
                "pageNum": 1, "pageSize": 3
            },
            success: function (data) {
                $("#list_topic").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var click = '';
                        if(v.type == 2){
                            click = 'onclick=showVideo(\''+ v.linkUrl +'\')';
                        }
                        var li = '<div style="float:left; width:33.33%; text-align: center;">' +
                            '<img '+ click +' style="border-radius: 8px; height: 260px; cursor:pointer; width:96%;box-shadow:0px 0px 15px #cfcfcf;" src="' + v.pic + '"/>' +
                            '</div>';
                        $("#list_topic").append(li);
                    }
                }
            }
        }
    );
}

// 视频播放
function showVideo(videofile) {
    $("#cg_player")[0].pause();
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

// 查询问答排行数据
function selectQuestionOrder() {
    var colorArr = ['#b5c334', '#bce7b2', '#5fdc88', '#fadab4', '#fe8463', '#9bca63', '#fad860', '#f3a43b', '#60c0dd'];
    $.ajax({
            type: "post",
            url: ctx + "front/questionOrder",
            data: {},
            success: function (data) {
                $("#list_questionOrder").empty();
                if (data != null) {
                    var index = 1;
                    var count = 0;
                    for (var i = 0; i < data.length; i++) {
                        var v = data[i];
                        if (v.name == undefined) {
                            continue;
                        }
                        var li = '<li><i class="abtyew" style="background-color:' + colorArr[index - 1] + '">' + index + '</i><span style="width:140px; display: inline-block">' + v.name + '</span><span>' + v.count + '次</span></li>';
                        $("#list_questionOrder").append(li);
                        count += v.count;
                        index++;
                    }

                    $("#lab_allcount").html(count);
                    $("#lab_replycount").html((count * 0.96).toFixed(0));
                }
            }
        }
    );
}

// 饼图
function quesCountTag() {
    var counts = [
        {'count': 1677, 'name': '栽培管理'},
        {'count': 1247, 'name': '病虫草害'},
        {'count': 1047, 'name': '其他'},
        {'count': 904, 'name': '市场销售'},
        {'count': 726, 'name': '动物疫病'},
        {'count': 677, 'name': '品种选择'},
        {'count': 673, 'name': '养殖管理'},
        {'count': 360, 'name': '土壤肥料'},
    ];
    var legendArray = [];
    var dataArray = [];
    $.each(counts,
        function (i, v) {
            if (v.name != null && v.name != '') {
                legendArray[i] = v.name;
                var one = new Object();
                one.value = v.count;
                one.name = v.name;
                dataArray[i] = one;
            }
        });
    //显示分类
    optionPie = {
        tooltip: {
            trigger: 'item',
            formatter: "{a} <br/>{b} : {c} ({d}%)"
        },
        legend: {
            orient: 'vertical',
            x: 'right',
            y: 'center',
            data: legendArray
        },
        toolbox: {
            show: false
        },
        calculable: true,
        series: [{
            name: '问题分类',
            type: 'pie',
            radius: ['30%', '70%'],
            center: ['30%', '50%'],
            itemStyle: {
                normal: {
                    color: function (params) {
                        var colorList = ['#C1232B', '#B5C334', '#FCCE10', '#E87C25', '#27727B', '#FE8463', '#9BCA63', '#FAD860', '#F3A43B', '#60C0DD', '#D7504B', '#C6E579', '#F4E001', '#F0805A', '#26C0C0', '#C1232B', '#B5C334', '#FCCE10', '#E87C25', '#27727B', '#FE8463', '#9BCA63', '#FAD860', '#F3A43B', '#60C0DD', '#D7504B', '#C6E579', '#F4E001', '#F0805A', '#26C0C0'];
                        return colorList[params.dataIndex]
                    },
                    label: {
                        show: false
                    },
                    labelLine: {
                        show: false
                    }
                },
                emphasis: {
                    label: {
                        position: 'inner'
                    },
                    labelLine: {
                        show: false
                    }
                }
            },
            data: dataArray,
            selectedMode: 'single'
        }]
    };
    var pieChart = echarts.init(document.getElementById('pieChart'));
    window.onresize = function () {
        pieChart.resize();
    };
    pieChart.setOption(optionPie);
}


// 查询最新供应/需求
function selectVarietys(type) {
    $.ajax({
            type: "post",
            url: ctx + "varietys/listall",
            data: {
                "pageNum": 1, "pageSize": 4, type: type
            },
            success: function (data) {
                $("#list_varietys").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li>' +
                            '<div class="index_box_ddy_box_con_text" style="width:240px; margin-right: 0px;"><a href="'+ ctx +'varietys/detail/'+ v.id +'" target="_blank"><p class="lab_content1" title="'+ v.varietyName +'"><h4>' +
                            v.varietyName + '</h4></p></a>' +
                            '<div class="index_box_box_jq">' +
                            '<span class="lab_content1"><i class="fa fa-money"></i>作物：<label style="color: #ff6229">' + v.cropType  + '</label></span>' +
                            '<span class="lab_content1"><i class="fa fa-info-circle"></i>品种：'+ v.registrationNumber +'</span>' +
                            '<span class="lab_content1"><i class="fa fa-calendar-o"></i>时间：' + Format(v.createtime, 'yyyy-MM-dd') + '</span>' +
                            '</div>' +
                            '</li>';
                        $("#list_varietys").append(li);
                    }
                }
            }
        }
    );
}

function selectTransgenicinfo() {
    $("#list_transgenicinfo").html('<div class="loader"><span></span><span></span><span></span><span></span></div>');
    $.ajax({
            type: "post",
            url: ctx + "transgenicinfo/list",
            data: {
                "pageNum": 1, "pageSize": 8, "type":1
            },
            success: function (data) {
                $("#list_transgenicinfo").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var videourl=v.videofile
                        if (videourl.indexOf("http")==-1)
                        {
                           videourl= ctx+'profile/'+v.videourl;
                        }
                        var picurl=v.pic
                        if (picurl.indexOf("http")==-1)
                        {
                            picurl= ctx+'profile/'+v.pic;
                        }
                        var li = '<li style="width: 280px;"><a href="javascript:void(0)" onclick="showVideo2(\'' + videourl + '\')">' +
                            '<img src="' + picurl + '">' +
                            '<div style="padding:6px 0;color:#979797">' +
                            '<h3 class="service_title">' + v.title + '</h3>' +
                            '<p style="width:50%; float: left"><i class="fa fa-user-circle"></i>' + v.author + '</p>' +
                            '<p style="width:50%; float: left">' + getTimer(v.createtime) + '</p>' +
                            '</div>' +
                            '</div>' +
                            (v.tag != '' ? '<span class="tag">' + v.tag + '</span>' : '') +
                            '</a></li>';
                        $("#list_transgenicinfo").append(li);
                    }
                }
            }
        }
    );
}

// 页面加载完成后，使用 layui.use 加载 layer 模块
layui.use(['layer'], function(){
    var layer = layui.layer; // ✅ 获取 layer 模块

    // 将 showVideo2 挂载到 window，以便在 HTML 中调用
    window.showVideo2 = function(videofile) {
        var uniqueId = 'videoPlayer_' + new Date().getTime();

        (function() {
            var localPlayerInstance = null;

            // ✅ 使用这里的 layer，而不是 top.layer
            var index = layer.open({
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
                    if (typeof Plyr !== 'undefined' && videoElement) {
                        localPlayerInstance = new Plyr(videoElement);
                    }
                },
                end: function () {
                    if (localPlayerInstance) {
                        localPlayerInstance.pause();
                        localPlayerInstance.destroy();
                        localPlayerInstance = null;
                    }
                    var video = document.getElementById(uniqueId);
                    if (video) {
                        video.pause();
                        video.src = '';
                        video.load();
                        video.remove();
                    }
                }
            });
        })();
    };
});