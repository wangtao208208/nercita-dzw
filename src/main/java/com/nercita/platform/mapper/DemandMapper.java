package com.nercita.platform.mapper;

import com.nercita.platform.common.MyBatisBaseMapper;
import com.nercita.platform.domain.Demand;
import org.springframework.stereotype.Repository;

/**
 * DemandMapper继承基类
 */
@Repository
public interface DemandMapper extends MyBatisBaseMapper<Demand> {

}