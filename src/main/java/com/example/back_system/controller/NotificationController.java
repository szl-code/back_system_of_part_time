package com.example.back_system.controller;

import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.NotificationService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Resource
    private NotificationService notificationService;

    /**
     * 分页条件查询通知数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param notification 通知数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody NotificationEntity notification) {
        return notificationService.getPage(pageNum, pageSize, notification);
    }

    /**
     * 条件查询通知数据
     * @param notification 通知数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody NotificationEntity notification) {
        return notificationService.getCondition(notification);
    }

    /**
     * 按主键查询通知数据
     * @param notificationId 通知ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{notificationId}")
    public ApiResponse<?> getById(@PathVariable Serializable notificationId) {
        return notificationService.getOneById(notificationId);
    }

    /**
     * 添加通知数据
     * @param notification 通知数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody NotificationEntity notification) {
        return notificationService.addOne(notification);
    }

    /**
     * 修改通知数据
     * @param notification 修改后的通知数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody NotificationEntity notification) {
        return notificationService.updateOne(notification);
    }

    /**
     * 通知数据标为已读
     * @param ids 需要标为已读的通知ID
     * @return ApiResponse<?>
     */
    @PutMapping("/read")
    public ApiResponse<?> read(@RequestBody List<String> ids) {
        return notificationService.read(ids);
    }

    /**
     * 逻辑删除通知数据
     * @param ids 需要删除的通知ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return notificationService.deleteLogical(ids);
    }

    /**
     * 还原通知数据
     * @param ids 需要还原的通知ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids) {
        return notificationService.restore(ids);
    }

    /**
     * 彻底删除通知数据
     * @param ids 需要删除的通知ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return notificationService.deleteCompletely(ids);
    }

    /**
     * 查询当前用户通知
     * @return ApiResponse<?>
     */
    @GetMapping("/currentUserNotification")
    public ApiResponse<?> currentUserNotification() {
        return notificationService.currentUserNotification();
    }

    /**
     * 条件查询当前用户收到的通知
     * @param notification 通知数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/currentUserReceivedNotificationCondition")
    public ApiResponse<?> currentUserReceivedNotificationCondition(@RequestBody NotificationEntity notification) {
        notification.setReceiverId(UserInformationUtil.userInformation().getUser().getUserId());
        return notificationService.getCondition(notification);
    }

    /**
     * 根据 notificationId 查询当前用户收到的通知
     * @param notificationId 通知ID
     * @return ApiResponse<?> 返回封装过的通知数据
     */
    @GetMapping("/getNotificationById")
    public ApiResponse<?> getNotificationBoxedById(@RequestParam String notificationId) {
        return notificationService.getNotificationBoxedById(notificationId);
    }

    /**
     * 当前用户标记通知为已读
     * @param notificationId 通知ID
     * @return ApiResponse<?>
     */
    @GetMapping("/markNotificationRead")
    public ApiResponse<?> markNotificationRead(@RequestParam String notificationId) {
        return notificationService.markNotificationRead(notificationId);
    }

    /**
     * 发送通知
     * @param notification 通知数据
     * @return ApiResponse<?>
     */
    @PostMapping("/sendNotification")
    public ApiResponse<?> sendNotification(@RequestBody NotificationEntity notification) {
        notification.setSenderId(UserInformationUtil.userInformation().getUser().getUserId());
        notification.setNotificationType("1");
        return notificationService.addOne(notification);
    }


}
