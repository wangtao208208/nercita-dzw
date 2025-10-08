package com.nercita.platform.common;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * Mapper公共基类，由MybatisGenerator自动生成请勿修改
 *
 * @param <Model> The Model Class 这里是泛型不是Model类
 */
public interface MyBatisBaseMapper<Model> {

    Model selectByPrimaryKey(Integer id);

    List<Model> selectAll(Map<String, Object> map);

    int deleteByPrimaryKey(@Param(value = "ids") String ids);

    int insertSelective(Model record);

    int updateByPrimaryKeySelective(Model record);

}