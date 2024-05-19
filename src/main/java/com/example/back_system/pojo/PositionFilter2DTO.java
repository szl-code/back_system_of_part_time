package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class PositionFilter2DTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String context;
    private String positionTypeId;
    private String employerType;
    private Integer minSalary;
    private Integer maxSalary;
    private String experienceRequest;
    private String degreeRequest;
    private String timeInterval;
    private Double longitude;
    private Double latitude;

    private Integer pageNum=1;
    private Integer pageSize=10;
}
