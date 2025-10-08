package com.nercita.platform.mapper;

import com.nercita.platform.common.MyBatisBaseMapper;
import com.nercita.platform.domain.Expert;
import org.springframework.stereotype.Repository;

/**
 * ExpertMapper继承基类
 */
@Repository
public interface ExpertMapper extends MyBatisBaseMapper<Expert> {
}