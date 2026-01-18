package com.indurodda.finance.spring_ai_spend_analyser.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseAnalysisResponse {
    private int amt;
    private String category;
    private boolean essential;
    private String desc;
}
