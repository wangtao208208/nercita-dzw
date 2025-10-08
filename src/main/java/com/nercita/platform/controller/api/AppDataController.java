package com.nercita.platform.controller.api;

import com.nercita.common.utils.file.FileUploadUtils;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.platform.domain.*;
import com.nercita.platform.mapper.SgBugDiseaseMapper;
import com.nercita.platform.service.IBaseInfosService;
import com.nercita.platform.service.IDemandService;
import com.nercita.platform.service.IMessageService;
import com.nercita.platform.service.ISubPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * app行情数据
 */
@RestController
@RequestMapping("/api/data/")
public class AppDataController extends BaseController {
    @Autowired
    private IDemandService iDemandService;
    @Autowired
    private ISubPriceService iSubPriceService;
    @Autowired
    private SgBugDiseaseMapper sgBugDiseaseMapper;
    @Autowired
    private ISubPriceService service;
    @Autowired
    private IBaseInfosService iBaseInfosService;



    @Value(value = "${ftp.downloadUrl}")
    private String downloadUrl;




    /**
     * 价格列表
     * @param pageNo 分页
     * @param pageSize 每页条数默认10条
     * @return
     */
    @GetMapping("/getData")
    public Map<String, Object> getData( Integer pageNo, Integer pageSize,String title,Integer type) {
        resultMap = new LinkedHashMap<String, Object>();
        resultMap.put("status",0);
        HashMap map = new HashMap();
        pageNo = pageNo == null ? 0 : (pageNo - 1) * pageSize;
        pageSize = pageSize == null ? 10 : pageSize;
        map.put("pageNum1",pageNo);
        map.put("pageSize1",pageSize);
        map.put("title",title);
        List<SubPrice> list = iSubPriceService.selectAll(map);
        if(list != null && list.size()>0){
            resultMap.put("status",1);
        }
        resultMap.put("list",list);
        return resultMap;
    }


    /**
     * 供需列表
     * @param pageNo 分页
     * @param pageSize 每页条数默认10条
     * @param pageSize type 类型 0供应1需求
     * @param pageSize title 标题
     * @return
     */
    @GetMapping("/getGXData")
    public Map<String, Object> getGXData( Integer pageNo, Integer pageSize,String title,Integer type) {
        resultMap = new LinkedHashMap<String, Object>();
        resultMap.put("status",0);
        HashMap map = new HashMap();
        pageNo = pageNo == null ? 0 : (pageNo - 1) * pageSize;
        pageSize = pageSize == null ? 10 : pageSize;
        map.put("pageNum1",pageNo);
        map.put("pageSize1",pageSize);
        map.put("title",title);
        map.put("type",type);
        List<Demand> list = iDemandService.selectAll(map);
        if(list != null && list.size()>0){
            resultMap.put("status",1);
        }
        resultMap.put("list",list);
        return resultMap;
    }

    /**
     * 获取供需详情
     * @param id
     * @return
     */
    @GetMapping("/getGXId")
    public Map<String, Object> getGXId(Integer id) {
        resultMap = new LinkedHashMap<String, Object>();
        resultMap.put("status",0);
        if(id != null){
            resultMap.put("entity",iDemandService.selectByPrimaryKey(id));
            resultMap.put("status",1);
        }
        return resultMap;
    }


    /**
     * 供需列表
     * @param pageNo 分页
     * @param pageSize 每页条数默认10条
     * @param pageSize type 类型1病害2虫害
     * @param pageSize title 标题
     * @return
     */
    @GetMapping("/getBCData")
    public Map<String, Object> getBCData( Integer pageNo, Integer pageSize,String title,Integer type) {
        resultMap = new LinkedHashMap<String, Object>();
        resultMap.put("status",0);
        HashMap map = new HashMap();
        pageNo = pageNo == null ? 0 : (pageNo - 1) * pageSize;
        pageSize = pageSize == null ? 10 : pageSize;
        map.put("pageNum1",pageNo);
        map.put("pageSize1",pageSize);
        map.put("title",title);
        map.put("type",type);
        List<SgBugDisease> list = sgBugDiseaseMapper.selectMap(map);
        if(list != null && list.size()>0){
            resultMap.put("status",1);
        }
        resultMap.put("list",list);
        return resultMap;
    }


    /**
     * 获取虫情详情
     * @param id
     * @return
     */
    @GetMapping("/getBCId")
    public Map<String, Object> getBCId(Integer id) {
        resultMap = new LinkedHashMap<String, Object>();
        resultMap.put("status",0);
        if(id != null){
            resultMap.put("entity",sgBugDiseaseMapper.selectByPrimaryKey(id));
            resultMap.put("status",1);
        }
        return resultMap;
    }

    /**
     * 病虫害保存
     */
    @PostMapping("/bcSave")
    public Map<String, Object> bcSave(SgBugDisease entity, HttpServletRequest request) {
        resultMap = new LinkedHashMap<String, Object>();
        String ste = "/static/uploads/sgBugDisease";
        //新增编号
        String fileUrls = "";
        try {
            MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
            List<MultipartFile> files = multipartRequest.getFiles("file");
            if (files != null && files.size() > 0 && files.get(0).getSize() > 0) {
                for (int i = 0; i < files.size(); i++) {
                    fileUrls = FileUploadUtils.upload("2022/uploads/shaoguan", files.get(i)) + ",";
                }
            }
        } catch (Exception e) {
            System.out.println("图片未上传成功！" + e.getMessage());
        }
        if (!fileUrls.equals("")) {
            fileUrls = fileUrls.substring(0, fileUrls.length() - 1);
            entity.setPics(downloadUrl + fileUrls);

        }
        entity.setCreateTime(new Date());
        int num = sgBugDiseaseMapper.insertSelective(entity);
        if(num >0){
            resultMap.put("message","保存成功！");
            resultMap.put("status",1);
        }else{
            resultMap.put("message","保存失败！");
            resultMap.put("status",0);
        }
        return resultMap;
    }

    /**
     * 商品类型查询
     * ptitle 蔬菜 、瓜果、粮油棉糖、副食品、水产品、畜禽、其他
     */
    @RequestMapping("/typeList")
    public String[] typeList(String ptitle) {
        return getTypeMap().get(ptitle);
    }


    @PostMapping("/priceSave")
    public  Map<String, Object> priceSave(SubPrice model) {
        resultMap = new LinkedHashMap<String, Object>();
        int num =0;
        if (model.getId() == null) {
            model.setXzqhcode("1309");
            model.setCreatedate(new Date());
            num = service.insertSelective(model);
        } else {
            num = service.updateByPrimaryKeySelective(model);
        }
        if(num >0){
            resultMap.put("message","保存成功！");
            resultMap.put("status",1);
        }else{
            resultMap.put("message","保存失败！");
            resultMap.put("status",0);
        }
        return  resultMap;
    }

    /**
     * 供需保存
     */
    @PostMapping("/demandSave")
    public Map<String, Object> demandSave(Demand entity, HttpServletRequest request) {
        resultMap = new LinkedHashMap<String, Object>();
        String ste = "/static/uploads/demand";
        //新增编号
        String fileUrls = "";
        try {
            MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
            List<MultipartFile> files = multipartRequest.getFiles("file");
            if (files != null && files.size() > 0 && files.get(0).getSize() > 0) {
                for (int i = 0; i < files.size(); i++) {
                    fileUrls = FileUploadUtils.upload("2022/uploads/shaoguan", files.get(i)) + ",";
                }
            }
        } catch (Exception e) {
            System.out.println("图片未上传成功！" + e.getMessage());
        }
        if (!fileUrls.equals("")) {
            fileUrls = fileUrls.substring(0, fileUrls.length() - 1);
            entity.setImages(downloadUrl + fileUrls);

        }
        entity.setCreatedate(new Date());
        int num = iDemandService.insertSelective(entity);
        if(num >0){
            resultMap.put("message","保存成功！");
            resultMap.put("status",1);
        }else{
            resultMap.put("message","保存失败！");
            resultMap.put("status",0);
        }
        return resultMap;
    }

    /**
     * 新闻保存
     */
    @PostMapping("/newSave")
    public Map<String, Object> newSave(BaseInfos entity, HttpServletRequest request) {
        resultMap = new LinkedHashMap<String, Object>();
        //新增编号
        String fileUrls = "";
        try {
            MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
            List<MultipartFile> files = multipartRequest.getFiles("file");
            if (files != null && files.size() > 0 && files.get(0).getSize() > 0) {
                for (int i = 0; i < files.size(); i++) {
                    fileUrls = FileUploadUtils.upload("2022/uploads/shaoguan", files.get(i)) + ",";
                }
            }
        } catch (Exception e) {
            System.out.println("图片未上传成功！" + e.getMessage());
        }
        if (!fileUrls.equals("")) {
            fileUrls = fileUrls.substring(0, fileUrls.length() - 1);
            entity.setPic(downloadUrl + fileUrls);

        }
        entity.setCreatetime(new Date());
        int num = iBaseInfosService.insertSelective(entity);
        if(num >0){
            resultMap.put("message","保存成功！");
            resultMap.put("status",1);
        }else{
            resultMap.put("message","保存失败！");
            resultMap.put("status",0);
        }
        return resultMap;
    }



}
