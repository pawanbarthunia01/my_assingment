package com.bank.rag.service;

import com.bank.rag.template.BankingPromptTemplate;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BankingService {

    private final VectorStore vectorStore;
    private final CustomerBankingIngestService customerBankingIngestService;
    private final ChatModel chatClient;
    private final BankingPromptTemplate bankingPromptTemplate;

    public BankingService(VectorStore vectorStore, CustomerBankingIngestService customerBankingIngestService, ChatModel chatClient, BankingPromptTemplate bankingPromptTemplate) {
        this.vectorStore = vectorStore;
        this.customerBankingIngestService = customerBankingIngestService;
        this.chatClient = chatClient;
        this.bankingPromptTemplate = bankingPromptTemplate;
    }

    public String aiCustomerSupport(String question){
        List<Document> documents=vectorStore.similaritySearch(question);
        Prompt prompt=bankingPromptTemplate.bankingTemplate()
                .create(Map.of("context",documents,"question",question));
                return chatClient.call(prompt.getContents());
    }
}
