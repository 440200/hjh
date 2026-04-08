package org.example.config;

import cn.hutool.core.lang.Snowflake;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 推荐模块配置类
 */
@Configuration
@EnableAsync
@EnableScheduling
public class RecommendationConfig {

    @Bean
    public Snowflake snowflake() {
        return new Snowflake(1L, 1L);
    }
}