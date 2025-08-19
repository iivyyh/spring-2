package com.expense.project.domain;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "transactions")
public class Transaction {
    @Id
    private String id; // UUID string
    @Column(name = "title", nullable = false)
    private String text;
    @Column(nullable = false)
    private BigDecimal amount;
    @Column(nullable = false)
    private String categoryId;
    @Column(nullable = false)
    private String accountId; // == user.id
    private Instant createdAt = Instant.now();
    // getters/setters
}
