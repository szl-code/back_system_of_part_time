package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import org.springframework.web.bind.annotation.*;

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
     * 逻辑删除兼职收藏数据
     * @param ids 需要删除的兼职收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除兼职收藏数据
     *
     * @param ids 需要删除的兼职收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 还原兼职收藏数据
     * @param ids 需要还原的兼职收藏ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(@RequestBody List<String> ids);

    /**
     * 添加收藏的兼职数据
     * @param positionFavorites 收藏的兼职数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(PositionFavoritesEntity positionFavorites);

}
