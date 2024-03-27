package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("permission")
public class PermissionEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "permission_id", type = IdType.ASSIGN_UUID)
    private String permissionId;

    @TableField(value = "permission_name")
    private String permissionName;

    @TableField(value = "status")
    private String status = "0"; // 权限状态（0正常 1停用），默认为0

    @TableField(value = "path")
    private String path;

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
