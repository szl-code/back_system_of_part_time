package com.example.back_system.controller;

import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.UserRoleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/userRole")
public class UserRoleController {

    @Resource
    private UserRoleService userRoleService;

    /**
     * 获取当前登录用户的角色
     * @return ApiResponse<?>
     */
    @GetMapping("/currentUserRole")
    public ApiResponse<?> currentUserRole() {
        return userRoleService.getCurrentUserRole();
    }

}
