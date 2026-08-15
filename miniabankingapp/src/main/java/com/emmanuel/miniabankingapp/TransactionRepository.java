package com.emmanuel.miniabankingapp;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByFromAccountOrderByTimestampDesc (Long account);
    List<Transaction> findByToAccountOrderByTimestampDesc(Long account);
}
