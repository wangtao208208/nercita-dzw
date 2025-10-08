package com.nercita.platform.service.impl;

import com.nercita.platform.domain.Topic;
import com.nercita.platform.mapper.TopicMapper;
import com.nercita.platform.service.ITopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class TopicServiceImpl implements ITopicService {

    @Autowired
    TopicMapper mapper;

    @Override
    public List<Topic> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(Topic record) {
        return mapper.insertSelective(record);
    }

    @Override
    public Topic selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(Topic record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
