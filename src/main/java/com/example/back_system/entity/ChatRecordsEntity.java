package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("chat_records")
public class ChatRecordsEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "record_id", type = IdType.ASSIGN_UUID)
    private String recordId;

    @TableField(value = "sender_id")
    private String senderId; // 发送者ID

    @TableField(value = "receiver_id")
    private String receiverId; // 接收者ID

    @TableField(value = "message")
    private String message; // 聊天内容

    @TableField(value = "create_time")
    private LocalDateTime createTime; // 发送时间

    @TableField(value = "del_flag")
    private String delFlag = "0"; // 删除标志（0未删除，1已删除），默认为0

}
