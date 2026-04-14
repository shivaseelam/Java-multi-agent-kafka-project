package com.example.agent.core;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

  private final StringRedisTemplate redis;

  public RedisService(StringRedisTemplate redis) {
    this.redis = redis;
  }

  public boolean isProcessed(String key) {
    Boolean exists = redis.hasKey(key);
    return exists != null && exists;
  }

  public void markProcessed(String key) {
    redis.opsForValue().set(key, "done");
  }
}
