package com.nercita.platform.mapper.system;

import com.nercita.platform.common.MyBatisBaseMapper;
import com.nercita.platform.domain.system.SystemAccount;
import org.springframework.stereotype.Repository;

/**
 * SystemAccountMapper继承基类
 */
@Repository
public interface SystemAccountMapper extends MyBatisBaseMapper<SystemAccount> {
    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    public SystemAccount selectUserByLoginName(String userName);
}