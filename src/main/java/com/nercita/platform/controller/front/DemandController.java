package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.Demand;
import com.nercita.platform.service.IDemandService;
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
@RequestMapping("/demand")
public class DemandController extends BaseController {
    private String prefix = "front/demand";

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
}
