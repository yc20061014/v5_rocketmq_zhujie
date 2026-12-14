package com.example.demo.common.exception_handler.hander;

import com.example.demo.common.result.Result;
import com.example.demo.common.result.ResultCode;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandler {
    @ExceptionHandler(value = Exception.class)
    public Result<?> handleException(Exception e) {
        return Result.error(ResultCode.GENDER_ERROR, e.getMessage());
    }
}
