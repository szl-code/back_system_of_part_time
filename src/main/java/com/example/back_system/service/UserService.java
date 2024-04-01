package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.RoleEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface UserService extends IService<UserEntity> {

    /**
     * 分页条件查询用户数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param user 用户数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, UserEntity user);

    /**
     * 条件查询用户数据
     * @param user 用户数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(UserEntity user);

    /**
     * 按主键查询用户数据
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable userId);

    /**
     * 添加用户数据
     * @param user 用户数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(UserEntity user);

    /**
     * 修改用户数据
     * @param user 修改后的用户数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(UserEntity user);

    /**
     * 逻辑删除用户数据
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除用户数据
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
