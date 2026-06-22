package com.balance.domain.controller;

import com.balance.domain.dto.BalanceResponse;
import com.balance.domain.entity.SmsBalance;
import com.balance.domain.service.BalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sms")
public class BalanceController {

    @Autowired
    private BalanceService balanceService;

    @GetMapping("/balance")
    public BalanceResponse getBalance() {
        return balanceService.getBalance();
    }

    @GetMapping("/balance/latest")
    public SmsBalance getLatestBalance() {
        return balanceService.getLastSavedBalance();
    }
}