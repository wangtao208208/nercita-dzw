package com.nercita.platform.mapper;

import com.nercita.platform.common.MyBatisBaseMapper;
import com.nercita.platform.domain.Message;
import org.springframework.stereotype.Repository;

/**
 * MessageMapper继承基类
 */
@Repository
public interface MessageMapper extends MyBatisBaseMapper<Message> {

}