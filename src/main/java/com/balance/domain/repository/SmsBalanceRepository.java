package com.balance.domain.repository;

import com.balance.domain.entity.SmsBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmsBalanceRepository extends JpaRepository<SmsBalance, Long> {

    SmsBalance findTopByOrderByFetchedAtDesc();
}