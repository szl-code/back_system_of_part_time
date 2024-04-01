package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ChatRecordsDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String recordId;

    private String senderId; // 发送者ID
    private String senderNickname; // 发送者昵称
    private String senderAvatar; // 发送者头像

    private String receiverId; // 接收者ID
    private String receiverNickname; // 接收者昵称
    private String receiverAvatar; // 接收者头像

    private String message; // 聊天内容

    private LocalDateTime createTime; // 发送时间

    private Integer pageNum = 1; // 默认是第1页
    private Integer pageSize = 10; // 默认条数为10

    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

}
