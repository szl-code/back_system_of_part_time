package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class PositionFavoritesDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String positionFavoritesId;

    private String positionId;
    private String positionName;
    private String workAddress;
    private Integer minSalary;
    private Integer maxSalary;
    private String payrollPeriod;
    private String experienceRequest;
    private String degreeRequest;
    private Integer recruitsNumber;


    private String userId; // 学生用户ID
    private String userNickname; // 学生用户昵称
    private String userAvatar; // 学生用户头像

    private LocalDateTime createTime;

    private String delFlag;


    private Integer pageNum = 1; // 默认是第1页
    private Integer pageSize = 10; // 默认条数为10


}
