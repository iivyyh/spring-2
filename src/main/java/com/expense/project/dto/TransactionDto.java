package com.expense.project.dto;

import java.math.BigDecimal;
import java.time.Instant;

public class TransactionDto {

    private String id;
    private String text;
    private BigDecimal amount;
    private String categoryId;
    private String accountId;
    private Instant createdAt;

    public TransactionDto() { }

    public TransactionDto(String id, String text, BigDecimal amount, String categoryId, String accountId, Instant createdAt) {
        this.id = id;
        this.text = text;
        this.amount = amount;
        this.categoryId = categoryId;
        this.accountId = accountId;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
