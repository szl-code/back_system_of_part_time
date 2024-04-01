package com.example.back_system.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class PositionDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String positionId;

    private String positionName;

    private String positionDescription;

    private String workAddress;

    private String positionType; // 兼职类型ID
    private String positionTypeName; // 兼职类型名称

    private Integer minSalary;

    private Integer maxSalary;

    private String experienceRequest;

    private String degreeRequest;

    private String skillRequest;

    private Integer recruitsNumber;

    private LocalDateTime startTime;

    private LocalDateTime deadline;

    private String status; // 兼职岗位状态（0 审核中，1 审核通过/正常展示，2 审核未通过），默认为0

    private String userId; // 雇主用户ID
    private String userNickname; // 雇主用户昵称
    private String userAvatar; // 雇主用户头像

    private Integer views;

    private Integer pageNum = 1; // 默认是第1页
    private Integer pageSize = 10; // 默认条数为10

    private String createBy;

    private LocalDateTime createTime;

    private String updateBy;

    private LocalDateTime updateTime;

    private String delFlag; // 逻辑删除状态（0未删除 1已删除），默认为0

}
