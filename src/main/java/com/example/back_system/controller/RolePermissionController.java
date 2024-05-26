package com.example.back_system.controller;

import com.example.back_system.entity.RolePermissionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.RolePermissionService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/rolePermission")
public class RolePermissionController {

    @Resource
    private RolePermissionService rolePermissionService;

    /**
     * 条件查询角色权限数据
     *
     * @param rolePermission 角色权限数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody RolePermissionEntity rolePermission) {
        return rolePermissionService.getCondition(rolePermission);
    }

    /**
     * 根据角色ID和操作标志修改角色权限数据
     *
     * @param roleId 角色ID
     * @param permissionList 权限列表
     * @return ApiResponse<?>
     */
    @PutMapping("/updateByRoleId")
    public ApiResponse<?> updateByRoleId(@RequestParam String roleId,
                                         @RequestBody List<String> permissionList) {
        return rolePermissionService.updateByRoleId(roleId,permissionList);
    }

}
