package com.example.back_system.pojo;

import lombok.Getter;
import lombok.Setter;

/**
 * 统一返回类
 */
@Setter
@Getter
public class ApiResponse<T> {
    // 状态码
    private Integer code;

    // 提示信息，前端可以获取该字段进行提示
    private String message;

    // 返回给前端的结果数据
    private T data;

    public ApiResponse() {

    }

    public ApiResponse(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public ApiResponse(Integer code, T data) {
        this.code = code;
        this.data = data;
    }

    public ApiResponse(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

}