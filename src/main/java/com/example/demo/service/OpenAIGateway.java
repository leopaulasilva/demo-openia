package com.example.demo.service;

import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;


@Component
@RequiredArgsConstructor
public class OpenAIGateway  implements LLMGateway{

    private final OpenAIClient client;

    public String ask(String input) {

        ChatCompletion completion =
                client.chat().completions().create(
                        ChatCompletionCreateParams.builder()
                                .model("gpt-4.1-mini")
                                .addUserMessage(input)
                                .build()
                );

        return completion
                .choices()
                .get(0)
                .message()
                .content()
                .orElse("");

    }


    public Flux<String> stream(String input) {

        return Flux.defer(() -> {

            String resposta = ask(input);

            return Flux.fromArray(resposta.split(" "));
        });
    }
}

