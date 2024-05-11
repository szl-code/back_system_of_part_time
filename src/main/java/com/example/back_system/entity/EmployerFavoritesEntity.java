package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("employer_favorites")
public class EmployerFavoritesEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "employer_favorites_id", type = IdType.ASSIGN_UUID)
    private String employerFavoritesId;

    @TableField(value = "employer_info_id")
    private String employerInfoId; // 雇主信息ID

    @TableField(value = "user_id")
    private String userId; // 大学生用户ID

    @TableField(value = "collect_time")
    private LocalDateTime collectTime; // 收藏时间

    @TableField(value = "del_flag")
    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

}
