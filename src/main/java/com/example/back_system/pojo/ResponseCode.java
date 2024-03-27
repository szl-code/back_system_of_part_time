package com.example.back_system.pojo;

/**
 * 响应状态码及对应信息
 */
public enum ResponseCode {
    SUCCESS(200, "请求成功"),
    FAILURE(300, "请求失败");

    private final Integer code;
    private final String message;

    ResponseCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    public Integer code() {
        return this.code;
    }
    public String message() {
        return this.message;
    }

}
