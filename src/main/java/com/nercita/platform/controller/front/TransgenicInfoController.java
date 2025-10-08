package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.TransgenicInfo;
import com.nercita.platform.domain.system.User;
import com.nercita.platform.mapper.TransgenicInfoMapper;
import com.nercita.platform.service.system.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/transgenicinfo")
public class TransgenicInfoController extends BaseController {
    private String prefix = "front/transgenicinfo";

    @Autowired
    private TransgenicInfoMapper mapper;
    @Autowired
    private IUserService UserService;

    /**
     * 列表跳转
     *
     * @return
     */
    @GetMapping()
    public String view(ModelMap map, Integer typeid) {
        map.put("typeid", typeid);
        return prefix + "/index";
    }

    /**
     * 列表查询
     */
    @RequestMapping("/list")
    @ResponseBody
    public TableDataInfo list(TransgenicInfo model) {
        startPage();
        Map map = MapDataUtil.objectToMap(model);
        List<TransgenicInfo> list = mapper.selectAll(map);
        return getDataTable(list);
    }


    /**
     * 用户推荐
     */
    @RequestMapping("/listTj")
    @ResponseBody
    public TableDataInfo listTj(TransgenicInfo model) {
        List<User> products = UserService.selectProductsByAccountId("10920");
        StringBuilder sql = new StringBuilder("select * from transgenic_info where 1=1 and ");
        for(User user : products){
            sql.append("title like '%").append(user.getIndustry()).append("%' or  ");
        }
        sql = new StringBuilder(sql.length() > 0 ? sql.substring(0, sql.length() - 4) : sql.toString());

        Map<String,Object> map = new HashMap<>();
        map.put("sql",sql);
        startPage();
        List<TransgenicInfo> list = mapper.selectBySql(map);
        return getDataTable(list);
    }
    /**
     * 详情跳转
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Integer id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", mapper.selectByPrimaryKey(id));
        }
        return prefix + "/detail";
    }

}
