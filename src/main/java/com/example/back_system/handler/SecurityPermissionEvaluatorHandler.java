package com.example.back_system.handler;

import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;

/**
 * 自定义权限校验处理
 */
@Component
public class SecurityPermissionEvaluatorHandler implements PermissionEvaluator {
    /**
     * 请求对象，包含当前请求页面的地址和权限
     */
    @Resource
    private HttpServletRequest request;

    /**
     * 路径匹配对象，用作路径验证
     */
    @Resource
    private AntPathMatcher antPathMatcher;

    @Override
    public boolean hasPermission(Authentication authentication, Object targetDomainObject, Object permission) {
        // 循环所有的权限，并且根据uri路径验证是否有权限
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            if(antPathMatcher.match(authority.getAuthority(),request.getRequestURI())){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hasPermission(Authentication authentication, Serializable targetId, String targetType, Object permission) {
        return false;
    }
}
