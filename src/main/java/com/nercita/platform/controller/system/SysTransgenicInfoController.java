package com.nercita.platform.controller.system;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.TransgenicInfo;
import com.nercita.platform.mapper.TransgenicInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**2023-8-29
 * 培训课堂管理类
 * @author 顾静秋
 */
@Controller
@RequestMapping("/system/transgenic")
public class SysTransgenicInfoController extends BaseController {
    private String prefix = "system/transgenic";

    @Autowired
    private TransgenicInfoMapper mapper;

    /**
     * 列表跳转
     *
     * @return
     */
    @GetMapping()
    public String view(ModelMap map, Integer typeid) {
        map.put("typeid", typeid);
        return prefix + "/list";
    }

    /**
     * 列表查询
     */
    @RequestMapping("/list")
    @ResponseBody
    public TableDataInfo list(TransgenicInfo model) {
        startPage();
        List<TransgenicInfo> list = mapper.selectAll(MapDataUtil.objectToMap(model));
        return getDataTable(list);
    }

    /**
     * 添加跳转
     */
    @GetMapping("/edit")
    public String edit(ModelMap mmap, Integer typeid) {
        mmap.put("typeid", typeid);
        mmap.put("model", new TransgenicInfo());
        return prefix + "/edit";
    }

    /**
     * 修改跳转
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", mapper.selectByPrimaryKey(id));
        }
        return prefix + "/edit";
    }

    /**
     * 添加/修改处理
     */
    @PostMapping("/editSave")
    @ResponseBody
    public AjaxResult editSave(TransgenicInfo model) {
        if (model.getId() == null) {
            model.setTypeid(7);
            model.setAccountid(getUserId().intValue());
            return toAjax(mapper.insertSelective(model));
        } else {
            return toAjax(mapper.updateByPrimaryKeySelective(model));
        }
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

    /**
     * 删除
     */
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mapper.deleteByPrimaryKey(ids));
    }
}
