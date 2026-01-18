package com.indurodda.finance.spring_ai_spend_analyser.controller;

import com.indurodda.finance.spring_ai_spend_analyser.dto.ExpenseAnalysisResponse;
import com.indurodda.finance.spring_ai_spend_analyser.service.GoogleSheetsService;
import com.indurodda.finance.spring_ai_spend_analyser.service.OpenRouterService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/expenses")
public class ChatController {
    private final OpenRouterService openRouterService;

    private final GoogleSheetsService googleSheetsService;

    public ChatController(OpenRouterService openRouterService, GoogleSheetsService googleSheetsService) {
        this.openRouterService = openRouterService;
        this.googleSheetsService = googleSheetsService;
    }

//    @GetMapping
//    public String chat(){
//        return openRouterService
//                .chat("Summarize this expense and classify the category: Paid 1200 INR electricity bill via Google Pay");
//    }
    @GetMapping
    public String chat() throws Exception {
        String description = "Coffee";
        int amt = 350;

        String prompt = """
                Categorize the following expense and return only JSON:
                {
                  "category": "...",
                  "type": "Essential | Non-essential"
                }

                Expense: %s
                Amount: %d INR
                """.formatted(description, amt);
        String aiResponse = openRouterService.chat(prompt);
        System.out.println("AI RESPONSE = " + aiResponse);

        String category = "Food & Dining";
        String type = "Non-essential";

        googleSheetsService.appendRow(
                List.of(
                        LocalDate.now().toString(),
                        description,
                        amt,
                        category,
                        type
                )
        );
        return aiResponse;
    }
    @PostMapping("/analyse")
    public ExpenseAnalysisResponse analyse(@RequestBody Map<String, String> request) throws Exception {
        String userInput = request.get("text");
        ExpenseAnalysisResponse result = openRouterService.analyzeExpense(userInput);

        googleSheetsService.appendRow(List.of(
                LocalDate.now().toString(),
                result.getDesc(),
                result.getAmt(),
                result.getCategory(),
                result.isEssential() ?"Essential":"Non-Essential"
        ));
        return result;
    }

}
