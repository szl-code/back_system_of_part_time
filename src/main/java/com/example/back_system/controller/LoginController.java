package com.example.back_system.controller;

import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.LoginUserDTO;
import com.example.back_system.service.LoginService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
public class LoginController {
    @Resource
    LoginService loginService;

    /**
     * 使用电话号码注册
     * @param register 用户注册信息
     * @return ApiResponse<?>
     */
    @PostMapping("/register")
    public ApiResponse<?> register(@RequestBody LoginUserDTO register){
        return loginService.register(register);
    }

    /**
     * 登录
     * @param user 登录信息
     * @return ApiResponse<?>
     */
    @PostMapping("/login")
    public ApiResponse<?> login(@RequestBody LoginUserDTO user){
        return loginService.login(user);
    }

    /**
     * 登出
     * @return 登出结果
     */
    @GetMapping("/logout")
    public ApiResponse<?> logout(){
        return loginService.logout();
    }

    /**
     * 注销当前登录账号
     * @param password 账号密码
     * @return 操作结果
     */
    @GetMapping("/destroyAccount")
    public ApiResponse<?> destroyAccount(@RequestParam String password){
        return loginService.destroyAccount(password);
    }


}
