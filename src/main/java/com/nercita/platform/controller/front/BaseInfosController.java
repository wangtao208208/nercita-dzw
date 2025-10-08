package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.BaseInfos;
import com.nercita.platform.domain.TransgenicInfo;
import com.nercita.platform.domain.system.User;
import com.nercita.platform.service.CropVarietiesService;
import com.nercita.platform.service.IBaseInfosService;
import com.nercita.platform.service.impl.BaseInfosServiceImpl;
import com.nercita.platform.service.system.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 信息类 信息操作处理
 *
 * @author wangll
 */
@Controller
@RequestMapping("/baseinfos")
public class BaseInfosController extends BaseController {
    private String prefix = "front/baseinfos";

    @Autowired
    private IBaseInfosService service;
    @Autowired
    private IUserService UserService;

    /**
     * 列表跳转
     *
     * @return
     */
    @GetMapping("")
    public String view(ModelMap map, Integer typeid, String source) {
        map.put("typeid", typeid == null ? 1 : typeid);
        map.put("source", source);
        return prefix + "/index";
    }

    /**
     * 体系成效
     *
     * @return
     */
    @GetMapping("/tixi")
    public String tixi(ModelMap map, Integer typeid, String source) {
        map.put("typeid", typeid == null ? 9 : typeid);
        map.put("source", source);
        return prefix + "/tixi";
    }

    /**
     * 典型人物
     *
     * @return
     */
    @GetMapping("/renwu")
    public String renwu(ModelMap map, Integer typeid, String source) {
        map.put("typeid", typeid == null ? 5 : typeid);
        map.put("source", source);
        return prefix + "/renwu";
    }

    /**
     * 列表查询
     */
    @RequestMapping("/list")
    @ResponseBody
    public TableDataInfo list(BaseInfos model) {
        startPage();
        List<BaseInfos> list = service.selectAll(MapDataUtil.objectToMap(model));
        TableDataInfo pages = getDataTable(list);
        return pages;
    }


    /**
     * 用户推荐
     */
    @RequestMapping("/listTj")
    @ResponseBody
    public TableDataInfo listTj(BaseInfos model) {
        List<User> products = UserService.selectProductsByAccountId("10920");
        StringBuilder sql = new StringBuilder("select * from my_base_infos where 1=1 and ");
        for(User user : products){
            sql.append("title like '%").append(user.getIndustry()).append("%' or  ");
        }
        sql = new StringBuilder(sql.length() > 0 ? sql.substring(0, sql.length() - 4) : sql.toString());

        Map<String,Object> map = new HashMap<>();
        map.put("sql",sql);
        startPage();
        BaseInfosServiceImpl impl =(BaseInfosServiceImpl)service;
        List<BaseInfos> list = impl.selectBySql(map);
        return getDataTable(list);
    }


    /**
     * 详情跳转
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Integer id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", service.selectByPrimaryKey(id));
        }
        return prefix + "/detail";
    }
}
