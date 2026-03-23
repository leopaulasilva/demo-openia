package com.example.demo.service;

import reactor.core.publisher.Flux;

public interface LLMGateway {
    String ask(String input);
    Flux<String> stream(String input);

}