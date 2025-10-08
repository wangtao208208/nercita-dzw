window.onload = function () {
    var location = getElementsClass("childrenBody")[0];
    var topmenu, leftmenu;
    if (window.sessionStorage.getItem("topmenu") != undefined && window.sessionStorage.getItem("leftmenu") != undefined) {
        topmenu = window.sessionStorage.getItem("topmenu");
        leftmenu = window.sessionStorage.getItem("leftmenu");

        //console.log(topmenu + "-->" + leftmenu);

        if (location != undefined) {
            location.insertAdjacentHTML('afterBegin', '<div class="location">' +
                '<i class="fa fa-tags"></i>' +
                '<label>' + topmenu + '</label><i class="fa fa-angle-right"></i><label>' + leftmenu + '</label>' +
                '<a alt="点击刷新当前页面" onmouseover="addclass(this)" onmouseleave="removeclass(this)" style="float: right; color:#666; padding-right:10px;" href="#" onclick="ref()" class="roll-nav roll-right"><i class="fa fa-refresh"></i>刷新</a>' +
                '<hr>' +
                '</div>');
        }
    }
}

function ref() {
    window.parent.document.getElementById("refreshThis").click()
}

function addclass(cur) {
    cur.firstChild.className = 'fa fa-spin fa-refresh';
}

function removeclass(cur) {
    cur.firstChild.className = 'fa fa-refresh';
}

function getElementsClass(classnames) {
    var classobj = new Array();//定义数组
    var classint = 0;//定义数组的下标
    var tags = document.getElementsByTagName("*");//获取HTML的所有标签

    for (var i in tags) {//对标签进行遍历
        if (tags[i].nodeType == 1) {//判断节点类型
            if (tags[i].getAttribute("class") == classnames)//判断和需要CLASS名字相同的，并组成一个数组
            {
                classobj[classint] = tags[i];
                classint++;
            }
        }
    }
    return classobj;//返回组成的数组
}



