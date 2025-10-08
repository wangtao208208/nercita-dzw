package com.nercita.platform.service.impl;

import com.nercita.platform.domain.Expert;
import com.nercita.platform.mapper.ExpertMapper;
import com.nercita.platform.service.IExpertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class ExpertServiceImpl implements IExpertService {

    @Autowired
    ExpertMapper mapper;

    @Override
    public List<Expert> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(Expert record) {
        return mapper.insertSelective(record);
    }

    @Override
    public Expert selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(Expert record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
