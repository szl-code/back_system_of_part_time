package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.EmployerFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface EmployerFavoritesService extends IService<EmployerFavoritesEntity> {
    /**
     * 分页条件查询雇主收藏数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param employerFavorite     雇主收藏数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, EmployerFavoritesEntity employerFavorite);

    /**
     * 按主键查询雇主收藏数据
     *
     * @param employerFavoritesId 雇主收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable employerFavoritesId);

    /**
     * 条件查询雇主收藏数据
     *
     * @param employerFavorite 查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(EmployerFavoritesEntity employerFavorite);

    /**
     * 彻底删除雇主收藏数据
     *
     * @param ids 需要删除的雇主收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);


    /**
     * 添加雇主信息收藏数据
     * @param employerFavorite 收藏的雇主信息数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(EmployerFavoritesEntity employerFavorite);

    /**
     * 根据雇主信息ID删除雇主收藏数据
     * @param employerInfoId 雇主信息ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByEmployerInfoId(String employerInfoId);

    /**
     * 查询当前用户收藏的所有雇主信息（小程序端）
     * @return ApiResponse<?> 返回封装的雇主信息
     */
    ApiResponse<?> getAllEmployerInfoFavoriteBoxed();

}
