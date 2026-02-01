# AI-Powered Spend Analyser

This project is a Spring Boot–based backend application that analyses user expenses written in natural language, classifies them using an LLM, applies rule-based business logic to determine whether the expense is essential or non-essential, and persists the results to Google Sheets.

## Key Features

- Natural language expense input (e.g. "300 on coffee")
- AI-powered extraction and categorization using OpenRouter LLMs
- Rule-based determination of essential vs non-essential expenses
- Secure backend integration with Google Sheets using service accounts
- REST API with POST-based endpoints

## Architecture & Flow

1. User submits an expense description via UI
2. Backend constructs a strict, rule-driven prompt
3. Expense is analysed using OpenRouter LLM via Spring WebClient
4. AI returns structured JSON (sanitized and validated)
5. Business rules are applied for expense classification
6. Structured results are appended to Google Sheets
7. Response is returned to the client

## Tech Stack

- Java 17
- Spring Boot (Spring MVC)
- Spring WebClient
- OpenRouter (LLM provider)
- Google Sheets API
- Google Cloud Service Accounts
- Jackson (JSON parsing)
- HTML + JavaScript (basic UI)

## AI Logic 

The AI model is instructed to return only strict JSON without markdown or explanations.
Business rules are explicitly provided in the prompt to avoid hallucination.

## Future Improvements

- Add configurable category-wise thresholds
- Introduce local LLM support (Ollama / LM Studio)
- Async Google Sheets persistence
- Monthly spend summaries and insights
- Replace Google Sheets with a database backend


