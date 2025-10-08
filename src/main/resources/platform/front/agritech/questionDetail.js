$(function () {
    selectData();
});

// 查询数据
function selectData() {
    $.ajax({
            type: "post",
            url: ctx + "api/quesDetail",
            data: {
                id: id
            },
            success: function (data) {
                $("#list").empty();
                if (data.replys.result != null) {
                    for (var i = 0; i < data.replys.result.length; i++) {
                        var v = data.replys.result[i];
                        var addressDesc = "暂无";
                        if (v.address != null && v.address != "" && (typeof v.address != 'undefined')) {
                            var address = $.parseJSON(v.address);
                            addressDesc = "";
                            if (address.Province != null && (typeof address.Province != 'undefined')) addressDesc += address.Province;
                            if (address.City != null && (typeof address.City != 'undefined')) addressDesc += address.City;
                            if (address.County != null && (typeof address.County != 'undefined')) addressDesc += address.County;
                            if (address.Town != null && (typeof address.Town != 'undefined')) addressDesc += address.Town;
                        }

                        var li =
                            '<li style="border-radius: 0; box-shadow: none; padding: 0;">' +
                            '<div class="keyword clearfix"></div>' +
                            '<div class="reply"><span class="content">' +
                            '<svg t="1597659493347" style="vertical-align: text-bottom; margin-right: 10px;" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="2679" width="24"' +
                            ' height="24"><path d="M341.333333 642.844444h290.133334v85.333334H341.333333zM364.088889 506.311111h238.933333c-45.511111-28.444444-85.333333-56.888889-119.466666-85.333333-34.133333 28.444444-73.955556 56.888889-119.466667 85.333333z"' +
                            'p-id="2680" fill="#29bc28"></path><path d="M512 0C227.555556 0 0 227.555556 0 512c0 261.688889 199.111111 477.866667 455.111111 506.311111v5.688889h568.888889V512c0-284.444444-227.555556-512-512-512z m34.133333 221.866667l45.511111 11.377777-17.066666 51.2h187.733333v39.822223h-102.4c17.066667 22.755556 28.444444 45.511111 34.133333 68.266666l-39.822222 17.066667c-11.377778-28.444444-28.444444-56.888889-45.511111-79.644444h-56.888889c-11.377778 11.377778-22.755556 28.444444-34.133333 45.511111l-39.822222-22.755556c34.133333-39.822222 56.888889-79.644444 68.266666-130.844444z m-256 0l45.511111 11.377777c-11.377778 17.066667-17.066667 28.444444-22.755555 45.511112h170.666667v39.822222H392.533333c11.377778 22.755556 22.755556 39.822222 28.444445 56.888889l-39.822222 17.066666-34.133334-68.266666h-51.2c-17.066667 28.444444-34.133333 56.888889-51.2 79.644444l-39.822222-22.755555c39.822222-51.2 68.266667-102.4 85.333333-159.288889z m381.155556 580.266666H625.777778v-28.444444H341.333333v28.444444h-45.511111v-199.111111h375.466667v199.111111z m79.644444-227.555555c-39.822222-17.066667-85.333333-34.133333-119.466666-56.888889v28.444444H341.333333v-28.444444c-34.133333 17.066667-73.955556 39.822222-119.466666 56.888889l-22.755556-39.822222C307.2 494.933333 398.222222 443.733333 466.488889 381.155556h28.444444c79.644444 62.577778 170.666667 113.777778 273.066667 153.6l-17.066667 39.822222z"' +
                            'p-id="2681" fill="#29bc28"></path></svg>' +
                            '' + v.content + '</span></div>' +
                            '<div class="author clearfix">' +
                            '<span class="smallbmp"><img src="' + v.accountPic + '" onerror="this.src=\'/images/touxiang_img2.png\'"></span>' +
                            '<span class="name">' + v.accountName + '</span>' +
                            '<span class="dress">地址：' + addressDesc + '</span>' +
                            '<span class="time">' + getTimer(v.time) + '</span>' +
                            '<span><i class="fa fa-commenting" style="margin-right: 3px; color: #54a2de"></i>' + v.replyCount + '</span>' +
                            '<span><i class="fa fa-heart" style="margin-right: 3px; margin-left: 10px; color: #ff7373"></i>' + v.likeCount + '</span></div>' +
                            '<hr/>' +
                            '</li>';

                        $("#list").append(li);
                    }
                }
            }
        }
    );
}
