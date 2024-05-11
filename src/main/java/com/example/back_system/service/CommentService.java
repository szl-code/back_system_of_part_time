package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface CommentService extends IService<CommentEntity> {

    /**
     * 分页条件查询评价数据
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param comment 评价数据分页查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, CommentEntity comment);

    /**
     * 条件查询评价数据
     * @param comment 评价数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(CommentEntity comment);

    /**
     * 根据评价ID查询评价数据
     * @param commentId 评价ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable commentId);

    /**
     * 添加评价数据
     * @param comment 评价数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(CommentEntity comment);

    /**
     * 修改评价数据
     * @param comment 修改后的评价数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(CommentEntity comment);

    /**
     * 逻辑删除评价数据
     * @param delTime 删除时间
     * @param ids 需要删除的评价数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 还原评价数据
     * @param ids 需要还原的评价ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids, String updateTime);

    /**
     * 彻底删除评价数据
     * @param ids 需要删除的评价数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);
}
