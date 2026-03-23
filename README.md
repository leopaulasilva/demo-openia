# 🤖 Demo AI Chat — Spring Boot + OpenAI + Redis + Reactive

Aplicação backend construída com **Spring Boot WebFlux**, integrada com **OpenAI**, utilizando **Redis como memória de conversa**, suporte a **streaming de resposta** e arquitetura preparada para evolução para produção.

---

# 📌 Objetivo da aplicação

Esta aplicação expõe endpoints de chat que permitem:

* Enviar perguntas para um LLM (OpenAI)
* Manter histórico de conversa por sessão
* Persistir mensagens no Redis
* Suportar resposta síncrona
* Suportar streaming reativo (Server Sent Events)
* Possuir testes unitários
* Estrutura preparada para microserviços

---

# 🧠 Arquitetura

```
Controller
   ↓
ChatService
   ↓
OpenAIGateway
   ↓
OpenAI API
```

E memória:

```
ChatService
   ↓
ChatMemoryService
   ↓
Redis
```

---

# ⚙️ Tecnologias usadas

* Java 17+
* Spring Boot 3
* Spring WebFlux
* Reactor (Mono / Flux)
* Redis Reactive
* OpenAI Java SDK
* Gradle
* JUnit + Mockito

---

# 📂 Estrutura de pacotes

```
controller
service
gateway
config
memory
test
```

---

# 🔐 Configuração da OpenAI

A aplicação utiliza **variável de ambiente** para segurança.

## Criar variável no Windows (PowerShell)

```
$env:OPENAI_API_KEY="sk-xxxx"
```

Ou permanente:

```
setx OPENAI_API_KEY "sk-xxxx"
```

---

# 📄 application.yml

```
openai:
  api-key: ${OPENAI_API_KEY}

spring:
  data:
    redis:
      host: localhost
      port: 6379
```

---

# ⚙️ Configuração do Client OpenAI

```
@Bean
public OpenAIClient openAIClient(@Value("${openai.api-key}") String key) {

    return OpenAIOkHttpClient.builder()
            .apiKey(key)
            .build();
}
```

---

# 🧠 Memória de Conversa

Cada sessão possui chave:

```
chat:{sessionId}
```

No Redis.

Exemplo:

```
chat:123
```

Conteúdo:

```
user: oi
ai: resposta
user: nova pergunta
```

---

# 🚀 Como subir Redis

## Docker

```
docker run -p 6379:6379 redis
```

---

# ▶️ Como rodar o projeto

## Build

```
./gradlew clean build
```

## Rodar

```
./gradlew bootRun
```

Logs esperados:

```
Netty started on port 8080
Started DemoApplication
```

---

# 🧪 Como rodar testes

```
./gradlew test
```

---

# 📡 Endpoint síncrono

## POST

```
/chat
```

Body:

```
{
  "sessionId": "1",
  "message": "oi"
}
```

Resposta:

```
resposta IA
```

---

# ⚡ Endpoint streaming

```
/chat/stream
```

Retorna:

```
text/event-stream
```

Chunks da resposta sendo enviados progressivamente.

---

# 🔄 Fluxo de processamento

1. Busca histórico no Redis
2. Monta prompt
3. Chama OpenAI
4. Persiste pergunta
5. Persiste resposta
6. Retorna resposta

---

# 🧪 Estratégia de Testes

Mocks são utilizados para:

* OpenAIClient
* Redis
* Gateway

Testes validam:

* retorno da IA
* persistência de memória
* fluxo reativo

---

# 🧠 Evoluções futuras possíveis

* Cache de embeddings
* RAG (vector database)
* autenticação JWT
* rate limit
* observabilidade
* retry resiliente
* circuit breaker
* docker-compose completo
* deploy Kubernetes

---

# ⭐ Execução local completa

```
docker run -p 6379:6379 redis
$env:OPENAI_API_KEY="sk-xxxx"
./gradlew bootRun
```

---

# 👨‍💻 Autor

Projeto de estudo arquitetural focado em:

* integração LLM
* reactive systems
* microservices readiness
* clean architecture
