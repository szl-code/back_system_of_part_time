package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class EmployerFilterDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String context;
    private String employerType;
    private String region;

    private Integer pageNum=1;
    private Integer pageSize=10;
}
