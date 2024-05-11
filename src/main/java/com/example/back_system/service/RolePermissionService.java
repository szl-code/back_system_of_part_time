package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.RolePermissionEntity;
import com.example.back_system.pojo.ApiResponse;

import java.util.List;

public interface RolePermissionService extends IService<RolePermissionEntity> {

    /**
     * 分页条件查询角色权限数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param rolePermission 角色权限数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, RolePermissionEntity rolePermission);

    /**
     * 条件查询角色权限数据
     * @param rolePermission 角色权限数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(RolePermissionEntity rolePermission);

    /**
     * 添加角色权限数据
     * @param rolePermission 角色权限数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(RolePermissionEntity rolePermission);

//    /**
//     * 修改角色权限数据
//     * @param rolePermission 修改后的角色权限数据
//     * @return ApiResponse<?>
//     */
//    ApiResponse<?> updateOne(RolePermissionEntity rolePermission);

    /**
     * 根据角色ID彻底删除角色权限数据
     * @param roleIdList 需要删除的角色ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByRoleId(List<String> roleIdList);

    /**
     * 根据权限ID彻底删除角色权限数据
     * @param permissionIdList 需要删除的权限ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByPermissionId(List<String> permissionIdList);

    /**
     * 根据角色ID和权限ID彻底删除角色权限数据
     * @param ids 需要删除的角色ID和权限ID组合
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByIds(List<RolePermissionEntity> ids);

    /**
     * 根据角色ID和操作标志修改角色权限数据
     *
     * @param roleId 角色ID
     * @param permissionList 权限列表
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateByRoleId(String roleId, List<String> permissionList);

}
