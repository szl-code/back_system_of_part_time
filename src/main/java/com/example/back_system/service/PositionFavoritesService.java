package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionDTO;
import com.example.back_system.pojo.PositionFavoritesDTO;

import java.io.Serializable;
import java.util.List;

public interface PositionFavoritesService extends IService<PositionFavoritesEntity> {

    /**
     * 分页条件查询收藏的兼职数据
     * @param positionFavoritesDTO 收藏的兼职数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(PositionFavoritesDTO positionFavoritesDTO);

    /**
     * 条件查询收藏的兼职数据
     * @param positionFavoritesDTO 收藏的兼职数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(PositionFavoritesDTO positionFavoritesDTO);

    /**
     * 按主键查询收藏的兼职数据
     * @param positionFavoritesId 收藏的兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable positionFavoritesId);

    /**
     * 添加收藏的兼职数据
     * @param positionFavorites 收藏的兼职数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(PositionFavoritesEntity positionFavorites);

    /**
     * 修改收藏的兼职数据
     * @param positionFavorites 修改后的收藏的兼职数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(PositionFavoritesEntity positionFavorites);

    /**
     * 逻辑删除收藏的兼职数
     * @param ids 需要删除的收藏的兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除兼职数据
     * @param ids 需要删除的兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
