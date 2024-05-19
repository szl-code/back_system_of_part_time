package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class PositionFavoriteDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String positionFavoritesId;

    private String positionId;
    private String positionName;
    private String employerName;
    private Integer minSalary;
    private Integer maxSalary;
    private String payrollPeriod;
    private String experienceRequest;
    private String degreeRequest;
    private Integer recruitsNumber;
    private String delFlag;

    private String userId;
    private LocalDateTime collectTime;
}
