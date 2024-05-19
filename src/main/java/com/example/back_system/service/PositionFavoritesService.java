package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface PositionFavoritesService extends IService<PositionFavoritesEntity> {

    /**
     * 分页条件查询兼职收藏数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param positionFavorite     兼职收藏数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, PositionFavoritesEntity positionFavorite);

    /**
     * 按主键查询兼职收藏数据
     *
     * @param positionFavoritesId 兼职收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable positionFavoritesId);

    /**
     * 彻底删除兼职收藏数据
     *
     * @param ids 需要删除的兼职收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 添加收藏的兼职数据
     * @param positionFavorites 收藏的兼职数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(PositionFavoritesEntity positionFavorites);

    /**
     * 根据 positionId 删除兼职收藏数据
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteByPositionId(String positionId);

    /**
     * 条件查询兼职收藏数据
     *
     * @param positionFavorite 查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(PositionFavoritesEntity positionFavorite);

    /**
     * 查询当前用户收藏的所有兼职（小程序端）
     * @return ApiResponse<?> 返回封装的简单的兼职信息
     */
    ApiResponse<?> getAllPositionFavoriteBoxed();

}
