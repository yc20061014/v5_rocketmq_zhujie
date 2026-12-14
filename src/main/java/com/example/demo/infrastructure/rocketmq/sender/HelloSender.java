//package com.example.demo.infrastructure.rocketmq.sender;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.rocketmq.client.core.RocketMQClientTemplate;
//import org.springframework.stereotype.Component;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class HelloSender {
//    private final RocketMQClientTemplate rocketMQClientTemplate;
//
//    public void send() {
//        rocketMQClientTemplate.syncSendNormalMessage(
//                "demo-topic",
//                "hello rocket"
//        );
//        log.info("send message: hello rocket");
//    }
//}
