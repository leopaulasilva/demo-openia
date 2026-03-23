package com.example.demo;

import com.example.demo.service.ChatMemoryService;
import com.example.demo.service.ChatService;
import com.example.demo.service.LLMGateway;
import com.example.demo.service.OpenAIGateway;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

class ChatServiceTest {

    @Test
    void deveProcessarPergunta() {

        ChatMemoryService memory = Mockito.mock(ChatMemoryService.class);
        LLMGateway gateway = Mockito.mock(LLMGateway.class);

        Mockito.when(memory.history("1"))
                .thenReturn(Mono.just(List.of("user:oi")));

        Mockito.when(memory.add(Mockito.any(), Mockito.any(), Mockito.any()))
                .thenReturn(Mono.empty());

        Mockito.when(gateway.ask(Mockito.any()))
                .thenReturn("resposta IA");

        ChatService service = new ChatService(memory, gateway);

        StepVerifier.create(service.perguntar("1","nova pergunta"))
                .expectNext("resposta IA")
                .verifyComplete();
    }
}
