package com.emmanuel.miniabankingapp;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByAccountNumber(Long accountNumber);
    Optional<Customer> findByCustomerNameAndPassCode(String customerName, Integer passCode);
}
