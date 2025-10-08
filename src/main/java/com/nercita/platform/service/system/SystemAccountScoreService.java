package com.nercita.platform.service.system;


import com.nercita.platform.domain.bo.SystemAccountScoreBo;

import java.util.List;
import java.util.Map;

public interface SystemAccountScoreService {

    /**
     * 首页积分排行获取
     * @param resultMap
     * @return
     */
    List<SystemAccountScoreBo> findIndexScoreTop(Map<String, Object> resultMap, Integer pageNo, Integer pageSize);

}