package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.CompanyInfo;
import com.nercita.platform.service.ICompanyInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 信息类 信息操作处理
 * @author wangll
 */
@Controller
@RequestMapping("/companyInfo")
public class CompanyInfoController extends BaseController {
    private String prefix = "front/index";

    @Autowired
    private ICompanyInfoService service;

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
    public TableDataInfo list(CompanyInfo model) {
        startPage();
        List<CompanyInfo> list = service.selectAll(MapDataUtil.objectToMap(model));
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
        return prefix + "/companyDetail";
    }
}
