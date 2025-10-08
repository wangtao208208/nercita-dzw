$(function () {
    selectData();
});

// 查询数据
function selectData() {
    $.ajax({
            type: "post",
            url: ctx + "api/threadDetail",
            data: {
                id: id
            },
            success: function (data) {
                $("#name").html(data.model.accountname);
                $("#title").html(data.model.title);
                $("#readCount").html(data.model.readcount);
                $("#createTime").html(getTimer(data.model.createtime));
                $("#content").html(data.model.content);
            }
        }
    );
}
