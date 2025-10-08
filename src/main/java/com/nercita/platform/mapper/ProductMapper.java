package com.nercita.platform.mapper;

import com.nercita.platform.common.MyBatisBaseMapper;
import com.nercita.platform.domain.Product;
import org.springframework.stereotype.Repository;

/**
 * ProductMapper继承基类
 */
@Repository
public interface ProductMapper extends MyBatisBaseMapper<Product> {

}