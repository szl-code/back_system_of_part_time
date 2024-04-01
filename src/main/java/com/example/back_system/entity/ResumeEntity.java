package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("resume")
public class ResumeEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "resume_id", type = IdType.ASSIGN_UUID)
    private String resumeId;

    @TableField(value = "name")
    private String name;

    @TableField(value = "sex")
    private String sex; // 性别（0 男，1 女）默认为0

    @TableField(value = "tel")
    private String tel;

    @TableField(value = "email")
    private String email;

    @TableField(value = "photo")
    private String photo;

    @TableField(value = "school")
    private String school;

    @TableField(value = "major")
    private String major;

    @TableField(value = "project_experiences")
    private String projectExperiences;

    @TableField(value = "campus_experiences")
    private String campusExperiences;

    @TableField(value = "awards")
    private String awards;

    @TableField(value = "skills")
    private String skills;

    @TableField(value = "self_evaluation")
    private String selfEvaluation;

    @TableField(value = "position_interest")
    private String positionInterest;

    @TableField(value = "user_id")
    private String userId; // 大学生用户ID

    @TableField(value = "create_by")
    private String createBy;

    @TableField(value = "create_time")
    private LocalDateTime createTime;

    @TableField(value = "update_by")
    private String updateBy;

    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    @TableField(value = "del_flag")
    private String delFlag; // 逻辑删除状态（0未删除 1已删除），默认为0

}
