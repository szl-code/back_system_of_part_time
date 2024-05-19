package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface PositionTypeService extends IService<PositionTypeEntity> {

    /**
     * 分页条件查询兼职分类数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?> 返回的是未封装的一级和二级分类数据
     */
    ApiResponse<?> getPageUnboxed(Integer pageNum, Integer pageSize, PositionTypeEntity positionType);

    /**
     * 条件查询兼职分类数据
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(PositionTypeEntity positionType);

    /**
     * 条件查询二级兼职分类数据
     * @param positionType 二级兼职分类数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getConditionSecond(PositionTypeEntity positionType);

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
     * @param delTime 删除时间
     * @param ids 需要删除的兼职分类ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime,List<String> ids);

    /**
     * 还原兼职分类数据
     * @param ids 需要还原的兼职分类ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids,String updateTime);

    /**
     * 彻底删除兼职分类数据
     * @param ids 需要删除的兼职分类ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 条件查询一级兼职分类数据
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?> 一级分类数据
     */
    ApiResponse<?> conditionFirst(PositionTypeEntity positionType);

    /**
     * 查询封装的一级和二级兼职分类数据（小程序端使用）
     * @return ApiResponse<?> 封装好的分类数据
     */
    ApiResponse<?> getAllTypeBoxed();

}
