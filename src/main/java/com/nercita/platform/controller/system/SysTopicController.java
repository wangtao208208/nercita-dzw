package com.nercita.platform.controller.system;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.Topic;
import com.nercita.platform.service.ITopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 信息类 信息操作处理
 * @author wangll
 */
@Controller
@RequestMapping("/system/topic")
public class SysTopicController extends BaseController {
    private String prefix = "system/topic";

    @Autowired
    private ITopicService service;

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
    public TableDataInfo list(Topic model) {
        Map<String, Object> map = MapDataUtil.objectToMap(model);
        startPage();
        List<Topic> list = service.selectAll(map);
        return getDataTable(list);
    }

    /**
     * 添加跳转
     */
    @GetMapping("/edit")
    public String edit(ModelMap mmap, Integer type) {
        if(type == null){
            type = 0;
        }
        mmap.put("type", type);
        mmap.put("model", new Topic());

        String url =  prefix + "/edit";
        if(type.equals(1)){
            return prefix + "/editList";
        }else if(type.equals(2)){
            return prefix + "/editVideo";
        }else if(type.equals(3)){
            return prefix + "/editLink";
        }
        return url;
    }

    /**
     * 修改跳转
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Integer type, ModelMap mmap) {
        if(type == null){
            type = 0;
        }

        if (id != null) {
            mmap.put("model", service.selectByPrimaryKey(id));
        }

        String url =  prefix + "/edit";
        if(type.equals(1)){
            return prefix + "/editList";
        }else if(type.equals(2)){
            return prefix + "/editVideo";
        }else if(type.equals(3)){
            return prefix + "/editLink";
        }
        return url;
    }

    /**
     * 添加/修改处理
     */
    @PostMapping("/editSave")
    @ResponseBody
    public AjaxResult editSave(Topic model) {
        if (model.getId() == null) {
            return toAjax(service.insertSelective(model));
        } else {
            return toAjax(service.updateByPrimaryKeySelective(model));
        }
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

    /**
     * 删除
     */
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(service.deleteByPrimaryKey(ids));
    }
}
