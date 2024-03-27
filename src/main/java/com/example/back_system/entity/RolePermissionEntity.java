package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("role_permission")
public class RolePermissionEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableField(value = "role_id")
    private String roleId;

    @TableField(value = "permission_id")
    private String permissionId;

}
