package com.nercita.platform.service.impl;

import com.nercita.platform.domain.SubPrice;
import com.nercita.platform.mapper.SubPriceMapper;
import com.nercita.platform.service.ISubPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class SubPriceServiceImpl implements ISubPriceService {

    @Autowired
    SubPriceMapper mapper;

    @Override
    public List<SubPrice> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(SubPrice record) {
        return mapper.insertSelective(record);
    }

    @Override
    public SubPrice selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(SubPrice record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
