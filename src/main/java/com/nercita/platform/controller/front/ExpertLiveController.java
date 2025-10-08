package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.ExpertLive;
import com.nercita.platform.service.IExpertLiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 信息类 信息操作处理
 * @author wangll
 */
@Controller
@RequestMapping("/expertLive")
public class ExpertLiveController extends BaseController {
    private String prefix = "front/expertLive";

    @Autowired
    private IExpertLiveService service;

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
    public TableDataInfo list(ExpertLive model) {
//        model.setState(5);
        startPage();
        List<ExpertLive> list = service.selectAll(MapDataUtil.objectToMap(model));
        return getDataTable(list);
    }
}
