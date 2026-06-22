package com.balance.domain.service;

import com.balance.domain.AppConstants.AppConstant;
import com.balance.domain.dto.BalanceData;
import com.balance.domain.dto.BalanceResponse;
import com.balance.domain.entity.SmsBalance;
import com.balance.domain.exception.OtpBalanceException;
import com.balance.domain.repository.SmsBalanceRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
public class BalanceService {
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private SmsBalanceRepository smsBalanceRepository;
    @Autowired
    private ObjectMapper objectMapper;
    

    public BalanceResponse getBalance() {

        try {

            String url = AppConstant.BALANCE_URL + "?apikey=" + AppConstant.API_KEY + "&format=json";
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, null, String.class);



            // Convert JSON String to DTO
            BalanceResponse balanceResponse = objectMapper.readValue(response.getBody(), BalanceResponse.class);



            if (balanceResponse != null && balanceResponse.getData() != null) {
                BalanceData data = balanceResponse.getData();
                SmsBalance smsBalance = new SmsBalance();
                smsBalance.setBalance(data.getBalance());
                smsBalance.setGateway(data.getGateway());
                smsBalance.setFetchedAt(LocalDateTime.now());
                smsBalanceRepository.save(smsBalance);
            }

            return balanceResponse;

        } catch (Exception ex) {

            throw new OtpBalanceException("Failed To Fetch Balance : " + ex.getMessage());
        }
    }

    public SmsBalance getLastSavedBalance() {

        return smsBalanceRepository.findTopByOrderByFetchedAtDesc();
    }
}