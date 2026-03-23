package com.example.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatMemoryService {

    private final ReactiveStringRedisTemplate redis;

    public Mono<Void> add(String sessionId, String role, String msg) {

        String key = "chat:" + sessionId;

        return redis.opsForList()
                .rightPush(key, role + ":" + msg)
                .then(redis.expire(key, Duration.ofHours(2)))
                .then();
    }

    public Mono<List<String>> history(String sessionId) {

        return redis.opsForList()
                .range("chat:" + sessionId, 0, -1)
                .collectList();
    }
}
