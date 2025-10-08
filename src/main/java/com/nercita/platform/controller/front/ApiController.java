package com.nercita.platform.controller.front;

import com.alibaba.fastjson.JSON;
import com.nercita.common.utils.http.HttpUtils;
import com.nercita.framework.web.controller.BaseController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * 首页 业务处理
 *
 * @author wangll
 */
@Controller
@RequestMapping("/api")
public class ApiController extends BaseController {

    private static final String URL = "http://njtg.nercita.org.cn/";
    private static final String mobileURL = "http://njtg.nercita.org.cn/mobile/";
    private static final String marketURL = "http://123.127.160.38/agsoso-market/";

    /**
     * 服务地图
     * @param request
     * @return
     */
    @RequestMapping(value = "serviceMap")
    @ResponseBody
    public Map<String, Object> serviceMap(HttpServletRequest request) {
        String result = HttpUtils.sendPost(URL + "screenSpace/getMapServiceCountMap.shtml", "xzqhCode=1309");
        return JSON.parseObject(result);
    }

    /**
     * 实用技术
     * @param pageNum
     * @param pageSize
     * @return
     */
    @RequestMapping(value = "threadListData")
    @ResponseBody
    public Map<String, Object> threadListData(@RequestParam(defaultValue = "1") Integer pageNum,
                                              @RequestParam(defaultValue = "10")Integer pageSize) {
        String result = HttpUtils.sendPost(mobileURL + "boardThreads/list.shtml",
                "pageNo=" + pageNum + "&pageSize=" + pageSize + "&forumId=27");
        return JSON.parseObject(result);
    }

    /**
     * 市场价格
     * @param pageNum
     * @param pageSize
     * @return
     */
    @RequestMapping(value = "marketPrice")
    @ResponseBody
    public Map<String, Object> marketPrice(@RequestParam(defaultValue = "1") Integer pageNum,
                                           @RequestParam(defaultValue = "10")Integer pageSize) {
        String result = HttpUtils.sendPost(marketURL + "api/price/ajaxFindPriceTodayPage",
                "pageNum=" + pageNum + "&pageSize=" + pageSize);
        return JSON.parseObject(result);
    }

    /**
     * 文章详情
     * @return
     */
    @RequestMapping(value = "threadDetail")
    @ResponseBody
    public Map<String, Object> threadDetail(Integer id) {
        String result = HttpUtils.sendPost(mobileURL + "boardThreads/detailJson.shtml",
                "id="+id);
        return JSON.parseObject(result);
    }

    /**
     * 问答详情
     * @return
     */
    @RequestMapping(value = "quesDetail")
    @ResponseBody
    public Map<String, Object> quesDetail(Integer id) {
        String result = HttpUtils.sendPost(URL + "tech/question/quesDetail.shtml",
                "quesId="+id);
        return JSON.parseObject(result);
    }
}
