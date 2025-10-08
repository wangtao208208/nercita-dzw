package com.nercita.platform.controller.system;

import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.CropVarieties;
import com.nercita.platform.domain.SgBugDisease;
import com.nercita.platform.mapper.CropVarietiesMapper;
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
@RequestMapping("/system/cropVarietys")
public class CropVarietysController extends BaseController {
    private String prefix = "system/cropVarietys";

    @Autowired
    private CropVarietiesMapper service;;

    /**
     * 列表跳转
     *
     * @return
     */
    @GetMapping()
    public String view(ModelMap map, String cropType, String varietyName) {
        map.put("cropType", cropType);
        map.put("varietyName", varietyName);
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
        List<CropVarieties> list = service.selectMap(params);
        return getDataTable(list);
    }

    /**
     * 添加跳转
     */
    @GetMapping("/edit")
    public String edit(ModelMap mmap, Integer typeid) {
        mmap.put("typeid", typeid);
        mmap.put("model", new CropVarieties());
        return prefix + "/edit";
    }

    /**
     * 修改跳转
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") String id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", service.selectById(id));
        }
        return prefix + "/edit";
    }

    /**
     * 添加/修改处理
     */
    @PostMapping("/editSave")
    @ResponseBody
    public AjaxResult editSave(CropVarieties model) {
        if (model.getId()==null || model.getId().isEmpty()) {
            Date date = new Date();
            model.setCreatetime(date);
            model.setUpdatetime(date);
            return toAjax(service.insert(model));
        } else {
            return toAjax(service.updateById(model));
        }
    }

    /**
     * 详情跳转
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") String id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", service.selectById(id));
        }
        return prefix + "/detail";
    }

    /**
     * 删除
     */
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String id) {
        return toAjax(service.deleteByIds(id));
    }
}
