package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.entity.ResumeEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface ResumeService extends IService<ResumeEntity> {

    /**
     /**
     * 分页条件查询简历数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, ResumeEntity resume);

    /**
     * 条件查询简历数据
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(ResumeEntity resume);

    /**
     * 按主键查询简历数据
     * @param resumeId 简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable resumeId);

    /**
     * 添加简历数据
     * @param resume 简历数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(ResumeEntity resume);

    /**
     * 修改简历数据
     * @param resume 修改后的简历数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(ResumeEntity resume);

    /**
     * 逻辑删除简历数据
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 彻底删除简历数据
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

}
