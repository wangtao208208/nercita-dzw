package com.nercita.platform.service.impl;

import com.alibaba.fastjson.JSON;
import com.nercita.common.utils.redisutil.CacheFactory;
import com.nercita.common.utils.redisutil.CacheNameManager;
import com.nercita.common.utils.redisutil.CacheService;
import com.nercita.platform.domain.bo.CountBo;
import com.nercita.platform.mapper.QuestionMapper;
import com.nercita.platform.service.IQuestionService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class QuestionServiceImpl implements IQuestionService {

    private static final CacheService cacheService = CacheFactory.createCache();
    @Autowired
    QuestionMapper mapper;

    @Override
    public List<CountBo> questionOrder(Map<String, Object> map) {
        List<CountBo> result = new ArrayList<>();

        String cacheString = cacheService.hget(CacheNameManager.RECENT_QUESTION_RANKING_INDEX, "index_question_ranking" + map.get("xzqhcode"));
        if (StringUtils.isBlank(cacheString)) {
            result = mapper.questionOrder(map);
            cacheService.hset(CacheNameManager.RECENT_QUESTION_RANKING_INDEX, "index_question_ranking" + map.get("xzqhcode"), JSON.toJSONString(result), CacheNameManager.DEFAULT_EXPIRED_TIME);
        } else {
            result = JSON.parseObject(cacheString, List.class);
        }
        return result;
    }
}
