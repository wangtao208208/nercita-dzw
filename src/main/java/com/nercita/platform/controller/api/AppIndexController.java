package com.nercita.platform.controller.api;

import com.nercita.framework.web.controller.BaseController;
import com.nercita.platform.domain.BaseInfos;
import com.nercita.platform.domain.Message;
import com.nercita.platform.mapper.MessageMapper;
import com.nercita.platform.service.IBaseInfosService;
import com.nercita.platform.service.IMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * app首页
 */
@RestController
@RequestMapping("/api/index/")
public class AppIndexController extends BaseController {
    @Autowired
    private IMessageService service;
    @Autowired
    private IBaseInfosService iBaseInfosService;


    /**
     * 调用轮播图
     * type 1轮播图 2.滚动消息
     */
    @RequestMapping("/slideshow")
    public Map<String, Object> querySlideshow(Integer type){
        HashMap map =new HashMap();
        map.put("type",type);
        List<Message> list = service.selectAll(map);
        if(list != null && list.size() >0){
            resultMap.put("result",list);
            resultMap.put("status", 200);
        }else{
            resultMap.put("result",null);
            resultMap.put("status", 0);
        }
        resultMap.put("message", "数据获取成功！");
        return resultMap;
    }


    /**
     * 资讯列表
     * @param pageNo 分页
     * @param pageSize 每页条数默认10条
     * @param title 标题
     * @param category 二级分类
     * @param type  等于1表示通知通告，2三农资讯  3表示政策法规 4科普常识 5.最美农技员6优质茶企7.优质茶农8.示范帮扶9.安全监测10.茶情快报11.标准规范
     * @return
     */
    @GetMapping("/getNewsList")
    public Map<String, Object> getNewsList( Integer pageNo, Integer pageSize,String title,Integer type,Integer userId,Integer category,String xzqhCode) {
        resultMap = new LinkedHashMap<String, Object>();
        resultMap.put("status",0);
        HashMap map = new HashMap();
        pageNo = pageNo == null ? 0 : (pageNo - 1) * pageSize;
        pageSize = pageSize == null ? 10 : pageSize;
        map.put("pageNum1",pageNo);
        map.put("pageSize1",pageSize);
        map.put("title",title);
        map.put("typeid",type);
        map.put("userId",userId);
        map.put("category",category);
        map.put("xzqhCode",xzqhCode);
        List<BaseInfos> list = iBaseInfosService.selectAll(map);
        if(list != null && list.size()>0){
            resultMap.put("status",1);
        }
        resultMap.put("list",list);
        return resultMap;
    }

    /**
     * 获取资讯详情
     * @param id
     * @return
     */
    @GetMapping("/getNewsId")
    public Map<String, Object> getNewsId(Integer id) {
        resultMap = new LinkedHashMap<String, Object>();
        resultMap.put("status",0);
        if(id != null){
            BaseInfos entity = iBaseInfosService.selectByPrimaryKey(id);
            if(entity != null ){
                int a = entity.getClicknum() == null ? 0: entity.getClicknum();
                entity.setClicknum((a+1));
                iBaseInfosService.updateByPrimaryKeySelective(entity);
            }
            resultMap.put("entity",entity);
            resultMap.put("status",1);
        }
        return resultMap;
    }

}
