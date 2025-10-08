package com.nercita.platform.service.impl;

import com.nercita.platform.domain.BoardIndustry;
import com.nercita.platform.mapper.BoardIndustryMapper;
import com.nercita.platform.service.IBoardIndustryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class BoardIndustryServiceImpl implements IBoardIndustryService {

    @Autowired
    BoardIndustryMapper mapper;

    @Override
    public List<BoardIndustry> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(BoardIndustry record) {
        return mapper.insertSelective(record);
    }

    @Override
    public BoardIndustry selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(BoardIndustry record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
