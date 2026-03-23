package com.example.demo.controller;

import com.example.demo.service.ChatMemoryService;
import com.example.demo.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService service;

    @GetMapping
    public Mono<String> perguntar(
            @RequestParam String session,
            @RequestParam String msg
    ) {
        return service.perguntar(session,msg);
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(
            @RequestParam String session,
            @RequestParam String msg
    ) {
        return service.stream(session,msg);
    }
}