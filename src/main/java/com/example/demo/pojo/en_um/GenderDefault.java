package com.example.demo.pojo.en_um;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.example.demo.common.exception_handler.exception.CheckException;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum GenderDefault {

    WOMAN(0,"女"),
    MAN(1,"男"),
    HIDE(2,"未知");

    @EnumValue
    private final int code;
    @JsonValue
    private final String desc;

    // 判断男女
    public static GenderDefault sex(Integer code) {
        return switch (code) {
            case 0 -> WOMAN;
            case 1 -> MAN;
            case 2 -> HIDE;
            default -> throw new CheckException("性别错误");
        };
    }

}
