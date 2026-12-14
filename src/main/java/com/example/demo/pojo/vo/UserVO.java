package com.example.demo.pojo.vo;

import com.example.demo.pojo.en_um.GenderDefault;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserVO {
    private int id;
    private String username;
    private GenderDefault gender;
}
