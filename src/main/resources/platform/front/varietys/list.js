layui.use(['form', 'layer', 'laydate', 'table', 'laytpl'], function () {
    var form = layui.form,
        layer = parent.layer === undefined ? layui.layer : top.layer,
        $ = layui.jquery,
        laydate = layui.laydate,
        laytpl = layui.laytpl,
        table = layui.table;

    //列表数据
    var tableIns = table.render({
        elem: '#list',
        url: ctx + 'front/varietys//list',
        cellMinWidth: 60,	//全局定义常规单元格的最小宽度，layui 2.2.1 新增
        page: true,
        id: "listTable",
        cols: [[
            {type: 'numbers',title: '序号' },
            // {field: 'images', width: 130,height:130, title: '图片', align: "center", templet: '#pic'},
            {field: 'varietyName', width: 180, title: '品种名称', align: 'center'},
            {field: 'createTime', width: 180, title: '发布时间', align: 'center'}
        ]]
    });

    //搜索
    $(".search_btn").on("click", function () {
        table.reload("listTable", {
            page: {
                curr: 1 //重新从第 1 页开始
            },
            where: {
                cropType: $("#cropType").val() , //搜索的关键字
                characteristics: $("#characteristics").val()  //搜索的关键字
            }
        });
    });
});