package com.nercita.platform.controller.system;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.BaseInfos;
import com.nercita.platform.domain.SgBugDisease;
import com.nercita.platform.mapper.SgBugDiseaseMapper;
import com.nercita.platform.service.IBoardIndustryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * 病虫害
 */
@Controller
@RequestMapping("/system/bugDisease")
public class BugDiseaseController extends BaseController {
    private String prefix = "system/bugDisease";

    @Autowired
    private SgBugDiseaseMapper service;

    /**
     * 列表跳转
     *
     * @return
     */
    @GetMapping()
    public String view(ModelMap map, Integer typeid, String source) {
        map.put("typeid", typeid);
        map.put("source", source);
        return prefix + "/list";
    }

    /**
     * 列表查询
     */
    @RequestMapping("/list")
    @ResponseBody
    public TableDataInfo list(HashMap<String, Object> params) {
        getParameterMap(params);
        startPage();
        List<SgBugDisease> list = service.selectMap(params);
        return getDataTable(list);
    }

    /**
     * 添加跳转
     */
    @GetMapping("/edit")
    public String edit(ModelMap mmap, Integer typeid) {
        mmap.put("typeid", typeid);
        mmap.put("model", new SgBugDisease());
        return prefix + "/edit";
    }

    /**
     * 修改跳转
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", service.selectByPrimaryKey(id));
        }
        return prefix + "/edit";
    }

    /**
     * 添加/修改处理
     */
    @PostMapping("/editSave")
    @ResponseBody
    public AjaxResult editSave(SgBugDisease model) {
        if (model.getId() == null) {
            model.setUserId(getUserId().intValue());
            model.setCreateTime(new Date());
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
    public AjaxResult remove(Integer ids) {
        return toAjax(service.deleteByPrimaryKey(ids));
    }
}
