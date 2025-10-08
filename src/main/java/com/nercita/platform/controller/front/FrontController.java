package com.nercita.platform.controller.front;

import com.alibaba.fastjson.JSON;
import com.nercita.common.utils.http.HttpUtils;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.bo.CountBo;
import com.nercita.platform.domain.bo.SystemAccountScoreBo;
//import com.nercita.platform.esservice.AgriInfoESService;
//import com.nercita.platform.esservice.QuestionESService;
//import com.nercita.platform.esservice.ServiceRecordESService;
import com.nercita.platform.service.IQuestionService;
import com.nercita.platform.service.system.SystemAccountScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 首页 业务处理
 *
 * @author wangll
 */
@Controller
@RequestMapping("/front")
public class FrontController extends BaseController {
    private String prefix = "front/index";

    @Autowired
    SystemAccountScoreService systemAccountScoreService;
    @Autowired
    IQuestionService questionService;

    /**
     * 首页-积分排行
     *
     * @param request
     * @return
     */
    @RequestMapping(value = "scoreList", method = RequestMethod.GET)
    @ResponseBody
    public Map<String, Object> scoreList(HttpServletRequest request) {
        HashMap<String, Object> params = new HashMap<>();

        params.put("xzqhcode", 1309);
        List<SystemAccountScoreBo> resList = systemAccountScoreService.findIndexScoreTop(params, 0, 30);
        resultMap.put("result", resList);
        return resultMap;
    }

    /**
     * 问答排行
     */
    @RequestMapping("/questionOrder")
    @ResponseBody
    public List<CountBo> questionOrder(Map<String, Object> map) {
        map.put("xzqhcode", 1309);
        return questionService.questionOrder(map);
    }

    /**
     * 企业名录
     * @param request
     * @return
     */
    @RequestMapping(value = "company")
    public String company(HttpServletRequest request) {
        return prefix + "/company";
    }

    /**
     * 企业名录
     * @param request
     * @return
     */
    @RequestMapping(value = "topic")
    public String topic(HttpServletRequest request) {
        return prefix + "/topic";
    }

    /**
     * 企业名录
     * @param request
     * @return
     */
    @RequestMapping(value = "marketPrice")
    public String marketPrice(HttpServletRequest request) {
        return prefix + "/marketPrice";
    }

    /**
     * 企业名录
     * @param request
     * @return
     */
    @RequestMapping(value = "subPrice")
    public String subPrice(HttpServletRequest request) {
        return prefix + "/subPrice";
    }
}
