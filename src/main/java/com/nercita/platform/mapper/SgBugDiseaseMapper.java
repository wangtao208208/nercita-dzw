package com.nercita.platform.mapper;

import com.nercita.platform.domain.SgBugDisease;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.logging.Handler;

@Repository
public interface SgBugDiseaseMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(SgBugDisease record);

    int insertSelective(SgBugDisease record);

    SgBugDisease selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(SgBugDisease record);

    int updateByPrimaryKey(SgBugDisease record);

    List<SgBugDisease> selectMap(HashMap map);
}