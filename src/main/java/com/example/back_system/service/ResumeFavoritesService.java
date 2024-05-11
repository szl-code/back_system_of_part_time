package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface ResumeFavoritesService extends IService<ResumeFavoritesEntity> {

    /**
     * 分页条件查询简历收藏数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param resumeFavorite     简历收藏数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, ResumeFavoritesEntity resumeFavorite);

    /**
     * 按主键查询简历收藏数据
     *
     * @param resumeFavoritesId 简历收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable resumeFavoritesId);

    /**
     * 添加收藏的简历数据
     * @param resumeFavorites 收藏的简历数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(ResumeFavoritesEntity resumeFavorites);

    /**
     * 逻辑删除简历收藏数据
     * @param ids 需要删除的简历收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除简历收藏数据
     *
     * @param ids 需要删除的简历收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 还原简历收藏数据
     * @param ids 需要还原的简历收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids);

}
