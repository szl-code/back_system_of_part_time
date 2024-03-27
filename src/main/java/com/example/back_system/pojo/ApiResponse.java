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


//    // 成功 不返回数据直接返回成功信息
//    public static <T> ApiResponse<T> success() {
//        return new ApiResponse<T>(200, "Success");
//    }
//
//    // 成功 并且加上返回数据
//    public static <T> ApiResponse<T> success(T data) {
//        return new ApiResponse<>(200, "Success", data);
//    }
//
//    // 成功 自定义成功返回状态加上数据
//    public static <T> ApiResponse<T> success(Integer code, T data) {
//        return new ApiResponse<>(code, "Success", data);
//    }
//
//    // 单返回失败的状态码
//    public static <T> ApiResponse<T> error(int code) {
//        return new ApiResponse<>(code, "Failure", null);
//    }
//
//    // 返回失败的状态码及数据
//    public static <T> ApiResponse<T> error(Integer code, T data) {
//        return new ApiResponse<>(code, "Failure", data);
//    }

}