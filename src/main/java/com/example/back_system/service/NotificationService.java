package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface NotificationService extends IService<NotificationEntity> {

    /**
     * 分页条件查询通知数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param notification 通知数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, NotificationEntity notification);

    /**
     * 条件查询通知数据
     * @param notification 通知数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(NotificationEntity notification);

    /**
     * 按主键查询通知数据
     * @param notificationId 通知ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable notificationId);

    /**
     * 添加通知数据
     * @param notification 通知数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(NotificationEntity notification);

    /**
     * 修改通知数据
     * @param notification 修改后的通知数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(NotificationEntity notification);

    /**
     * 通知数据标为已读
     * @param ids 需要标为已读的通知ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> read(List<String> ids);

    /**
     * 逻辑删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(List<String> ids);

    /**
     * 还原通知数据
     * @param ids 需要还原的通知ID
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
     * 查询当前用户通知
     * @return ApiResponse<?>
     */
    ApiResponse<?> currentUserNotification();

    /**
     * 查询当前用户通知未读数量
     * @return ApiResponse<?>
     */
    ApiResponse<?> unreadNumber();

    /**
     * 根据 notificationId 查询当前用户收到的通知
     * @param notificationId 通知ID
     * @return ApiResponse<?> 返回封装过的通知数据
     */
    ApiResponse<?> getNotificationBoxedById(String notificationId);

    /**
     * 当前用户标记通知为已读
     * @param notificationId 通知ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> markNotificationRead(String notificationId);
}