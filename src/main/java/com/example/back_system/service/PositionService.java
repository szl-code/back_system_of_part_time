package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PermissionEntity;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionDTO;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public interface PositionService extends IService<PositionEntity> {

    /**
     * 分页条件查询兼职数据
     * @param positionDTO 兼职数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(PositionDTO positionDTO);

    /**
     * 条件查询兼职数据
     * @param positionDTO 兼职数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(PositionDTO positionDTO);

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
     * 彻底删除兼职数据
     * @param ids 需要删除的兼职ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
