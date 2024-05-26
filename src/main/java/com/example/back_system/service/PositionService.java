package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFilter2DTO;
import com.example.back_system.pojo.PositionFilterDTO;

import java.io.Serializable;
import java.util.List;

public interface PositionService extends IService<PositionEntity> {

    /**
     * 分页条件查询兼职数据
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param position 兼职数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, PositionEntity position);

    /**
     * 分页查询兼职数据（带字段和范围）
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param field    字段名称
     * @param range    值范围
     * @param position    查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageByRange(Integer pageNum, Integer pageSize, String field, List<String> range, String position);

    /**
     * 条件查询兼职数据
     * @param position 兼职数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(PositionEntity position);

    /**
     * 按主键查询兼职数据
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable positionId);

    /**
     * 添加兼职数据
     * @param position 兼职数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(PositionEntity position);

    /**
     * 修改兼职数据
     * @param position 修改后的兼职数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(PositionEntity position);

    /**
     * 逻辑删除兼职数据
     * @param delTime 删除时间
     * @param ids 需要删除的兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 还原兼职数据
     * @param ids 需要还原的兼职ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids, String updateTime);

    /**
     * 彻底删除兼职数据
     * @param ids 需要删除的兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);




    /**
     * 分页筛选兼职数据（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageConditionMini(PositionFilterDTO filter);

    /**
     * 分页搜索附近的兼职（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageConditionNearByMini(PositionFilter2DTO filter);

    /**
     * 分页推荐兼职（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageConditionRecommendedMini(PositionFilterDTO filter);

    /**
     * 雇主用户删除发布的兼职（小程序端）
     * @param positionId 需要删除的兼职ID
     * @param delTime 删除时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> deletePositionPublish(String positionId,String delTime);

    /**
     * 按主键查询简单的兼职数据
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getSimplePositionById(Serializable positionId);

    /**
     * 按兼职ID查询发布者用户简单信息
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPublisherById(Serializable positionId);


}
