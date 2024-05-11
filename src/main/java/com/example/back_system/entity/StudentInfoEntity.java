package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("student_info")
public class StudentInfoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "student_info_id", type = IdType.ASSIGN_UUID)
    private String studentInfoId;

    @TableField(value = "school")
    private String school;

    @TableField(value = "major")
    private String major;

    @TableField(value = "stu_no")
    private String stuNo;

    @TableField(value = "name")
    private String name;

    @TableField(value = "sex")
    private String sex; // 性别（0 男，1 女）默认为0

    @TableField(value = "admission_year")
    private LocalDate admissionYear;

    @TableField(value = "academic")
    private String academic;

    @TableField(value = "status")
    private String status; // 学生信息状态（0 认证中，1 已认证，2 认证失败），默认为0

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
