package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("resume_favorites")
public class ResumeFavoritesEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "resume_favorites_id", type = IdType.ASSIGN_UUID)
    private String resumeFavoritesId;

    @TableField(value = "resume_id")
    private String resumeId; // 简历ID

    @TableField(value = "user_id")
    private String userId; // 雇主用户ID

    @TableField(value = "collect_time")
    private LocalDateTime collectTime; // 收藏时间

    @TableField(value = "del_flag")
    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

}
