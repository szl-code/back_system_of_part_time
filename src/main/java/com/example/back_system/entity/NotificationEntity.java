package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("notification")
public class NotificationEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "notification_id", type = IdType.ASSIGN_UUID)
    private String notificationId;

    @TableField(value = "title")
    private String title; // 通知标题

    @TableField(value = "message")
    private String message; // 通知内容

    @TableField(value = "sender_id")
    private String senderId; // 发送者ID

    @TableField(value = "receiver_id")
    private String receiverId; // 接收者ID

    @TableField(value = "notification_type")
    private String notificationType; // 消息通知类型（0来自系统/管理员，1来自雇主用户）

    @TableField(value = "is_read")
    private String isRead; // 是否已读（0-未读，1-已读），默认为0

    @TableField(value = "create_time")
    private LocalDateTime createTime; // 消息通知时间

    @TableField(value = "del_flag")
    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

}
