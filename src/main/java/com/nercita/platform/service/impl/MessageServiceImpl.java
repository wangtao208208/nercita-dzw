package com.nercita.platform.service.impl;

import com.nercita.platform.domain.Message;
import com.nercita.platform.mapper.MessageMapper;
import com.nercita.platform.service.IMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class MessageServiceImpl implements IMessageService {

    @Autowired
    MessageMapper mapper;

    @Override
    public List<Message> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(Message record) {
        return mapper.insertSelective(record);
    }

    @Override
    public Message selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(Message record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
