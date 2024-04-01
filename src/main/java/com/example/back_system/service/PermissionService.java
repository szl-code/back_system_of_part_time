package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.entity.PermissionEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface PermissionService extends IService<PermissionEntity> {

    /**
     * 分页条件查询权限数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param permission 权限数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, PermissionEntity permission);

    /**
     * 条件查询权限数据
     * @param permission 权限数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(PermissionEntity permission);

    /**
     * 按主键查询权限数据
     * @param permissionId 权限ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable permissionId);

    /**
     * 添加权限数据
     * @param permission 权限数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(PermissionEntity permission);

    /**
     * 修改权限数据
     * @param permission 修改后的权限数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(PermissionEntity permission);

    /**
     * 逻辑删除权限数据
     * @param ids 需要删除的权限ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除权限数据
     * @param ids 需要删除的权限ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
