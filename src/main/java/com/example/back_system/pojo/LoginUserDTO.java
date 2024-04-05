package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户数据传输类
 */
@Data
public class LoginUserDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String tel;

    private String password;

    private LocalDateTime createTime;

}
