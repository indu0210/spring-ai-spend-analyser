package com.indurodda.finance.spring_ai_spend_analyser.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.indurodda.finance.spring_ai_spend_analyser.dto.ExpenseAnalysisResponse;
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
    public ExpenseAnalysisResponse analyzeExpense(String userInput) throws JsonProcessingException {
        String prompt = buildPrompt(userInput);
        String aiResp = cleanAiResponse(chat(prompt));

        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(aiResp, ExpenseAnalysisResponse.class);
    }

    private String buildPrompt(String userInput) {
     String instructionsToModel = "You are a personal finance assistant." +
             "Extract structured data from the expense text." +
             "Apply the following rules strictly:" +
             "Rules:" +
             "- Category: Food, Transport, Shopping, Entertainment, Other" +
             "- Food expenses are ESSENTIAL only if amount ≤ 300 INR" +
             "- Food expenses above 300 INR per meal are NON-ESSENTIAL" +
             "Return ONLY raw JSON." +
             "DO NOT include markdown." +
             "DO NOT include backticks." +
             "DO NOT include explanations or text." +
             "" +
             "The response MUST start with '{' and end with '}'." +
             "" +
             "Schema:" +
             "{" +
             "  \"amt\": number," +
             "  \"category\": string," +
             "  \"essential\": boolean," +
             "  \"desc\": string" +
             "}" +
             "Expense text: ";
        return instructionsToModel+userInput;
    }
    private String cleanAiResponse(String response) {
        return response
                .replaceAll("```json", "")
                .replaceAll("```", "")
                .trim();
    }

}
