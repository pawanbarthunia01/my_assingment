package com.bank.rag.controller;

import com.bank.rag.service.BankingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer/banking/support")
public class CustomerBankingController {

    private final BankingService bankingService;
    public CustomerBankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping
    public String aiCustomerSupport(@RequestBody String question) {
        return bankingService.aiCustomerSupport(question);
    }
}
