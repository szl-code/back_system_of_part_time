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
@TableName("employer_info")
public class EmployerInfoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "employer_info_id", type = IdType.ASSIGN_UUID)
    private String employerInfoId;

    @TableField(value = "name")
    private String name;

    @TableField(value = "tel")
    private String tel;

    @TableField(value = "address")
    private String address;

    @TableField(value = "employer_type")
    private String employerType;

    @TableField(value = "employee_number")
    private Integer employeeNumber;

    @TableField(value = "founded")
    private LocalDate founded;

    @TableField(value = "main_business")
    private String mainBusiness;

    @TableField(value = "brief_introduction")
    private String briefIntroduction;

    @TableField(value = "employer_certificates")
    private String employerCertificates;

    @TableField(value = "status")
    private String status; // 雇主信息状态（0 认证中，1 已认证，2 认证失败），默认为0

    @TableField(value = "score")
    private Double score;

    @TableField(value = "comment_number")
    private Integer commentNumber;

    @TableField(value = "user_id")
    private String userId; // 雇主用户ID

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
