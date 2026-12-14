package com.example.demo.controller;



import com.example.demo.common.result.Result;
import com.example.demo.infrastructure.es.document.ProductDocument;
import com.example.demo.infrastructure.es.service.ProductEsCRUD;
import com.example.demo.infrastructure.rocketmq.sender.StarterSender;
import com.example.demo.mapper.UserMapper;
import com.example.demo.pojo.dto.UserDTO;
import com.example.demo.pojo.en_um.GenderDefault;
import com.example.demo.pojo.entity.User;
import com.example.demo.pojo.vo.UserVO;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class TextController {
    private final ObjectMapper objectMapper;
    private final UserMapper userMapper;
    private final ProductEsCRUD productEsCRUD;
//    private final HelloSender helloSender;
    private final StarterSender starterSender;

    @GetMapping("/test")
    public Result<UserVO> test(@RequestBody UserDTO userDTO) {
        User user = new User();
        user.setUsername(userDTO.getName());
        user.setGender(GenderDefault.sex(Integer.valueOf(userDTO.getGender())));
        userMapper.insert(user);
        UserVO userVO = UserVO.builder()
                .username(user.getUsername())
                .gender(user.getGender())
                .build();

        return Result.success(userVO);
    }
    @GetMapping("/SearchById")
    public Result<ProductDocument> SearchById(@RequestParam String id) throws IOException {
        ProductDocument productDocument = productEsCRUD.SearchById(id);
        return Result.success(productDocument);
    }
    @GetMapping("/Searchkeyword")
    public Result<List<ProductDocument>> SearchKeyword(@RequestParam String name) throws IOException {
        List<ProductDocument> productDocument = productEsCRUD.Searchkeyword(name);
        return Result.success(productDocument);
    }
    @GetMapping("/syncsend")
    public Result<String> send() {
        String messageId =  starterSender.sendNormal("hello world");
        return Result.success(messageId);
    }
    @GetMapping("/asyncsend")
    public Result<Void> send1() {
        starterSender.sendAsync("hello world");
        return Result.success(null);
    }

    @GetMapping("/time")
    public Result<String> time() {
        String name = "Hello 小姐!";
        byte[] bytes = name.getBytes(StandardCharsets.UTF_8);
        log.info("name的字节数为{}",bytes.length);
        log.info("name的字节数为{}", Arrays.toString(bytes));

        String msg = new String(bytes, StandardCharsets.UTF_8);
        return Result.success(msg);
    }
}
