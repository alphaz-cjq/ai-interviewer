package com.cjq.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Redisson 配置类，用于配置 RedissonClient
@Configuration
public class RedissonConfig {
    // Redis 主机地址
    @Value("${spring.data.redis.host}")
    private String host;

    // Redis 端口号
    @Value("${spring.data.redis.port}")
    private  int port;

    // 配置 RedissonClient
    @Bean(destroyMethod = "shutdown")
    public  RedissonClient redissonClient() {
        Config config = new Config();
        config.useSingleServer().setAddress("redis://" + host + ":" + port);
        return Redisson.create(config);
    }
}
