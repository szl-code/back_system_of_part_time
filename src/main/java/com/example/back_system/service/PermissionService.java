package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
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
     * @param delTime 删除时间
     * @param ids 需要删除的权限ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 还原权限数据
     * @param ids 需要还原的权限ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids, String updateTime);

    /**
     * 彻底删除权限数据
     * @param ids 需要删除的权限ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 启用、停用权限数据
     *
     * @param ids    需要启用、停用的权限ID
     * @param status 启用或停用的状态
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> lockOrNot(List<String> ids, String status, String updateTime);

}
