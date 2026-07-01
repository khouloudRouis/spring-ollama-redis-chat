package com.khouloud.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
public class Config {

    @Bean
    RedisTemplate<String, Object> redisTemplate(
            RedisConnectionFactory factory) {

        RedisTemplate<String, Object> template = new RedisTemplate<>();

        template.setConnectionFactory(factory);

        return template;
    }
    
    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }
    
    @Bean
     ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}