package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.RolePermissionEntity;
import com.example.back_system.entity.UserRoleEntity;
import com.example.back_system.pojo.ApiResponse;

import java.util.List;

public interface UserRoleService extends IService<UserRoleEntity> {

    /**
     * 分页条件查询用户角色数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param userRole 用户角色数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, UserRoleEntity userRole);

    /**
     * 条件查询用户角色数据
     * @param userRole 用户角色数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(UserRoleEntity userRole);

    /**
     * 添加用户角色数据
     * @param userRole 用户角色数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(UserRoleEntity userRole);

//    /**
//     * 修改用户角色数据
//     * @param userRole 修改后的用户角色限数据
//     * @return ApiResponse<?>
//     */
//    ApiResponse<?> updateOne(UserRoleEntity userRole);

    /**
     * 根据用户ID彻底删除用户角色数据
     * @param userIdList 需要删除的用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByUserId(List<String> userIdList);

    /**
     * 根据角色ID彻底删除用户角色数据
     * @param roleIdList 需要删除的角色ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByRoleId(List<String> roleIdList);

    /**
     * 根据角色ID和用户ID彻底删除用户角色数据
     * @param ids 需要删除的角色ID和用户ID组合
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByIds(List<UserRoleEntity> ids);

}
