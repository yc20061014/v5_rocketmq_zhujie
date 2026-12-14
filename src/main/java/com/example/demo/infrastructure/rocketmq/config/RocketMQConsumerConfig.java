//package com.example.demo.infrastructure.rocketmq.config;
//
//
//import com.example.demo.infrastructure.rocketmq.consumer.RocketMQConsumer;
//import jakarta.annotation.PreDestroy;
//import org.apache.rocketmq.client.apis.ClientConfiguration;
//import org.apache.rocketmq.client.apis.ClientException;
//import org.apache.rocketmq.client.apis.ClientServiceProvider;
//import org.apache.rocketmq.client.apis.consumer.FilterExpression;
//import org.apache.rocketmq.client.apis.consumer.PushConsumer;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.io.IOException;
//import java.util.Map;
//
//@Configuration
//public class RocketMQConsumerConfig {
//
//    @Value("${rocketmq.consumer.group}")
//    private String group;
//
//    // 保存消费者实例
//    private PushConsumer consumer;
//
//    @Bean
//    public PushConsumer consumer(
//            ClientServiceProvider provider,
//            ClientConfiguration configuration,
//            RocketMQConsumer rocketMQConsumer
//    ) throws ClientException {
//
//        this.consumer =
//                provider.newPushConsumerBuilder()
//
//                        // 连接 RocketMQ Proxy
//                        .setClientConfiguration(configuration)
//
//                        // 消费者组
//                        .setConsumerGroup(group)
//
//                        // 订阅 Topic
//                        .setSubscriptionExpressions(
//                                Map.of(
//                                        "hello",
//                                        new FilterExpression("world"),
//
//                                        "orderly",
//                                        new FilterExpression("order"),
//
//                                        "delay",
//                                        new FilterExpression("delay")
//                                )
//                        )
//
//                        // 收到消息后，交给 RocketMQConsumer 处理
//                        .setMessageListener(
//                                rocketMQConsumer::consume
//                        )
//
//                        .build();
//
//        return this.consumer;
//    }
//
//    // Spring Boot 关闭时关闭 RocketMQ Consumer
//    @PreDestroy
//    public void destroy() throws IOException {
//
//        if (consumer != null) {
//            consumer.close();
//
//            System.out.println(
//                    "RocketMQ Consumer 已关闭"
//            );
//        }
//    }
//}