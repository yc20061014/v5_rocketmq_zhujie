package com.example.demo.infrastructure.rocketmq.consumer;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.annotation.RocketMQMessageListener;
import org.apache.rocketmq.client.apis.consumer.ConsumeResult;
import org.apache.rocketmq.client.apis.message.MessageView;
import org.apache.rocketmq.client.core.RocketMQListener;
import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
@RocketMQMessageListener(
        topic = "hello",
        consumerGroup = "starter-group",  // 不填会启动失败，必填
        tag = "tag"                         // 不写 tag 时 starter 不会设置订阅，消费者收不到任何消息
)
public class HelloListener implements RocketMQListener {

    @Override
    public ConsumeResult consume(MessageView messageView) {
        // 这里返回的其实是一大堆字节
        ByteBuffer buffer = messageView.getBody();
        // 将字节每三个为一组按照utf-8编码转换为字符串
        byte[] bytes = new byte[buffer.remaining()];
        buffer.get(bytes);
        String msg = new String(bytes, StandardCharsets.UTF_8);

        log.info("线程 {} | 收到 {} | tag={}", Thread.currentThread().getName(), msg,
                messageView.getTag().orElse("<空>"));
        System.out.println(messageView.getMessageId());
        return ConsumeResult.SUCCESS;   // 返回 FAILURE 会走重试
    }
}