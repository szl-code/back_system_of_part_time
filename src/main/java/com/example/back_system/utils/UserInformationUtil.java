package com.example.back_system.utils;

import com.example.back_system.pojo.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class UserInformationUtil {
    /**
     * 获取用户信息
     * @return LoginUser
     */
    public static LoginUser userInformation(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (LoginUser) authentication.getPrincipal();
    }

}
