package com.indurodda.finance.spring_ai_spend_analyser.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class OpenRouterWebClientConfig {

    @PostConstruct
    public void checkKey() {
        System.out.println("OPENROUTER_API_KEY = " + System.getenv("OPENROUTER_API_KEY"));
    }


    @Bean
    public WebClient openRouterWebClient(@Value ("${openrouter.base-url}") String baseUrl,
                                         @Value ("${openrouter.api-key}") String apiKey,
                                         @Value ("${openrouter.referer}") String referer,
                                         @Value ("${openrouter.app-name}") String appName
    ){
        return WebClient.builder().baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader("HTTP-Referer", referer)
                .defaultHeader("X-Title", appName)
                .build();
    }

}
