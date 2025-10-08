package com.nercita.platform.mapper;

import com.nercita.platform.domain.CropVarieties;
import com.nercita.platform.domain.SgBugDisease;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 作物品种 Mapper 接口（MySQL 5.7 兼容）
 */
@Mapper
public interface CropVarietiesMapper {

    List<CropVarieties> selectMap(HashMap map);

    /**
     * 插入一条记录
     */
    int insert(CropVarieties entity);

    /**
     * 根据主键更新（只更新非 null 字段）
     */
    int updateById(CropVarieties entity);

    /**
     * 根据主键查询
     */
    CropVarieties selectById(@Param("id") String id);

    /**
     * 查询所有记录
     */
    List<CropVarieties> selectByIndustry(String industrys);

    /**
     * 根据品种名称模糊查询
     */
    List<CropVarieties> selectByVarietyName(@Param("varietyName") String varietyName);

    /**
     * 根据申请单位查询
     */
    List<CropVarieties> selectByApplicant(@Param("applicant") String applicant);

    /**
     * 根据查询条件查询
     */
    List<CropVarieties> selectByCondition(@Param("condition") String condition);


    List<CropVarieties> selectAll(@Param("applicant") String applicant);

    List<CropVarieties> selectAll(Map<String, Object> map);


    /**
     * 根据主键删除
     */
    int deleteByIds(@Param("ids") String ids);

}
