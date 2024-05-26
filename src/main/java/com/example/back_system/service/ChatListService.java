package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.ChatListEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface ChatListService extends IService<ChatListEntity> {

    /**
     * 分页条件查询聊天列表
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param id 聊天列表ID或收发方用户ID
     * @param delFlag 逻辑删除状态
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, String id,String delFlag);

    /**
     * 按id查询聊天列表数据
     * @param id 聊天列表ID或收发方用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getListById(Serializable id);

    /**
     * 逻辑删除聊天列表数据
     * @param ids 需要删除的聊天列表ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 还原聊天列表数据
     * @param ids 需要还原的聊天列表ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids);

    /**
     * 彻底删除聊天列表数据
     * @param ids 需要删除的聊天列表ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 查询当前用户的聊天列表
     * @return ApiResponse<?>
     */
    ApiResponse<?> getMyChatList();

    /**
     * 退出聊天时将未读数置0（小程序端使用）
     * @param id 聊天ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> resetUnread(String id);

}
