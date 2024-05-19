package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ResumeFavoriteDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String resumeFavoritesId;

    private String resumeId;
    private String name;
    private String sex;
    private String photo;
    private String school;
    private String major;

    private String userId;
    private LocalDateTime collectTime;
}
