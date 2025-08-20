package com.expense.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class TransactionCreateDto {

    @NotBlank
    private String text;

    @NotNull
    private BigDecimal amount;

    @NotBlank
    private String categoryId;

    @NotBlank
    private String accountId;

    public TransactionCreateDto() { }

    public TransactionCreateDto(String text, BigDecimal amount, String categoryId, String accountId) {
        this.text = text;
        this.amount = amount;
        this.categoryId = categoryId;
        this.accountId = accountId;
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
}
