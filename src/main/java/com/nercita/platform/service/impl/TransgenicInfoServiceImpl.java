package com.nercita.platform.service.impl;

import com.nercita.platform.domain.TransgenicInfo;
import com.nercita.platform.mapper.TransgenicInfoMapper;
import com.nercita.platform.service.ITransgenicInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class TransgenicInfoServiceImpl implements ITransgenicInfoService {

    @Autowired
    TransgenicInfoMapper mapper;

    @Override
    public List<TransgenicInfo> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(TransgenicInfo record) {
        return mapper.insertSelective(record);
    }

    @Override
    public TransgenicInfo selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TransgenicInfo record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
