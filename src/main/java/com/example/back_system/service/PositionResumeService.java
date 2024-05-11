package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionResumeEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface PositionResumeService extends IService<PositionResumeEntity> {

    /**
     * 分页条件查询兼职投递数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param positionResume     兼职投递数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, PositionResumeEntity positionResume);

    /**
     * 按主键查询兼职投递数据
     *
     * @param positionResumeId 兼职投递ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable positionResumeId);

    /**
     * 逻辑删除兼职投递数据
     * @param ids 需要删除的兼职投递ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除兼职投递数据
     *
     * @param ids 需要删除的兼职投递ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 还原兼职投递数据
     * @param ids 需要还原的兼职投递ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids);

}
