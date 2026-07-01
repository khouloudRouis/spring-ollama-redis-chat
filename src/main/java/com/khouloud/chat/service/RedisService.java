package com.khouloud.chat.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

	@Value("${chat.history.max-size:40}")
    private int maxHistorySize;

	private final RedisTemplate<String, String> redis;
	public RedisService(RedisTemplate<String, String> redis) {
	    this.redis = redis;
	}

	protected List<String> history(String key) {
		return redis.opsForList().range(key, 0, -1);
	}

	protected void push(String key, String value) {
		redis.opsForList().rightPush(key, value);
		// keep only the last maxHistorySize entries, delete the rest
		redis.opsForList().trim(key, -maxHistorySize, -1);
	}
}
