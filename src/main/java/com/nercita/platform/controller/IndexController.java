package com.nercita.platform.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.platform.domain.system.Menu;
import com.nercita.platform.domain.system.SystemAccount;
import com.nercita.platform.service.system.IMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 首页 业务处理
 *
 * @author wangll
 */
@Controller
public class IndexController extends BaseController {

    @Autowired
    private IMenuService menuService;

    /**
     * 首页
     */
    @GetMapping("")
    public String front(ModelMap map) {
        return "front/index";
    }

    /**
     * 系统首页
     */
    @GetMapping("/system")
    public String index(ModelMap mmap) {
        // 取身份信息
        SystemAccount user = getSysUser();

        // 根据用户id取出一级导航
        List<Menu> menus = menuService.selectMenusByUser(user, false);
        mmap.put("menus", menus);
        mmap.put("user", user);
        mmap.put("face", getUserRoleKey());

        return "system/index";
    }


    /**
     * 获取二三级菜单
     *
     * @return
     */
    @GetMapping("/menus")
    @ResponseBody
    public JSONObject menus() {
        // 取身份信息
        SystemAccount user = getSysUser();

        List<Menu> menus = menuService.selectMenusByUser(user, true);

        JSONObject menuall = new JSONObject();
        for (Menu menu : menus) {
            JSONArray jmenu = new JSONArray();
            for (Menu cmenu : menu.getChildren()) {
                jmenu.add(JSONObject.toJSON(cmenu));
            }
            menuall.put("menu" + menu.getMenuId() + "", jmenu);
        }

        return menuall;
    }

    /**
     * 信息管理
     *
     * @param mmap
     */
    @GetMapping("/main")
    public String main(ModelMap mmap) {
        // 普通用户
        return "index/main";
    }
}
