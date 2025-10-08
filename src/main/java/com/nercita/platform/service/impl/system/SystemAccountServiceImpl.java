package com.nercita.platform.service.impl.system;

import com.nercita.platform.domain.system.SystemAccount;
import com.nercita.platform.mapper.system.SystemAccountMapper;
import com.nercita.platform.service.system.ISystemAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 用户 业务层处理
 *
 * @author wangll
 */
@Service
public class SystemAccountServiceImpl implements ISystemAccountService {

    @Autowired
    SystemAccountMapper mapper;

    @Override
    public SystemAccount selectUserByLoginName(String userName) {
        return mapper.selectUserByLoginName(userName);
    }

    @Override
    public SystemAccount selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public List<SystemAccount> selectAll(Map<String, Object> map) {
        return mapper.selectAll(map);
    }

    @Override
    public int deleteByPrimaryKey(String ids) {
        return mapper.deleteByPrimaryKey(ids);
    }

    @Override
    public int insertSelective(SystemAccount record) {
        return mapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(SystemAccount record) {
        return 0;
    }
}
