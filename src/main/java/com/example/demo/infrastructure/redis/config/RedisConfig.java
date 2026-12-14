package com.example.demo.infrastructure.redis.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        // 这里传进去的泛型参数，是键的类型，值的类型
        // 设置连接工厂
        template.setConnectionFactory(factory);
        // 自定义序列化器，支持 JavaTime 类型
        ObjectMapper mapper = new ObjectMapper();
        // 注册 JavaTime 模块，支持序列化 JavaTime 类型
        mapper.registerModule(new JavaTimeModule());
        // 禁用将日期写入时间戳，保持日期格式，时间戳就是从1970年1月1日开始的毫秒数
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        // 创建 键和值的序列化器，支持 JSON 序列化和反序列化 “Object” 类型的对象
        // 这里可以进行优化，可以将时间的格式规定一下
        Jackson2JsonRedisSerializer<Object> valueSerializer = new Jackson2JsonRedisSerializer<>(mapper, Object.class);
        StringRedisSerializer keySerializer = new StringRedisSerializer();
        // 设置键和哈希键的序列化器为字符串序列化器
        template.setKeySerializer(keySerializer);
        template.setHashKeySerializer(keySerializer);
        template.setValueSerializer(valueSerializer);
        template.setHashValueSerializer(valueSerializer);

        template.afterPropertiesSet();
        return template;
    }
}
