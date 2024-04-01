package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PermissionEntity;
import com.example.back_system.entity.RoleEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface RoleService extends IService<RoleEntity> {

    /**
     * 分页条件查询角色数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param role 角色数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, RoleEntity role);

    /**
     * 条件查询角色数据
     * @param role 角色数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(RoleEntity role);

    /**
     * 按主键查询角色数据
     * @param roleId 角色ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable roleId);

    /**
     * 添加角色数据
     * @param role 角色数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(RoleEntity role);

    /**
     * 修改角色数据
     * @param role 修改后的角色数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(RoleEntity role);

    /**
     * 逻辑删除角色数据
     * @param ids 需要删除的角色ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除角色数据
     * @param ids 需要删除的角色ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
