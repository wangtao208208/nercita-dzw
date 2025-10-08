// 页面载入加载
$(function () {
    // 查询最新数据
    selectProduct();

    // 推荐
    selectHot();

    selectDemand();
});

// 查询最新数据
function selectProduct() {
    $('#content ul').each(function (i) {
        var ul = $(this);
        var categoryId = $(ul).data('id');

        $.ajax({
                type: "post",
                url: ctx + "product/listData",
                data: {
                    "pageNum": 1, "pageSize": 5, categoryId: categoryId
                },
                success: function (data) {
                    $(ul).empty();
                    if (data.rows != null) {
                        for (var i = 0; i < data.rows.length; i++) {
                            var v = data.rows[i];
                            var li = '<li><a href="'+ ctx +'product/detail/'+ v.id +'" target="_blank">' +
                                '<div class="Bigbmp"><img src="' + v.pics + ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'""></div>' +
                                '<h4>' + v.name + '</h4>' +
                                '<div class="price">' + v.price.toFixed(2) + (v.unit == null ? '元' : v.unit) + '</div>' +
                                '</a></li>';

                            $(ul).append(li);
                        }

                        if (data.rows.length == 0) {
                            var li = '<li style="width:100%; text-align: center; height: 50px; line-height: 50px; background-color: #fff">暂无数据...</li>';

                            $(ul).append(li);
                        }
                    }
                }
            }
        );
    });
}

// 查询推荐
function selectHot() {
    $.ajax({
            type: "post",
            url: ctx + "product/listData",
            data: {
                "pageNum": 1, "pageSize": 5, "isHot": 1
            },
            success: function (data) {
                $("#list_hot").empty();
                if (data.rows != null) {
                    for (var i = 0; i < data.rows.length; i++) {
                        var v = data.rows[i];
                        var li = '<li><a href="'+ ctx +'product/detail/'+ v.id +'" target="_blank">' +
                            '<div class="Bigbmp"><img src="' + v.pics + ' "onerror="this.src=\'' + ctx + 'images/notfound.png\'"" /></div>' +
                            '<h4>' + v.name + '</h4>' +
                            '</a></li>';
                        $("#list_hot").append(li);
                    }
                }
            }
        }
    );
}

// 查询交易圈
function selectDemand(type) {
    $.ajax({
            type: "post",
            url: ctx + "demand/list",
            data: {
                "pageNum": 1, "pageSize": 9, type: type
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
                        var li = '<li>' +
                            '<div class="index_box_ddy_box_con_icon"><a href="'+ ctx +'product/demandDetail/'+ v.id +'" target="_blank"><img src="' + v.images + '" onerror="this.src=\'' + ctx + 'images/notfound.png\'" /></a></div>' +
                            '<div class="index_box_ddy_box_con_text" style="width:200px; margin-right: 0px;"><a href="'+ ctx +'product/demandDetail/'+ v.id +'" target="_blank"><p class="lab_content1" title="'+ v.title +'">' +
                            icon + v.title + '</p></a>' +
                            '<div class="index_box_box_jq">' +
                            '<span class="lab_content1"><i class="fa fa-money"></i>价格：<label style="color: #ff6229">' + v.price + (v.unit == null ? '元' : v.unit) + '</label></span>' +
                            '<span class="lab_content1"><i class="fa fa-info-circle"></i>数量：'+ v.supplydemandnumber+ (v.numberunit == null ? '' : v.numberunit) +'</span>' +
                            '<span class="lab_content1"><i class="fa fa-calendar-o"></i>发布时间：' + Format(v.createdate, 'yyyy-MM-dd') + '</span>' +
                            '</div>' +
                            '</div>' +
                            '</li>';
                        $("#list_demand").append(li);
                    }
                }
            }
        }
    );
}
