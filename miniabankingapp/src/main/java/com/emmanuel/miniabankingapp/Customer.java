package com.emmanuel.miniabankingapp;

import jakarta.persistence.*;

@Entity
@Table(name="customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long accountNumber;

    @Column(unique=true, nullable=false)
    private String customerName;

    private Integer balance =1000;
    private Integer passCode;

    public Customer() {

    }
    public Customer(String customerName, Integer passCode) {
        this.customerName=customerName;
        this.passCode=passCode;
        this.accountNumber=generateAccountNumber();
    }
    private Long generateAccountNumber() {
        return 50_0000_0000L + (long)(Math.random() * 9_9999_9999L);
    }

    public Long getAccountNumber() {return accountNumber;}
    public Long getId() {return id;}

    public String getCustomerName() {return customerName;}
    public Integer getBalance() {return balance;}
    public void setBalance(Integer balance) {this.balance=balance;}
    public Integer getPassCode() {return passCode;}
}
