package com.nercita.framework.shiro.service;

import com.nercita.common.constant.Constants;
import com.nercita.common.exception.user.*;
import com.nercita.common.utils.MessageUtils;
import com.nercita.framework.manager.AsyncManager;
import com.nercita.framework.manager.factory.AsyncFactory;
import com.nercita.platform.domain.system.SystemAccount;
import com.nercita.platform.service.system.ISystemAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 登录校验方法
 *
 * @author ruoyi
 */
@Component
public class LoginService {
    @Autowired
    private PasswordService passwordService;

    @Autowired
    private ISystemAccountService accountService;

    /**
     * 登录
     */
    public SystemAccount login(String username, String password) {

//        // 用户名或密码为空 错误
//        if (StringUtils.isEmpty(username) || StringUtils.isEmpty(password)) {
//            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("not.null")));
//            throw new UserNotExistsException();
//        }
//        // 密码如果不在指定范围内 错误
//        if (password.length() < UserConstants.PASSWORD_MIN_LENGTH
//                || password.length() > UserConstants.PASSWORD_MAX_LENGTH) {
//            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
//            throw new UserPasswordNotMatchException();
//        }
//
//        // 用户名不在指定范围内 错误
//        if (username.length() < UserConstants.USERNAME_MIN_LENGTH
//                || username.length() > UserConstants.USERNAME_MAX_LENGTH) {
//            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
//            throw new UserPasswordNotMatchException();
//        }

        // 查询用户信息
        SystemAccount user = accountService.selectUserByLoginName(username);

//        if (user == null && maybeMobilePhoneNumber(username)) {
//            user = userService.selectUserByPhoneNumber(username);
//        }
//
//        if (user == null && maybeEmail(username)) {
//            user = userService.selectUserByEmail(username);
//        }

        if (user == null) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.not.exists")));
            throw new UserNotExistsException();
        }

        if (user.getIsenabled().equals(0)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.blocked", "用户被禁用")));
            throw new UserBlockedException("用户被禁用");
        }

        passwordService.validate(user, password);

        AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
//        recordLoginInfo(user);

        return user;
    }

//    private boolean maybeEmail(String username) {
//        if (!username.matches(UserConstants.EMAIL_PATTERN)) {
//            return false;
//        }
//        return true;
//    }
//
//    private boolean maybeMobilePhoneNumber(String username) {
//        if (!username.matches(UserConstants.MOBILE_PHONE_NUMBER_PATTERN)) {
//            return false;
//        }
//        return true;
//    }

    /**
     * 记录登录信息
     */
//    public void recordLoginInfo(SystemAccount user) {
//        user.setLoginIp(ShiroUtils.getIp());
//        user.setLoginDate(DateUtils.getNowDate());
//        userService.updateUserInfo(user);
//    }
}
