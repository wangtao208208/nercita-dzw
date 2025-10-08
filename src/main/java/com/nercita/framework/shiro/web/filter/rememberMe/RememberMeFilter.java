package com.nercita.framework.shiro.web.filter.rememberMe;

import com.nercita.framework.shiro.service.LoginService;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.AccessControlFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/**
 * 退出过滤器
 *
 * @author wangll
 */
public class RememberMeFilter extends AccessControlFilter {
    private static final Logger log = LoggerFactory.getLogger(RememberMeFilter.class);

    @Autowired
    LoginService loginService;

    @Override
    protected boolean isAccessAllowed(ServletRequest request, ServletResponse response, Object o) throws Exception {
        Subject subject = getSubject(request, response);
        if (subject == null) {
            return false;
        }

        return true;
    }

    @Override
    protected boolean onAccessDenied(ServletRequest servletRequest, ServletResponse servletResponse) throws Exception {
        return false;
    }
}
