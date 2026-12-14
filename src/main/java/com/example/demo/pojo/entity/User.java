package com.example.demo.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.example.demo.pojo.en_um.GenderDefault;
import lombok.Data;

@Data
@TableName("user")
public class User {
    private Long id;
    private String username;
    private GenderDefault gender;
}
