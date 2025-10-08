package com.nercita.platform.mapper;

import com.nercita.platform.domain.PestDiseaseInfo;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Repository
public interface PestDiseaseInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(PestDiseaseInfo record);

    int insertSelective(PestDiseaseInfo record);

    PestDiseaseInfo selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(PestDiseaseInfo record);

    int updateByPrimaryKey(PestDiseaseInfo record);
    List<PestDiseaseInfo> selectByMap(HashMap map);
    List<PestDiseaseInfo> selectByMapLimt(HashMap map);

//    List<PestDiseaseInfoVO> getList(PestDiseaseInfo info);

    int deletByIds(String id);
}