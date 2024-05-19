package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class EmployerFavoriteDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String employerFavoritesId;

    private String employerInfoId;
    private String name;
    private String address;
    private String employerType;
    private Integer employeeNumber;
    private Double score;
    private Integer commentNumber;
    private String delFlag;

    private String userId;
    private LocalDateTime collectTime;
}
