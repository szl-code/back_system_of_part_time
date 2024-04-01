package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFavoritesDTO;
import com.example.back_system.pojo.ResumeFavoritesDTO;

import java.io.Serializable;
import java.util.List;

public interface ResumeFavoritesService extends IService<ResumeFavoritesEntity> {

    /**
     * 分页条件查询收藏的简历数据
     * @param resumeFavorite 收藏的简历数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(ResumeFavoritesDTO resumeFavorite);

    /**
     * 条件查询收藏的简历数据
     * @param resumeFavorite 收藏的简历数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(ResumeFavoritesDTO resumeFavorite);

    /**
     * 按主键查询收藏的简历数据
     * @param resumeFavoritesId 收藏的简历ID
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
     * 修改收藏的简历数据
     * @param resumeFavorites 修改后的收藏的简历数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(ResumeFavoritesEntity resumeFavorites);

    /**
     * 逻辑删除收藏的简历数据
     * @param ids 需要删除的收藏的简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除收藏的简历数据
     * @param ids 需要删除的收藏的简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
