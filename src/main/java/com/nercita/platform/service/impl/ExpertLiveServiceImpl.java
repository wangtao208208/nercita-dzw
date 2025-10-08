package com.nercita.platform.service.impl;

import com.nercita.platform.domain.ExpertLive;
import com.nercita.platform.mapper.ExpertLiveMapper;
import com.nercita.platform.service.IExpertLiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class ExpertLiveServiceImpl implements IExpertLiveService {

    @Autowired
    ExpertLiveMapper mapper;

    @Override
    public List<ExpertLive> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(ExpertLive record) {
        return mapper.insertSelective(record);
    }

    @Override
    public ExpertLive selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(ExpertLive record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
