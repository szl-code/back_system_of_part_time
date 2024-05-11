package com.example.back_system.filter;

import com.example.back_system.pojo.LoginUser;
import com.example.back_system.utils.JwtUtil;
import com.example.back_system.utils.RedisCache;
import com.sun.istack.internal.NotNull;
import io.jsonwebtoken.Claims;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.annotation.Resource;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.rmi.RemoteException;

/**
 * 认证过滤器
 */
@Component
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {
    @Resource
    RedisCache redisCache;

    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest,
                                    @NotNull HttpServletResponse httpServletResponse,
                                    @NotNull FilterChain filterChain) throws ServletException, IOException {
        String token = httpServletRequest.getHeader("token");
        //判断为空
        if (!StringUtils.hasText(token)){
            //放行
            filterChain.doFilter(httpServletRequest,httpServletResponse);
            return;
        }
        //定义用户id
        String userId;
        try {
           Claims claims = JwtUtil.parseJwt(token);
           userId = claims.getSubject();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RemoteException("token非法");
        }
        //从redis取出用户数据
        LoginUser loginUser = redisCache.getCacheObject(userId);
        if (ObjectUtils.isEmpty(loginUser)){
            throw new RemoteException("用户未登录");
        }
        //存入SecurityContextHolder
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        //放行
        filterChain.doFilter(httpServletRequest,httpServletResponse);
    }
}
