package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class NotificationDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String notificationId;
    private String title; // 通知标题
    private String message; // 通知内容

    private String senderId; // 发送者ID
    private String senderNickname; // 发送者昵称
    private String senderAvatar; // 发送者头像

    private String receiverId; // 接收者ID
    private String notificationType; // 消息通知类型（0来自系统/管理员，1来自雇主用户）
    private String isRead; // 是否已读（0-未读，1-已读），默认为0
    private LocalDateTime createTime; // 消息通知时间
    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

}
