package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface ChatRecordsService extends IService<ChatRecordsEntity> {

    /**
     * 分页条件查询聊天数据
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param chatRecords 聊天数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, ChatRecordsEntity chatRecords);

    /**
     * 条件查询聊天数据
     * @param chatRecords 聊天数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(ChatRecordsEntity chatRecords);

    /**
     * 按主键查询聊天数据
     * @param recordId 聊天ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable recordId);

    /**
     * 添加聊天数据
     * @param record 聊天数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(ChatRecordsEntity record);

    /**
     * 修改聊天数据
     * @param record 修改后的聊天数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(ChatRecordsEntity record);

    /**
     * 逻辑删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 还原聊天数据
     * @param ids 需要还原的聊天ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids);

    /**
     * 彻底删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 发送消息（小程序端使用）
     * @param record 消息数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> sendMessage(ChatRecordsEntity record);

    /**
     * 获取当前用户与某个用户的聊天消息（小程序端使用）
     * @param oppositeId 对方用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getMessageWithAnotherUser(String oppositeId);

}
