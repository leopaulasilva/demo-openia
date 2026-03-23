package com.example.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatMemoryService memory;
    private final LLMGateway gateway;

    @CircuitBreaker(name = "openai")
    public Mono<String> perguntar(String sessionId, String pergunta) {

        return memory.history(sessionId)
                .defaultIfEmpty(List.of())
                .flatMap(hist -> {

                    String contexto =
                            String.join("\n", hist) +
                                    "\nuser:" + pergunta;

                    String resposta = gateway.ask(contexto);

                    return memory.add(sessionId,"user",pergunta)
                            .then(memory.add(sessionId,"assistant",resposta))
                            .thenReturn(resposta);
                });
    }

    public Flux<String> stream(String sessionId, String pergunta) {

        return gateway.stream(pergunta);
    }
}