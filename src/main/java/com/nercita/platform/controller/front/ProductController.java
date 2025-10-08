package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.BoardIndustry;
import com.nercita.platform.domain.Product;
import com.nercita.platform.service.IBoardIndustryService;
import com.nercita.platform.service.IDemandService;
import com.nercita.platform.service.IProductService;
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
@RequestMapping("/product")
public class ProductController extends BaseController {
    private String prefix = "front/product";

    @Autowired
    private IProductService service;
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
        map.put("type", 5);
        List<BoardIndustry> listType = boardIndustryService.selectAll(map);

        map.put("industryType", listType);
        return prefix + "/index";
    }

    /**
     * 交易圈更多
     * @param map
     * @return
     */
    @GetMapping("demandList")
    public String demandList(ModelMap map) {
        return prefix + "/demandList";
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
        map.put("categoryId", 5);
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
    public TableDataInfo list(Product model) {
        model.setXzqhcode("1309");
        model.setTypeId(3);

        startPage();
        List<Product> list = service.selectAll(MapDataUtil.objectToMap(model));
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
