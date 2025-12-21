package com.nif.fintrack.repositories;

import com.nif.fintrack.models.Transaction;
import com.nif.fintrack.models.User;
import com.nif.fintrack.models.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    List<Transaction> findByUser_Id(UUID userId);

}
