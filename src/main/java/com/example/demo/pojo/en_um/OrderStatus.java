package com.example.demo.pojo.en_um;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderStatus {

    PENDING(0,"待支付"),
    PAID(1,"已支付"),
    CANCELLED(2,"已取消");

    @JsonValue
    private final int code;
    @EnumValue
    private final String desc;
}
