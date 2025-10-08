package com.nercita.platform.controller;

import com.nercita.common.utils.file.FileUploadUtils;
import com.nercita.common.utils.file.UploadHelper;
import com.nercita.framework.config.ProjectConfig;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;

/**
 * 信息管理 业务处理
 *
 * @author wangll
 */
@Controller
@RequestMapping("/main")
public class MainController extends BaseController {

    @Value(value = "${ftp.downloadUrl}")
    private String downloadUrl;
    @Value(value = "${platform.profile}")
    private String filepath;
    /**
     * 图片上传
     *
     * @param request
     * @return
     */
    @PostMapping("/uploads")
    @ResponseBody
    public AjaxResult uploads(HttpServletRequest request) {
        String fileUrls = "";
//        try {
//            MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
//            List<MultipartFile> files = multipartRequest.getFiles("file");
//            if (files != null && files.size() > 0 && files.get(0).getSize() > 0) {
//                for (int i = 0; i < files.size(); i++) {
//                    fileUrls = FileUploadUtils.upload("2022/uploads/shaoguan", files.get(i)) + ",";
//                }
//            }
//        } catch (Exception e) {
//            System.out.println("图片未上传成功！" + e.getMessage());
//        }
        try {
            MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
            List<MultipartFile> files = multipartRequest.getFiles("file");
            if (files != null && files.size() > 0 && files.get(0).getSize() > 0) {
                for (int i = 0; i < files.size(); i++) {
                    //fileUrls = FileUploadUtils.upload("infos", files.get(i)) + ",";
                    String location = UploadHelper.fileUpload(files.get(i),filepath, "/nongji");
                    if (!"failed".equals(location)) {
                        fileUrls=location.replace("/static/","");
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("图片未上传！" + e.getMessage());
        }
        if (!fileUrls.equals("")) {
          //  fileUrls = fileUrls.substring(0, fileUrls.length() - 1);
            AjaxResult result = new AjaxResult();
            result.put("code", 0);
            result.put("msg", "上传成功！");
            result.put("url",  fileUrls);
            HashMap map = new HashMap();
            map.put("title", "");
            map.put("src", fileUrls);
            result.put("data", map);
            return result;
        }
        return AjaxResult.error("上传失败！");
    }
}
