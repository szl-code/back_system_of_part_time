package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("position_favorites")
public class PositionFavoritesEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "position_favorites_id", type = IdType.ASSIGN_UUID)
    private String positionFavoritesId;

    @TableField(value = "position_id")
    private String positionId; // 兼职岗位ID

    @TableField(value = "user_id")
    private String userId; // 大学生用户ID

    @TableField(value = "create_time")
    private LocalDateTime createTime; // 收藏时间

    @TableField(value = "del_flag")
    private String delFlag = "0"; // 删除标志（0未删除，1已删除），默认为0

}
