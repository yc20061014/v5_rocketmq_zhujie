//package com.example.demo.infrastructure.rocketmq.config;
//
//import org.apache.rocketmq.client.apis.ClientConfiguration;
//import org.apache.rocketmq.client.apis.ClientServiceProvider;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class RocketClientConfig {
//    @Value("${rocketmq.producer.endpoints}")
//    private String endpoint;
//    /**
//     * RocketMQ客户端服务提供者
//     */
//    @Bean
//    public ClientServiceProvider clientServiceProvider() {
//        return ClientServiceProvider.loadService();
//    }
//    /**
//     * RocketMQ连接配置
//     */
//    @Bean
//    public ClientConfiguration clientConfiguration() {
//        return ClientConfiguration.newBuilder()
//                // Proxy地址
//                .setEndpoints(endpoint)
//                .build();
//    }
//
//}
