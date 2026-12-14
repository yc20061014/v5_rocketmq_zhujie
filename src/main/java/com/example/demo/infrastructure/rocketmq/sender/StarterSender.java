package com.example.demo.infrastructure.rocketmq.sender;

import lombok.RequiredArgsConstructor;
import org.apache.rocketmq.client.apis.producer.SendReceipt;
import org.apache.rocketmq.client.core.RocketMQClientTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
@RequiredArgsConstructor
public class StarterSender {

    private final RocketMQClientTemplate rocketMQClientTemplate;

    // 发布同步普通消息
    public String sendNormal(String msg) {
        SendReceipt receipt =
                rocketMQClientTemplate.syncSendNormalMessage("hello:tag", msg);
        return receipt.getMessageId().toString();
    }
    // 发布异步普通消息
    public void sendAsync(String msg) {
        rocketMQClientTemplate.asyncSendNormalMessage("hello:tag", msg, new CompletableFuture<>());
    }
    // 发布同步有序消息
    public void sendOrderlyMessage(String msg) {

    }
}