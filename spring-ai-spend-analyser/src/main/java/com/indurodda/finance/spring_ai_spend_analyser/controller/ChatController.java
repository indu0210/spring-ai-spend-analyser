package com.indurodda.finance.spring_ai_spend_analyser.controller;

import com.indurodda.finance.spring_ai_spend_analyser.service.OpenRouterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {
    private final OpenRouterService openRouterService;

    public ChatController(OpenRouterService openRouterService) {
        this.openRouterService = openRouterService;
    }

    @GetMapping
    public String chat(){
        return openRouterService
                .chat("Summarize this expense and classify the category: Paid 1200 INR electricity bill via Google Pay");
    }
}
