package com.nercita.platform.controller;

import com.alibaba.fastjson.JSONObject;
import com.nercita.common.utils.StringUtils;


import com.nercita.common.utils.file.FileUploadUtils;

import com.nercita.framework.aspectj.lang.annotation.Log;
import com.nercita.framework.aspectj.lang.enums.BusinessType;
import com.nercita.framework.config.ProjectConfig;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.PageDomain;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.framework.web.page.TableSupport;
import com.nercita.platform.controller.api.AdvancedGeneral;
import com.nercita.platform.domain.DictPlant;
import com.nercita.platform.domain.PestDiseaseInfo;

import com.nercita.platform.mapper.DictPlantMapper;
import com.nercita.platform.mapper.PestDiseaseInfoMapper;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
@RequestMapping("/plantlist")
public class PlantListController extends BaseController {


@Autowired
PestDiseaseInfoMapper pestDiseaseInfoMapper;
@Autowired
DictPlantMapper dictPlantMapper;
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * 百度-结果对比（现在秘钥次数已达）
     *
     * @param model

     * @return
     */
    @RequestMapping("/comparison")
    @ResponseBody
    public JSONObject baidu_comparison( HttpServletRequest request) {
        MultipartFile file =null;
        JSONObject json = new JSONObject();
        try {
            MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
            List<MultipartFile> files = multipartRequest.getFiles("file");

            if (files != null && files.size() > 0 && files.get(0).getSize() > 0) {
                file=files.get(0);
            }

        } catch (Exception e) {
            System.out.println("未成功！" + e.getMessage());
            json.put("code","500");
            return json;
        }

                AdvancedGeneral ad = new AdvancedGeneral();
                 Map str = ad.advancedGeneral4(file);
                 if (str!=null && str.get("name")!=null) {
                     String name = str.get("name").toString();
                     if (StringUtils.isNotEmpty(str.get("name").toString())) {
                         Double dou = Double.parseDouble(str.get("score").toString());
                         json.put("code","200");
                         json.put("model", dou * 100);
                         json.put("plantName", name);
                         HashMap params = new HashMap();
                         name = name.replaceAll("_", "");
                         params.put("name", name);
                         List<PestDiseaseInfo> list = pestDiseaseInfoMapper.selectByMapLimt(params);
                         params.put("name", "甘蓝");
                         List<DictPlant> list2 = dictPlantMapper.selectMap(params);
                         if (list != null && list.size() > 0) {
                             json.put("list", list);
                             json.put("entity2", list.get(0));
                         } else {
                             json.put("list", null);
                         }

                     }
                 }
                 else
                 {
                     json.put("code","500");

                 }


        return json;
    }


}