package com.nercita.platform.controller.system;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.Product;
import com.nercita.platform.service.IBoardIndustryService;
import com.nercita.platform.service.IProductService;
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
@RequestMapping("/system/product")
public class SysProductController extends BaseController {
    private String prefix = "system/product";

    @Autowired
    private IProductService service;
    @Autowired
    private IBoardIndustryService boardIndustryService;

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
    public TableDataInfo list(Product model) {
        model.setXzqhcode("1309");
        model.setTypeId(3);
        startPage();
        List<Product> list = service.selectAll(MapDataUtil.objectToMap(model));
        return getDataTable(list);
    }

    /**
     * 添加跳转
     */
    @GetMapping("/edit")
    public String edit(ModelMap mmap, Integer typeid) {
        mmap.put("typeid", typeid);
        mmap.put("type", 5);
        mmap.put("typeList", boardIndustryService.selectAll(mmap));
        mmap.put("model", new Product());
        return prefix + "/edit";
    }

    /**
     * 修改跳转
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, ModelMap mmap) {
        if (id != null) {
            mmap.put("type", 5);
            mmap.put("typeList", boardIndustryService.selectAll(mmap));
            mmap.put("model", service.selectByPrimaryKey(id));
        }
        return prefix + "/edit";
    }

    /**
     * 添加/修改处理
     */
    @PostMapping("/editSave")
    @ResponseBody
    public AjaxResult editSave(Product model) {
        if (model.getId() == null) {
            model.setAccountId(getUserId().intValue());
            model.setXzqhcode("1309");
            model.setTypeId(3);
            model.setCreateTime(new Date());
            model.setProductSn(System.currentTimeMillis()+"");
            model.setAuditStatus(1);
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
