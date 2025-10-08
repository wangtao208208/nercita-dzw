package com.nercita.platform.mapper;

import com.nercita.platform.common.MyBatisBaseMapper;
import com.nercita.platform.domain.TransgenicInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * TransgenicInfoMapper继承基类
 */
@Repository
public interface TransgenicInfoMapper extends MyBatisBaseMapper<TransgenicInfo> {
    List<TransgenicInfo> selectBySql(Map<String, Object> map);
}