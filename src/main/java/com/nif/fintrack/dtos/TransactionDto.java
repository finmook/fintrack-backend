package com.nif.fintrack.dtos;

import com.nif.fintrack.models.Transaction;
import com.nif.fintrack.models.enums.TransactionType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class TransactionDto {

    private UUID id;
    private BigDecimal amount;
    private TransactionType type;   // INCOME / EXPENSE
    private String category;
    private LocalDate date;
    private String description;

    // getters & setters
    public TransactionDto(){}
    public TransactionDto(UUID id,BigDecimal amount,
                          TransactionType type,
                          String category,
                          LocalDate date,
                          String description) {
        this.id=id;
        this.amount = amount;
        this.type = type;
        this.category = category;
        this.date = date;
        this.description = description;
    }
    public UUID getId() {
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
