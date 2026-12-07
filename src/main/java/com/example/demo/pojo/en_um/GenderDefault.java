package com.example.demo.pojo.en_um;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CommonDefault {

    WOMAN(0,"女"),
    MAN(1,"男"),
    HIDE(2,"未知");

    @EnumValue
    private final int code;
    @JsonValue
    private final String desc;
}
