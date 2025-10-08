package com.nercita.platform.mapper;

import com.nercita.platform.domain.DictPlant;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Repository
public interface DictPlantMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(DictPlant record);

    int insertSelective(DictPlant record);

    DictPlant selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(DictPlant record);

    int updateByPrimaryKey(DictPlant record);

    /**
     * 根据条件查询数据集合
     *
     * @param map
     * @return
     */
    List<DictPlant> selectMap(HashMap map);

    /**
     * 根据条件获取植物集合
     *
     * @return
     */
    List<DictPlant> getPlantPage(DictPlant plant);

    int deleteByIds(String ids);

    DictPlant getById(String id);
}