package com.example.back_system.controller;

import com.example.back_system.entity.RoleEntity;
import com.example.back_system.entity.RolePermissionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.RolePermissionService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/rolePermission")
public class RolePermissionController {

    @Resource
    private RolePermissionService rolePermissionService;

    /**
     * 分页条件查询角色权限数据
     *
     * @param pageNum        当前页数
     * @param pageSize       每页条数
     * @param rolePermission 角色权限数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody RolePermissionEntity rolePermission) {
        return rolePermissionService.getPage(pageNum, pageSize, rolePermission);
    }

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
     * 添加角色权限数据
     *
     * @param rolePermission 角色权限数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody RolePermissionEntity rolePermission) {
        return rolePermissionService.addOne(rolePermission);
    }

//    /**
//     * 修改角色权限数据
//     * @param rolePermission 修改后的角色权限数据
//     * @return ApiResponse<?>
//     */
//    @PutMapping("/update")
//    public ApiResponse<?> update(@RequestBody RolePermissionEntity rolePermission) {
//        return rolePermissionService.updateOne(rolePermission);
//    }

    /**
     * 根据角色ID彻底删除角色权限数据
     *
     * @param roleIdList 需要删除的角色ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteByRoleId")
    public ApiResponse<?> deleteByRoleId(@RequestBody List<String> roleIdList) {
        return rolePermissionService.deleteByRoleId(roleIdList);
    }

    /**
     * 根据权限ID彻底删除角色权限数据
     *
     * @param permissionIdList 需要删除的权限ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteByPermissionId")
    public ApiResponse<?> deleteByPermissionId(@RequestBody List<String> permissionIdList) {
        return rolePermissionService.deleteByPermissionId(permissionIdList);
    }

    /**
     * 根据角色ID和权限ID彻底删除角色权限数据
     *
     * @param ids 需要删除的角色ID和权限ID组合
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteById")
    public ApiResponse<?> deleteById(@RequestBody List<RolePermissionEntity> ids) {
        return rolePermissionService.deleteByIds(ids);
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
