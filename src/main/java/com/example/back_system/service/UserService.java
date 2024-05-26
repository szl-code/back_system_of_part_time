package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import org.springframework.web.multipart.MultipartFile;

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
     * 添加未认证用户
     *
     * @param userJson 用户数据
     * @param file     用户头像文件
     * @return ApiResponse<?>
     */
    ApiResponse<?> unverifiedUserAdd(String userJson, MultipartFile file);

    /**
     * 添加审核员用户
     *
     * @param userJson 用户数据
     * @param file     用户头像文件
     * @return ApiResponse<?>
     */
    ApiResponse<?> auditorUserAdd(String userJson, MultipartFile file);

    /**
     * 修改用户数据
     * @param userJson 修改后的用户数据
     * @param file 用户头像文件
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(String userJson, MultipartFile file);

    /**
     * 逻辑删除用户数据
     * @param delTime 删除时间
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime,List<String> ids);

    /**
     * 彻底删除用户数据
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 启用、停用用户数据（针对无认证信息的用户）
     * @param ids 需要启用、停用的用户ID
     * @param status 启用或停用的状态
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> lockOrNot(List<String> ids, String status,String updateTime);

    /**
     * 还原用户数据
     * @param ids 需要还原的用户ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids,String updateTime);

    /**
     * 修改当前登录的用户的头像
     *
     * @param multipartFile 头像文件
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateImage(MultipartFile multipartFile, String updateTime);

    /**
     * 修改当前登录的用户信息
     *
     * @param user 用户信息
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateCurrentUserInfo(UserEntity user);

    /**
     * 修改当前登录的用户密码
     * @param password 原密码
     * @param newPassword 新密码
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> updatePassword(String password, String newPassword, String updateTime);

    /**
     * 更新当前登录的用户在redis中的缓存信息
     * @return ApiResponse<?>
     */
    ApiResponse<?> refresh();

    /**
     * 根据用户id获取用户简单信息
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getSimpleUser(String userId);

}
