package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("chat_list")
public class ChatListEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @TableField(value = "my_id")
    private String myId; // 我的ID

    @TableField(value = "opposite_id")
    private String oppositeId; // 对面ID

    @TableField(value = "unread")
    private Integer unread; // 未读消息数量

    @TableField(value = "del_flag")
    private String delFlag; // 逻辑删除状态（0未删除，1已删除），默认为0

}
