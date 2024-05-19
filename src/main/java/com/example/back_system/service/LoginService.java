package com.example.back_system.service;

import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.LoginUserDTO;

public interface LoginService {


    /**
     * 使用电话号码注册
     * @param register 用户注册信息
     * @return ApiResponse<?>
     */
    ApiResponse<?> register(LoginUserDTO register);

    /**
     * 登录
     * @param user 登录信息
     * @return ApiResponse<?>
     */
    ApiResponse<?> login(LoginUserDTO user);

    /**
     * 登出
     * @return 登出结果
     */
    ApiResponse<?> logout();


    /**
     * 注销当前登录账号
     * @param password 账号密码
     * @return 操作结果
     */
    ApiResponse<?> destroyAccount(String password);
}
