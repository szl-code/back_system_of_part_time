package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("position_type")
public class PositionTypeEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "position_type_id", type = IdType.ASSIGN_UUID)
    private String positionTypeId;

    @TableField(value = "name")
    private String name;

    @TableField(value = "previous_id")
    private String previousId;

    @TableField(value = "create_by")
    private String createBy;

    @TableField(value = "create_time")
    private LocalDateTime createTime;

    @TableField(value = "update_by")
    private String updateBy;

    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    @TableField(value = "del_flag")
    private String delFlag = "0"; // 逻辑删除状态（0未删除 1已删除），默认为0

    @TableField(value = "description")
    private String description;
}
