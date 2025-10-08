package com.nercita.platform.service.impl.system;

import com.alibaba.fastjson.JSON;
import com.mysql.jdbc.StringUtils;
import com.nercita.common.utils.redisutil.CacheFactory;
import com.nercita.common.utils.redisutil.CacheNameManager;
import com.nercita.common.utils.redisutil.CacheService;
import com.nercita.platform.domain.bo.SystemAccountScoreBo;
import com.nercita.platform.mapper.system.SystemAccountScoreMapper;
import com.nercita.platform.service.system.SystemAccountScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

@Service
public class SystemAccountScoreServiceImpl implements SystemAccountScoreService {

    @Autowired
    SystemAccountScoreMapper mapper;
    @Autowired
    protected HttpServletRequest request;


    private static final CacheService cacheService = CacheFactory.createCache();

    @Override
    public List<SystemAccountScoreBo> findIndexScoreTop(Map<String, Object> resultMap,
                                                        Integer pageNo, Integer pageSize) {

        List<SystemAccountScoreBo> resultList = new ArrayList<>();
        Set<String> recents = cacheService.zrevrange(CacheNameManager.RECENT_SCORE_RANKING_INDEX, pageNo, pageSize);
        if (recents != null && recents.size() > 0) {
            for (String one : recents) {
                SystemAccountScoreBo accountScoreBo = null;
                if (!StringUtils.isNullOrEmpty(one)) {
                    accountScoreBo = JSON.parseObject(one, SystemAccountScoreBo.class);
                    resultList.add(accountScoreBo);
                }
            }
        }
        if (resultList.size() <= 0) {
            resultMap.put("page_sql", " limit " + pageNo + "," + pageSize);
            resultMap.put("isEnable", 1);
            resultList = mapper.findScore(resultMap);
            if (resultList != null && resultList.size() > 0) {
                for (SystemAccountScoreBo entity : resultList) {
                    cacheService.zadd(CacheNameManager.RECENT_SCORE_RANKING_INDEX, entity.getScore() == null ? 0.0f : entity.getScore(),
                            JSON.toJSONString(entity), CacheNameManager.DEFAULT_EXPIRED_TIME);
                }
            }
        }
        return resultList;
    }
}
