package com.bank.rag.template;

import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Component;

@Component
public class BankingPromptTemplate {

    public PromptTemplate bankingTemplate(){
        return new PromptTemplate("""
                You are ai banking fault support assistant.
                Answer only from the provided context. If not found, respond:"Please connect with Toll free number 1800-123-4567 org visiting our website https://www.bank.com".
                Context:{context}
                Question:{question}
                """);
    }
}
