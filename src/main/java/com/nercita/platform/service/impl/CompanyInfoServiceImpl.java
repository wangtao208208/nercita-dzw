package com.nercita.platform.service.impl;

import com.nercita.platform.domain.CompanyInfo;
import com.nercita.platform.mapper.CompanyInfoMapper;
import com.nercita.platform.service.ICompanyInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class CompanyInfoServiceImpl implements ICompanyInfoService {

    @Autowired
    CompanyInfoMapper mapper;

    @Override
    public List<CompanyInfo> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(CompanyInfo record) {
        return mapper.insertSelective(record);
    }

    @Override
    public CompanyInfo selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(CompanyInfo record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
