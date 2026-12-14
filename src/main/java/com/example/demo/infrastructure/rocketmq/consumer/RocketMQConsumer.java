//package com.example.demo.infrastructure.rocketmq.consumer;
//
//import lombok.extern.slf4j.Slf4j;
//import org.apache.rocketmq.client.apis.consumer.ConsumeResult;
//import org.apache.rocketmq.client.apis.message.MessageView;
//import org.springframework.stereotype.Component;
//
//import java.nio.ByteBuffer;
//import java.nio.charset.StandardCharsets;
//
//@Slf4j
//@Component
//public class RocketMQConsumer {
//
//    /**
//     * RocketMQ 收到消息后，会调用这个方法
//     */
//    public ConsumeResult consume(MessageView messageView) {
//        // 获取消息体 获取序列数
//        ByteBuffer buffer = messageView.getBody();
//        // 创建空的 byte 数组
//        byte[] bytes = new byte[buffer.remaining()];
//        // ByteBuffer -> byte[] 将序列数放到bytes数组中，三个三个为一个字节
//        buffer.get(bytes);
//        // byte[] -> String 将他们转换为字符串，转换格式为UTF-8
//        String msg = new String(
//                bytes,
//                StandardCharsets.UTF_8
//        );
//        // 获取消息主题
//        String topic = messageView.getTopic();
//        log.info("消息主题：{}", topic);
//
//        System.out.println(
//                "线程：" + Thread.currentThread().getName()
//                        + " | 消息：" + msg
//        );
//        // 告诉 RocketMQ：消费成功
//        return ConsumeResult.SUCCESS;
//    }
//}
