package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFavoritesDTO;

import java.io.Serializable;
import java.util.List;

public interface PositionTypeService extends IService<PositionTypeEntity> {

    /**
     * 分页条件查询兼职分类数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, PositionTypeEntity positionType);

    /**
     * 条件查询兼职分类数据
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(PositionTypeEntity positionType);

    /**
     * 按主键查询兼职分类数据
     * @param positionTypeId 兼职分类ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable positionTypeId);

    /**
     * 添加兼职分类数据
     * @param positionType 兼职分类数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(PositionTypeEntity positionType);

    /**
     * 修改兼职分类数据
     * @param positionType 修改后的收兼职分类数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(PositionTypeEntity positionType);

    /**
     * 逻辑删除兼职分类数据
     * @param ids 需要删除的兼职分类ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除兼职分类数据
     * @param ids 需要删除的兼职分类ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
