package com.example.back_system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("position")
public class PositionEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "position_id", type = IdType.ASSIGN_UUID)
    private String positionId;

    @TableField(value = "position_name")
    private String positionName;

    @TableField(value = "position_description")
    private String positionDescription;

    @TableField(value = "work_address")
    private String workAddress;

    @TableField(value = "longitude")
    private Double longitude; // 经度

    @TableField(value = "latitude")
    private Double latitude; // 纬度

    @TableField(value = "position_type")
    private String positionType;

    @TableField(value = "min_salary")
    private Integer minSalary;

    @TableField(value = "max_salary")
    private Integer maxSalary;

    @TableField(value = "payroll_period")
    private String payrollPeriod;

    @TableField(value = "experience_request")
    private String experienceRequest;

    @TableField(value = "degree_request")
    private String degreeRequest;

    @TableField(value = "skill_request")
    private String skillRequest;

    @TableField(value = "recruits_number")
    private Integer recruitsNumber;

    @TableField(value = "start_time")
    private LocalDateTime startTime;

    @TableField(value = "deadline")
    private LocalDateTime deadline;

    @TableField(value = "status")
    private String status; // 兼职岗位状态（0 审核中，1 审核通过/正常展示，2 审核未通过），默认为0

    @TableField(value = "user_id")
    private String userId; // 雇主用户ID

    @TableField(value = "views")
    private Integer views;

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
