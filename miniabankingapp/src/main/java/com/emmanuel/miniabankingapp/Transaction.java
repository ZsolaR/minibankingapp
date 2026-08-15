package com.emmanuel.miniabankingapp;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long fromAccount;
    private Long toAccount;
    private Integer amount;
    private LocalDateTime timestamp = LocalDateTime.now();
    private String type;

    public Transaction() {}

    public Transaction(Long from, Long to, Integer amount, String type) {
        this.fromAccount=from;
        this.toAccount=to;
        this.amount=amount;
        this.type=type;
    }

    public Long getFromAccount() {return fromAccount;}
    public Long getToAccount() {return toAccount;}

    public Integer getAmount() {return amount;}
    public LocalDateTime getTimestamp() {return timestamp;}

    public String getType() {return type;}
}
