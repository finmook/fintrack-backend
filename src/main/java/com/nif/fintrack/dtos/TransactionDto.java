package com.nif.fintrack.dtos;

import com.nif.fintrack.models.Transaction;
import com.nif.fintrack.models.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class TransactionDto {

    private String id;
    private BigDecimal amount;
    private TransactionType type;   // INCOME / EXPENSE
    private String category;
    private LocalDate date;
    private String description;

    // getters & setters
    public TransactionDto(){}
    public TransactionDto(Transaction t) {
        this.id = t.getId();
        this.amount = t.getAmount();
        this.type = t.getType();
        this.category = t.getCategory();
        this.date = t.getDate();
        this.description = t.getDescription();
    }
    public String getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
