package com.nercita.platform.service.impl;

import com.nercita.platform.domain.BaseInfos;
import com.nercita.platform.mapper.BaseInfosMapper;
import com.nercita.platform.service.IBaseInfosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class BaseInfosServiceImpl implements IBaseInfosService {

    @Autowired
    BaseInfosMapper mapper;

    @Override
    public List<BaseInfos> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    public List<BaseInfos> selectBySql(Map<String, Object> map) {
        return mapper.selectBySql(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(BaseInfos record) {
        return mapper.insertSelective(record);
    }

    @Override
    public BaseInfos selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(BaseInfos record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
