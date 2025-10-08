package com.nercita.platform.mapper.system;

import com.nercita.platform.domain.bo.SystemAccountScoreBo;

import java.util.List;
import java.util.Map;


public interface SystemAccountScoreMapper {

	List<SystemAccountScoreBo> findScore(Map<String, Object> resultMap);
}