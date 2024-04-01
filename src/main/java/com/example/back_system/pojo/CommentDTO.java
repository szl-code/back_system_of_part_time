package com.example.back_system.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 评价数据传输类
 */
@Data
public class CommentDTO  implements Serializable {
    private static final long serialVersionUID = 1L;

    private String commentId;

    private String message;

    private String studentId; // 评价的大学生用户ID
    private String studentNickname; // 评价的大学生用户昵称
    private String studentAvatar; // 评价的大学生用户头像

    private String employerId; // 被评价的雇主ID
    private String employerNickname; // 被评价的雇主用户昵称
    private String employerAvatar; // 被评价的雇主用户头像

    private Double score; // 评分

    private Integer pageNum = 1; // 默认是第1页
    private Integer pageSize = 10; // 默认条数为10

    private String createBy;

    private LocalDateTime createTime;

    private String updateBy;

    private LocalDateTime updateTime;

    private String delFlag; // 逻辑删除状态（0未删除 1已删除）
}
