package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class PositionUserSendDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;

    private String positionId;
    private String positionName;
    private String employerName;
    private String workAddress;
    private Integer minSalary;
    private Integer maxSalary;
    private String payrollPeriod;
    private String experienceRequest;
    private String degreeRequest;
    private Integer recruitsNumber;
    private String delFlag;

    private String resumeId;
    private String userId;
    private String status;
    private String deliverTime;
}
