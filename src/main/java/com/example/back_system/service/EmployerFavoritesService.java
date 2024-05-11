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
     * 逻辑删除雇主收藏数据
     * @param ids 需要删除的雇主收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除雇主收藏数据
     *
     * @param ids 需要删除的雇主收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 还原雇主收藏数据
     * @param ids 需要还原的雇主收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids);
}
