package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.BoardIndustry;
import com.nercita.platform.domain.SgBugDisease;
import com.nercita.platform.mapper.SgBugDiseaseMapper;
import com.nercita.platform.service.IBoardIndustryService;
import com.nercita.platform.service.IDemandService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;

/**
 * 信息类 信息操作处理
 * @author wangll
 */
@Controller
@RequestMapping("/disease")
public class DiseaseController extends BaseController {
    private String prefix = "front/disease";

    @Autowired
    private SgBugDiseaseMapper service;
    @Autowired
    private IDemandService demandService;
    @Autowired
    private IBoardIndustryService boardIndustryService;

    /**
     * 列表跳转
     *
     * @return
     */
    @GetMapping()
    public String view(ModelMap map) {
        return prefix + "/list";
    }


    /**
     * 交易圈详情跳转
     */
    @GetMapping("/demandDetail/{id}")
    public String demandDetail(@PathVariable("id") Integer id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", demandService.selectByPrimaryKey(id));
        }
        return prefix + "/demandDetail";
    }

    /**
     * 商品更多
     * @param map
     * @return
     */
    @GetMapping("list")
    public String list(ModelMap map, Integer categoryId) {

        BoardIndustry industry = boardIndustryService.selectByPrimaryKey(categoryId);

        map.put("industry", industry);
        return prefix + "/list";
    }

    /**
     * 列表查询
     */
    @RequestMapping("/industryType")
    @ResponseBody
    public TableDataInfo industryType(BoardIndustry model) {
        model.setType(5);
        startPage();
        List<BoardIndustry> list = boardIndustryService.selectAll(MapDataUtil.objectToMap(model));
        return getDataTable(list);
    }

    /**
     * 列表查询
     */
    @RequestMapping("/listData")
    @ResponseBody
    public TableDataInfo list(HashMap<String, Object> params) {
        getParameterMap(params);

        startPage();
        List<SgBugDisease> list = service.selectMap(params);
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
        return prefix + "/detail";
    }
}
