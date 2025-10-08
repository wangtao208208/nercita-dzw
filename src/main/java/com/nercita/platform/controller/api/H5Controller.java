package com.nercita.platform.controller.api;

import com.nercita.framework.web.controller.BaseController;
import com.nercita.platform.service.IBaseInfosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
@RequestMapping("/api/h5/")
public class H5Controller extends BaseController {

    @Autowired
    private IBaseInfosService iBaseInfosService;

    /**
     * 新闻详情
     * @param id
     * @return
     */
    @GetMapping("/getNewsId")
    public String getNewsId(Integer id, Model model) {
        if(id != null){
            model.addAttribute("model",iBaseInfosService.selectByPrimaryKey(id));
        }
        return "app/newsDetails";
    }

}
