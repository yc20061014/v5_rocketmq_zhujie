package com.example.demo.infrastructure.caffeine.config;


import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;


@Configuration
public class CaffeineCacheConfig {

    @Bean
    public CacheManager caffeineCacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        cacheManager.setCaffeine(Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofSeconds(60))
                // 内部 ConcurrentHashMap 初始化容量
                .initialCapacity(100)
                // 三个区域里面kv值的个数，window , probation , protected
                .maximumSize(1000)
                // 开启统计功能
                .recordStats());
        // 预先定义缓存名称
        cacheManager.setCacheNames(List.of("product"));
        return cacheManager;
    }

}
