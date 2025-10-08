package com.nercita.platform.service.impl;

import com.nercita.platform.domain.Demand;
import com.nercita.platform.mapper.DemandMapper;
import com.nercita.platform.service.IDemandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class DemandServiceImpl implements IDemandService {

    @Autowired
    DemandMapper mapper;

    @Override
    public List<Demand> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(Demand record) {
        return mapper.insertSelective(record);
    }

    @Override
    public Demand selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(Demand record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
