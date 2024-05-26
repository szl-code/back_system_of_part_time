package com.example.back_system.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ChatListDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String myId; // 我的ID

    private String oppositeId; // 对面用户的ID
    private String oppositeAvatar; // 对面用户的头像
    private String oppositeNickname; // 对面用户的昵称

    private String latestMessage; // 最近一条消息
    private LocalDateTime time; // 时间

    private Integer unread; // 未读消息数量
    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

}
