package com.example.demo.common.result;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Result<T> {
    private int code;
    private String message;
    private T data;

    // 成功（用ResultCode.SUCCESS，无自定义数据）
    public static <T> Result<T> success() {
        return new Result<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), null);
    }
    // 成功（用ResultCode.SUCCESS，有自定义数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), data);
    }
    // 成功（用ResultCode.SUCCESS的状态码，有自定义消息，有自定义数据）
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(), message, data);
    }
    // 失败（无数据）(为什么用传进来的ResultCode,因为失败有许多状态码和消息)
    public static <T> Result<T> error(ResultCode code) {
        return new Result<>(code.getCode(), code.getMessage(), null);
    }
    // 失败（用ResultCode的数据且有指定数据）
    public static <T> Result<T> error(ResultCode code, T data) {
        return new Result<>(code.getCode(), code.getMessage(), data);
    }
    // 失败（用ResultCode指定的状态值且有自定义消息）
    public static <T> Result<T> error(ResultCode code, String message) {
        return new Result<>(code.getCode(), message, null);
    }
    // 失败（有数据，自定义消息）
    public static <T> Result<T> error(int code, String message) {
        return new Result<>(code, message, null);
    }
}
