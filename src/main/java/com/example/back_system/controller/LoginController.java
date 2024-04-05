package com.example.back_system.controller;

import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.LoginUserDTO;
import com.example.back_system.service.LoginService;
import com.example.back_system.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
public class LoginController {
    @Resource
    LoginService loginService;
    @Resource
    UserService userService;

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
//
//
//

//
//    /**
//     * 注销
//     * @param tel
//     * @param captcha
//     * @return
//     */
//    @PostMapping("/logoff")
//    public ApiResponse<?> logoff(@RequestParam("tel") String tel,@RequestParam("captcha")  String captcha){
//        Object cacheObject = redisCache.getCacheObject("tel");
//        if (captcha.equals(cacheObject)){
//
//            return new ResponseResult<>(200,"验证码错误");
//        }
//        return loginService.logoff(tel);
//    }
//
//    /**
//     *密码修改
//     * @param tel
//     * @param password
//     * @return
//     */
//    @GetMapping("/updatePassword")
//    public ApiResponse<?> updatePassword(@RequestParam("tel") String tel,@RequestParam("password")  String password){
//        String encode = passwordEncoder.encode(password);
//        boolean update = userService.update(new User().setPassword(encode), new QueryWrapper<User>().eq("tel", tel));
//        if (update){
//            return new ResponseResult<>(200,"修改成功！");
//        }
//        return new ResponseResult<>(300,"修改失败");

}
