package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("position_resume")
public class PositionResumeEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @TableField(value = "position_id")
    private String positionId; // 兼职岗位ID

    @TableField(value = "resume_id")
    private String resumeId; // 简历ID

    @TableField(value = "status")
    private String status; // 投递状态（0-待录取 1-邀面试 2-已录取 3-不合适）默认为0

    @TableField(value = "deliver_time")
    private LocalDateTime deliverTime; // 收藏时间

    @TableField(value = "del_flag")
    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

}
