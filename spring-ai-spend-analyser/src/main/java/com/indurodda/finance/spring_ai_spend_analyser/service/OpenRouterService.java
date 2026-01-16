package com.indurodda.finance.spring_ai_spend_analyser.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class OpenRouterService {
    private final WebClient openRouterWebClient;

    @Value("${openrouter.model}")
    private String model;

    public OpenRouterService(WebClient openRouterWebClient) {
        this.openRouterWebClient = openRouterWebClient;
    }

    public String chat(String prompt){
        Map<String,Object> textBody = Map.of("model", model,
        "messages", List.of(Map.of("role","user","content",prompt)));
    
        Map response = openRouterWebClient.post().uri("/chat/completions")
                .bodyValue(textBody).retrieve().bodyToMono(Map.class)
                .block();
        List choices = (List) response.get("choices");
        Map firstChoice = (Map) choices.get(0);
        Map message = (Map) firstChoice.get("message");

        return (String) message.get("content");
    }
}
