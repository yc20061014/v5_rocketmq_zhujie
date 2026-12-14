//    package com.example.demo.infrastructure.rocketmq.config;
//
//    import jakarta.annotation.PreDestroy;
//    import lombok.extern.slf4j.Slf4j;
//    import org.apache.rocketmq.client.apis.ClientConfiguration;
//    import org.apache.rocketmq.client.apis.ClientException;
//    import org.apache.rocketmq.client.apis.ClientServiceProvider;
//    import org.apache.rocketmq.client.apis.producer.Producer;
//    import org.springframework.context.annotation.Bean;
//    import org.springframework.context.annotation.Configuration;
//
//    @Slf4j
//    @Configuration
//    public class RocketMQProducerConfig {
//        private Producer producer;
//        @Bean
//        public Producer producer(
//                ClientServiceProvider provider,
//                ClientConfiguration configuration
//        ) throws ClientException {
//            this.producer = provider.newProducerBuilder()
//                    // 连接Proxy
//                    .setClientConfiguration(configuration)
//                    // 不绑定Topic
//                    // 发送时指定
//                    .build();
//            return this.producer;
//        }
//
//        @PreDestroy
//        public void destroy() {
//            if (producer != null) {
//                try {
//                    producer.close();
//                    log.info("RocketMQ Producer 已关闭");
//                } catch (Exception e) {
//                    log.error("关闭 RocketMQ Producer 失败", e);
//                }
//            }
//        }
//    }