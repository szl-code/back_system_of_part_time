package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("user_role")
public class UserRoleEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableField(value = "user_id")
    private String userId;

    @TableField(value = "permission_id")
    private String permissionId;

}
