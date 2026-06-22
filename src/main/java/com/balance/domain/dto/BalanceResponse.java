package com.balance.domain.dto;


import lombok.Data;

@Data
public class BalanceResponse {
    private String status;
    private BalanceData data;
    private String message;
  }