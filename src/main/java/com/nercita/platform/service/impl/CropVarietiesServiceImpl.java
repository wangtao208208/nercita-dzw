package com.nercita.platform.service.impl;

import com.nercita.platform.domain.CropVarieties;
import com.nercita.platform.mapper.CropVarietiesMapper;
import com.nercita.platform.service.CropVarietiesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CropVarietiesServiceImpl implements CropVarietiesService {

    @Autowired
    private CropVarietiesMapper CropVarietiesMapper;
    

    @Override
    public int update(CropVarieties variety) {
        return CropVarietiesMapper.updateById(variety);
    }

    @Override
    public CropVarieties getById(String id) {
        return CropVarietiesMapper.selectById(id);
    }

    @Override
    public List<CropVarieties> listByIndustry(String industrys) {
        return CropVarietiesMapper.selectByIndustry(industrys);
    }

    @Override
    public List<CropVarieties> listByVarietyName(String name) {
        return CropVarietiesMapper.selectByVarietyName(name);
    }

    @Override
    public List<CropVarieties> listByApplicant(String applicant) {
        return CropVarietiesMapper.selectByApplicant(applicant);
    }

    @Override
    public List<CropVarieties> listAll(Map<String, Object> map) {
        return CropVarietiesMapper.selectAll(map);
    }


    @Override
    public int removeById(String id) {
        return CropVarietiesMapper.deleteByIds(id);
    }
}