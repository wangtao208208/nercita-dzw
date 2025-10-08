package com.nercita.platform.mapper;

import com.nercita.platform.domain.BaseInfos;
import com.nercita.platform.common.MyBatisBaseMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * BaseInfosMapper继承基类
 */
@Repository
public interface BaseInfosMapper extends MyBatisBaseMapper<BaseInfos> {
    List<BaseInfos> selectBySql(Map<String, Object> map);
}