package com.nercita.platform.controller.api;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.nercita.common.utils.Base64Util;

import com.nercita.common.utils.FileUtil;
import com.nercita.common.utils.HttpUtil;
import com.nercita.common.utils.http.HttpUtils;
import org.springframework.web.multipart.MultipartFile;


import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

public class AdvancedGeneral {

    /**
     * 重要提示代码中所需工具类
     * FileUtil,Base64Util,HttpUtil,GsonUtils请从
     * https://ai.baidu.com/file/658A35ABAB2D404FBF903F64D47C1F72
     * https://ai.baidu.com/file/C8D81F3301E24D2892968F09AE1AD6E2
     * https://ai.baidu.com/file/544D677F5D4E4F17B4122FBD60DB82B3
     * https://ai.baidu.com/file/470B3ACCA3FE43788B5A963BF0B625F3
     * 下载
     */


    public static Map advancedGeneral4(MultipartFile file ) {
        // 请求url
        String url = "https://aip.baidubce.com/rpc/2.0/ai_custom/v1/detection/glbh_test";
        try {
            byte[] imgData ;
            String imgStr ="";


            String imgParam = "";
            if (file!=null) {
                imgData=  FileUtil.readFileByBytes(HttpUtils.multipartFileToFile(file));
                imgStr = Base64Util.encode(imgData);
                imgParam = URLEncoder.encode(imgStr, "UTF-8");
            }
            else
            {
                HashMap rmap = new HashMap<>();
                rmap.put("name","无图片");

                return rmap;

            }


            Map<String, Object> map = new HashMap<>();
            map.put("image", imgStr);
            map.put("top_num", "5");
            String param = JSONObject.toJSONString(map);

            //注意这里仅为了简化编码每一次请求都去获取access_token，线上环境access_token有过期时间， 客户端可自行缓存，过期后重新获取。
            AuthService entity =new AuthService();
            String accessToken = entity.getAuth();

            String result = HttpUtil.post(url, accessToken, "application/json", param);
//            String result = "{\"log_id\":3514250526634776619,\"results\":[{\"location\":{\"height\":128,\"left\":48,\"top\":8,\"width\":191},\"name\":\"甘蓝黑腐病\",\"score\":0.8488783836364746}]}";
            JSONObject jsStr4 = JSONObject.parseObject(result.toString());
            System.out.println(jsStr4.get("results"));
            if(jsStr4.get("results") != null){
                JSONArray array= JSONArray.parseArray(jsStr4.get("results").toString());
                JSONObject jsStr5 = JSONObject.parseObject(array.getString(0));
                HashMap rmap = new HashMap<>();
                rmap.put("name",jsStr5.get("name"));
                rmap.put("score",jsStr5.get("score"));
                return rmap;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
