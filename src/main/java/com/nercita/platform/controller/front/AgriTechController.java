//package com.nercita.platform.controller.front;
//
//import com.nercita.framework.web.controller.BaseController;
//import com.nercita.framework.web.page.TableDataInfo;
//import com.nercita.platform.domain.TransgenicInfo;
//import com.nercita.platform.domain.bo.AgriInfoBo;
//import com.nercita.platform.domain.bo.ServiceRecordBo;
//import com.nercita.platform.domain.bo.TechQuestionBo;
//import com.nercita.platform.esservice.AgriInfoESService;
//import com.nercita.platform.esservice.QuestionESService;
//import com.nercita.platform.esservice.ServiceRecordESService;
//import com.nercita.platform.service.ITransgenicInfoService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.ModelMap;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
///**
// * 首页 业务处理
// *
// * @author wangll
// */
//@Controller
//@RequestMapping("/agritech")
//public class AgriTechController extends BaseController {
//    private String prefix = "front/agritech";
//
//    @Autowired
//    ITransgenicInfoService transgenicInfoService;
//
//    private QuestionESService questionESService = new QuestionESService();
//    private ServiceRecordESService serviceRecordESService = new ServiceRecordESService();
//    private AgriInfoESService agriInfoESService = new AgriInfoESService();
//
//    /**
//     * 列表跳转
//     *
//     * @return
//     */
//    @GetMapping()
//    public String view(ModelMap map, Integer type) {
//        map.put("type", type);
//        return prefix + "/index";
//    }
//
//
//    /**
//     * 问答列表查询
//     */
//    @RequestMapping("/questionList")
//    @ResponseBody
//    public TableDataInfo questionList(Map<String, Object> map, Integer pageNum, Integer pageSize) {
//        map.put("xzqhcode", "1309");
//       // map.put("content", "茶");
//        return questionESService.searchQuestion(map, pageNum, pageSize);
//    }
//
//    /**
//     * 问答详情
//     */
//    @GetMapping("/questionDetail")
//    public String questionDetail(Integer id, ModelMap map) {
//        TechQuestionBo model = new TechQuestionBo();
//        map.put("id", id);
////        map.put("xzqhcode", 63);
//
//        TableDataInfo data = questionESService.searchQuestion(map, 1, 1);
//        if(data != null){
//            model = (TechQuestionBo)data.getRows().get(0);
//        }
//
//        map.put("model", model);
//        return prefix + "/questionDetail";
//    }
//
//    /**
//     * 日志列表查询
//     */
//    @RequestMapping("/serviceList")
//    @ResponseBody
//    public TableDataInfo serviceList(Map<String, Object> map, Integer servicetype, String type, Integer pageNum, Integer pageSize) {
//        map.put("xzqhcode", 1309);
//        if(type != null) {
//            map.put("type", type);
//        }
//        if(servicetype != null) {
//            map.put("servicetype", servicetype);
//        }
//        return serviceRecordESService.searchServiceRecord(map, pageNum, pageSize);
//    }
//
//    /**
//     * 日志详情
//     */
//    @GetMapping("/serviceRecordDetail")
//    public String serviceRecordDetail(Integer id, ModelMap map) {
//        ServiceRecordBo model = new ServiceRecordBo();
//        map.put("id", id);
//        map.put("xzqhcode", 1309);
//
//        TableDataInfo data = serviceRecordESService.searchServiceRecord(map, 1, 1);
//        if(data != null){
//            model = (ServiceRecordBo)data.getRows().get(0);
//        }
//
//        map.put("model", model);
//        return prefix + "/serviceRecordDetail";
//    }
//
//    /**
//     * 农情列表查询
//     */
//    @RequestMapping("/agriInfoList")
//    @ResponseBody
//    public TableDataInfo agriList(Map<String, Object> map, String type,  Integer pageNum, Integer pageSize) {
//        map.put("xzqhcode", 1309);
//        if(type != null) {
//            map.put("typeids", type);
//        }
//        return agriInfoESService.searchAgriInfo(map, pageNum, pageSize);
//    }
//
//    /**
//     * 农情详情
//     */
//    @GetMapping("/agriInfoDetail")
//    public String agriInfoDetail(Integer id, ModelMap map) {
//        AgriInfoBo model = new AgriInfoBo();
//        map.put("id", id);
//        map.put("xzqhcode", 1309);
//
//        TableDataInfo data = agriInfoESService.searchAgri(map, 1, 1);
//        if(data != null){
//            model = (AgriInfoBo)data.getRows().get(0);
//        }
//
//        map.put("model", model);
//        return prefix + "/agriInfoDetail";
//    }
//
//    /**
//     * 培训课堂跳转
//     * @param map
//     * @return
//     */
//    @GetMapping("transgenicInfoList")
//    public String transgenicInfoList(ModelMap map) {
//        return prefix + "/transgenicInfoList";
//    }
//
//    /**
//     * 实用技术跳转
//     * @param map
//     * @return
//     */
//    @GetMapping("threadList")
//    public String threadList(ModelMap map) {
//        return prefix + "/threadList";
//    }
//
//    /**
//     * 实用技术详情跳转
//     */
//    @GetMapping("/threadDetail")
//    public String threadDetail(Integer id, ModelMap mmap) {
//        mmap.put("id", id);
//        return prefix + "/threadDetail";
//    }
//
//    /**
//     * 日志列表跳转
//     *
//     * @return
//     */
//    @GetMapping("serviceRecord")
//    public String serviceRecord(ModelMap map) {
//        return prefix + "/serviceRecord";
//    }
//
//    /**
//     * 农情列表跳转
//     *
//     * @return
//     */
//    @GetMapping("agriInfo")
//    public String agriInfo(ModelMap map) {
//        return prefix + "/agriInfo";
//    }
//
//    /**
//     * 问答列表跳转
//     *
//     * @return
//     */
//    @GetMapping("question")
//    public String question(ModelMap map) {
//        return prefix + "/question";
//    }
//
//    /**
//     * 问答列表跳转
//     *
//     * @return
//     */
//    @GetMapping("question2")
//    public String question2(ModelMap map) {
//        return prefix + "/question2";
//    }
//
//    /**
//     * 培训课堂数据获取
//     * @param map
//     * @return
//     */
//    @RequestMapping("transgenicInfoData")
//    @ResponseBody
//    public TableDataInfo transgenicInfoData(ModelMap map) {
//        startPage();
//        Map<String, Object> params = new HashMap<>();
//        params.put("typeid", 7);
//       // params.put("title", "茶");
//        List<TransgenicInfo> list = transgenicInfoService.selectAll(params);
//        return getDataTable(list);
//    }
//
//
//    /**
//     * 直播课堂跳转
//     *
//     * @return
//     */
//    @GetMapping("expertLiveList")
//    public String expertLiveList(ModelMap map) {
//        return prefix + "/expertLiveList";
//    }
//
//    /**
//     * 专家列表跳转
//     *
//     * @return
//     */
//    @GetMapping("expert")
//    public String expert(ModelMap map) {
//        return prefix + "/expert";
//    }
//}
