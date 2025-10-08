package com.nercita.common.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.nercita.platform.domain.IdCard;
import com.nercita.platform.service.IIdCardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.net.URLEncoder;

/**
 * 身份证自动识别接口
 *
 * @author wangll
 */
@Component
public class IDCardUtils {
    private static final Logger log = LoggerFactory.getLogger(IDCardUtils.class);

    public static final String Front = "front";
    public static final String Back = "back";
    private static IIdCardService iIdCardService;

    @Autowired
    public IDCardUtils(IIdCardService iIdCardService){
        IDCardUtils.iIdCardService = iIdCardService;
    }

    /**
     * 获取百度token
     * 使用时将null替换为以下代码
     * BaiduAuthService.getAuth();
     */
    private static String accessToken = null;

    /**
     * 身份证识别url
     */
    private static String idcardUrl;

    @Value("${external.baidu.idcardUrl}")
    public void setIdcardUrl(String idcardUrl) {
        IDCardUtils.idcardUrl = idcardUrl;
    }

    /**
     * 根据本地图片路径获取身份证信息（支持正面与背面）
     *
     * @param filePath
     * @param idCardSide 识别身份证正面值为front;识别身份证背面值为back;
     * @return
     */
    public static JSONObject identificate(String filePath, String idCardSide) {
        return identificate(FileUtil.readFileByBytes(filePath), idCardSide);
    }

    /**
     * 根据file对象图片路径获取身份证信息（支持正面与背面）
     *
     * @param inStream
     * @param idCardSide 识别身份证正面值为front;识别身份证背面值为back;
     * @return
     */
    public static JSONObject identificate(InputStream inStream, String idCardSide) {
        return identificate(FileUtil.inputToByte(inStream), idCardSide);
    }

    public static JSONObject identificate(byte[] imgData, String idCardSide) {
        JSONObject json = new JSONObject();
        // 本地图片路径
        try {
            String imgStr = Base64Util.encode(imgData);
            // 识别身份证正面id_card_side=front;识别身份证背面id_card_side=back;
            String params = "id_card_side=" + idCardSide + "&" + URLEncoder.encode("image", "UTF-8") + "="
                    + URLEncoder.encode(imgStr, "UTF-8");

            String result = HttpUtil.post(idcardUrl, accessToken, params);
            json = JSON.parseObject(result);
            // 110编码为token过期码，应重新获取新的token，且在此识别身份证
            if (json.getInteger("error_code") != null && json.getInteger("error_code").equals(110)) {
                accessToken = BaiduAuthService.getAuth();
                return identificate(imgData, idCardSide);
            }
        } catch (Exception e) {
            log.error("not identificate idcard...{}", e);
        }
        return json;
    }

    /**
     * 解析身份证信息并保存
     * @param idcardFront
     * @param idcardBack
     * @return
     */
    public static int saveIdCardInfo(String idcardFront, String idcardBack){
        try {
            JSONObject jsonFront = JSON.parseObject(idcardFront);
            JSONObject jsonBack = JSON.parseObject(idcardBack);

            IdCard info=new IdCard();
            info.setAddress(jsonFront.getJSONObject("words_result").getJSONObject("住址").getString("words"));
            info.setBirthday(jsonFront.getJSONObject("words_result").getJSONObject("出生").getString("words"));
            info.setCode(jsonFront.getJSONObject("words_result").getJSONObject("公民身份号码").getString("words"));
            info.setName(jsonFront.getJSONObject("words_result").getJSONObject("姓名").getString("words"));
            info.setGender(jsonFront.getJSONObject("words_result").getJSONObject("性别").getString("words"));
            info.setNation(jsonFront.getJSONObject("words_result").getJSONObject("民族").getString("words"));
            info.setSignDate(jsonBack.getJSONObject("words_result").getJSONObject("签发日期").getString("words"));
            info.setDepartment(jsonBack.getJSONObject("words_result").getJSONObject("签发机关").getString("words"));
            info.setExpireDate(jsonBack.getJSONObject("words_result").getJSONObject("失效日期").getString("words"));

            return iIdCardService.insertSelective(info);
        } catch (Exception ex) {
            log.info("身份证信息保存失败:" + ex.getMessage(), ex);
            return 0;
        }
    }
}
