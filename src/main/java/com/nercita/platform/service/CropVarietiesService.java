package com.nercita.platform.service;

import java.util.List;
import java.util.Map;

import com.nercita.platform.domain.CropVarieties;

public interface CropVarietiesService {
    int update(CropVarieties varieties);
    CropVarieties getById(String id);
    List<CropVarieties> listByIndustry(String industrys);
    List<CropVarieties> listByVarietyName(String name);
    List<CropVarieties> listByApplicant(String applicant);
    List<CropVarieties> listAll(Map<String, Object> map);
    int removeById(String id);
}
