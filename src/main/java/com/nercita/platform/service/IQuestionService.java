package com.nercita.platform.service;

import com.nercita.platform.domain.bo.CountBo;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务接口
 *
 * @author wangll
 */
public interface IQuestionService{

    /**
     * 获取首页问题排行
     * @return
     */
    List<CountBo> questionOrder(Map<String, Object> map);
}
