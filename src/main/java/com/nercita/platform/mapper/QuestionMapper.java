package com.nercita.platform.mapper;

import com.nercita.platform.domain.bo.CountBo;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * ExpertMapper继承基类
 */
@Repository
public interface QuestionMapper {

    List<CountBo> questionOrder(Map<String, Object> map);

}