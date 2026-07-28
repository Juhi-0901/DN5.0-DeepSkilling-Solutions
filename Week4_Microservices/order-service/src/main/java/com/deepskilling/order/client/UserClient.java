package com.deepskilling.order.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class UserClient {
    private final WebClient webClient;
    public UserClient(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://user-service").build();
    }
    @SuppressWarnings("unchecked")
    public Map<String, Object> getUser(Long id) {
        return webClient.get().uri("/users/{id}", id).retrieve().bodyToMono(Map.class).block();
    }
}
