package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("comment")
public class CommentEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "comment_id", type = IdType.ASSIGN_UUID)
    private String commentId;

    @TableField(value = "message")
    private String message;

    @TableField(value = "student_id")
    private String studentId; // 评价的大学生用户ID

    @TableField(value = "employer_id")
    private String employerId; // 被评价的雇主ID

    @TableField(value = "score")
    private Double score = 5.0; // 评分，默认5.0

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

}
