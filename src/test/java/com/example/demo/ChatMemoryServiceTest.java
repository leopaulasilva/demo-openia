package com.example.demo;

import com.example.demo.service.ChatMemoryService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.redis.core.ReactiveListOperations;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

class ChatMemoryServiceTest {

    @Test
    void deveRetornarHistorico() {

        ReactiveStringRedisTemplate redis = Mockito.mock(ReactiveStringRedisTemplate.class);
        ReactiveListOperations listOps = Mockito.mock(ReactiveListOperations.class);

        Mockito.when(redis.opsForList()).thenReturn(listOps);
        Mockito.when(listOps.range(Mockito.anyString(), Mockito.anyLong(), Mockito.anyLong()))
                .thenReturn(Flux.just("user:oi", "assistant:ola"));

        ChatMemoryService service = new ChatMemoryService(redis);

        StepVerifier.create(service.history("123"))
                .expectNextMatches(list -> list.size() == 2)
                .verifyComplete();
    }
}
