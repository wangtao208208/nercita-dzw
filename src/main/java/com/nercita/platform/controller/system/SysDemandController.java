package com.nercita.platform.controller.system;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.Demand;
import com.nercita.platform.service.IDemandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 信息类 信息操作处理
 * @author wangll
 */
@Controller
@RequestMapping("/system/demand")
public class SysDemandController extends BaseController {
    private String prefix = "system/demand";

    @Autowired
    private IDemandService service;

    /**
     * 列表跳转
     *
     * @return
     */
    @GetMapping()
    public String view(ModelMap map, Integer type) {
        map.put("type", type);
        return prefix + "/list";
    }

    /**
     * 列表查询
     */
    @RequestMapping("/list")
    @ResponseBody
    public TableDataInfo list(Demand model) {
       // model.setXzqhcode("440200");
        startPage();
        List<Demand> list = service.selectAll(MapDataUtil.objectToMap(model));
        return getDataTable(list);
    }

    /**
     * 添加跳转
     */
    @GetMapping("/edit")
    public String edit(ModelMap mmap, Integer type) {
        mmap.put("type", type);
        mmap.put("model", new Demand());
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
    public AjaxResult editSave(Demand model) {
        if (model.getId() == null) {
            model.setAccountid(getUserId().intValue());
            model.setServicename(getSysUser().getNickname());
            model.setXzqhcode("1309");
            model.setCreatedate(new Date());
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
