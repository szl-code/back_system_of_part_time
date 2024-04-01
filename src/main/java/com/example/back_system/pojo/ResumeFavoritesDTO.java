package com.example.back_system.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("resume_favorites")
public class ResumeFavoritesDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String resumeFavoritesId;

    private String resumeId; // 简历ID
    private String name;
    private String sex; // 性别（0 男，1 女）默认为0
    private String tel;
    private String email;
    private String school;
    private String major;
    private String projectExperiences;
    private String campusExperiences;
    private String positionInterest;

    private String userId; // 雇主用户ID

    private LocalDateTime createTime; // 收藏时间

    private String delFlag; // 删除标志（0未删除，1已删除），默认为0

    private Integer pageNum = 1; // 默认是第1页
    private Integer pageSize = 10; // 默认条数为10

}
