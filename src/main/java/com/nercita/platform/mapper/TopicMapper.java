package com.nercita.platform.mapper;

import com.nercita.platform.common.MyBatisBaseMapper;
import com.nercita.platform.domain.Topic;
import org.springframework.stereotype.Repository;

/**
 * TopicMapper继承基类
 */
@Repository
public interface TopicMapper extends MyBatisBaseMapper<Topic> {

}