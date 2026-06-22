package com.balance.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "sms_balance")
@Data
public class SmsBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String balance;

    private String gateway;

    private LocalDateTime fetchedAt;


}