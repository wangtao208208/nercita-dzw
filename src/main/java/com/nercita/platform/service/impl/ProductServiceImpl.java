package com.nercita.platform.service.impl;

import com.nercita.platform.domain.Product;
import com.nercita.platform.mapper.ProductMapper;
import com.nercita.platform.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    ProductMapper mapper;

    @Override
    public List<Product> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }



    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(Product record) {
        return mapper.insertSelective(record);
    }

    @Override
    public Product selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(Product record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
