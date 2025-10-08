package com.nercita.platform.controller.front;

import com.nercita.common.utils.MapDataUtil;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.BaseInfos;
import com.nercita.platform.domain.CropVarieties;
import com.nercita.platform.domain.TransgenicInfo;
import com.nercita.platform.domain.system.User;
import com.nercita.platform.service.CropVarietiesService;
import com.nercita.platform.service.system.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.github.pagehelper.page.PageMethod.startPage;

@Controller
@RequestMapping("/varietys")
public class CropVarietiesController extends BaseController {
    private String prefix = "front/varietys";
    @Autowired
    private CropVarietiesService CropVarietiesService;

    @Autowired
    private IUserService UserService;

    @PutMapping
    public String update(@RequestBody CropVarieties variety) {
        CropVarietiesService.update(variety);
        return "success";
    }

    @GetMapping("/{id}")
    public CropVarieties getById(@PathVariable String id) {
        return CropVarietiesService.getById(id);
    }


    @GetMapping("")
    public String view(ModelMap map) {
        return prefix + "/index";
    }


    /**
     * 详情跳转
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") String id, ModelMap mmap) {
        if (id != null) {
            mmap.put("model", CropVarietiesService.getById(id));
        }
        return prefix + "/detail";
    }


    @RequestMapping("/list")
    @ResponseBody
    public TableDataInfo listByAccountId(@RequestParam String accountId) {
        startPage();
        List<User> products = UserService.selectProductsByAccountId(accountId);
       String industrys = ",";
        for(User user : products){
            industrys += user.getIndustry()+",";
        }
        List<CropVarieties> list = CropVarietiesService.listByIndustry(industrys);
        TableDataInfo pages = getDataTable(list);
        return pages;
    }

    @RequestMapping("/listall")
    @ResponseBody
    public TableDataInfo listAll(CropVarieties model) {
        startPage();
        List<CropVarieties> list = CropVarietiesService.listAll(MapDataUtil.objectToMap(model));
        return getDataTable(list);
    }




    @GetMapping("/search")
    public List<CropVarieties> searchByName(@RequestParam String name) {
        return CropVarietiesService.listByVarietyName(name);
    }

    @DeleteMapping("/{id}")
    public String remove(@PathVariable String id) {
        CropVarietiesService.removeById(id);
        return "deleted";
    }
}
