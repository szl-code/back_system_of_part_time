package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class ResumePositionReceivedDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String positionId;

    private String resumeId;
    private String name;
    private String sex;
    private String photo;
    private String school;
    private String major;

    private String userId;
    private String status;
    private String deliverTime;
}
