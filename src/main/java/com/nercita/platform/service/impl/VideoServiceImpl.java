package com.nercita.platform.service.impl;

import com.nercita.platform.domain.Video;
import com.nercita.platform.mapper.VideoMapper;
import com.nercita.platform.service.IVideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务逻辑服务类
 */
@Service
public class VideoServiceImpl implements IVideoService {

    @Autowired
    VideoMapper mapper;

    @Override
    public List<Video> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(Video record) {
        return mapper.insertSelective(record);
    }

    @Override
    public Video selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(Video record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
