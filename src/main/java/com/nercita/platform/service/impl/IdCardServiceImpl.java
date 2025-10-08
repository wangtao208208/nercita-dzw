package com.nercita.platform.service.impl;

import com.nercita.platform.domain.IdCard;
import com.nercita.platform.mapper.IdCardMapper;
import com.nercita.platform.service.IIdCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class IdCardServiceImpl implements IIdCardService {

    @Autowired
    IdCardMapper mapper;

    @Override
    public List<IdCard> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(IdCard record) {
        return mapper.insertSelective(record);
    }

    @Override
    public IdCard selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(IdCard record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
