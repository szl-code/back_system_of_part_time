package com.example.back_system.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BaseEntity {

    private String createBy;

    private LocalDateTime createTime;

    private String updateBy;

    private LocalDateTime updateTime;

    private String delFlag = "0"; // 逻辑删除状态（0未删除 1已删除），默认为0
}
