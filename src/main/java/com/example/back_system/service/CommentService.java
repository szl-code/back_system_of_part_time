package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.CommentDTO;

import java.io.Serializable;
import java.util.List;

public interface CommentService extends IService<CommentEntity> {

    /**
     * 分页条件查询评价数据
     * @param commentDTO 评价数据分页查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(CommentDTO commentDTO);

    /**
     * 条件查询评价数据
     * @param commentDTO 评价数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(CommentDTO commentDTO);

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
