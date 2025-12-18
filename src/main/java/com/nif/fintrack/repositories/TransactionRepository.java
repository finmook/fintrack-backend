package com.nif.fintrack.repositories;

import com.nif.fintrack.models.Transaction;
import com.nif.fintrack.models.User;
import com.nif.fintrack.models.enums.TransactionType;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionRepository {
    private List<Transaction> transactions=new ArrayList<>(
        List.of(
                new Transaction("12347",new BigDecimal(200),TransactionType.EXPENSE,"Food",LocalDate.now(),"-",new User("1234","nif","nif@gmail.com")),
                new Transaction("12346",new BigDecimal(200),TransactionType.EXPENSE,"Food",LocalDate.now(),"-",new User("1234","nif2","nif2@gmail.com")),
                new Transaction("12345",new BigDecimal(200),TransactionType.EXPENSE,"Food",LocalDate.now(),"-",new User("1234","nif3","nif3@gmail.com"))
                )
    );
    public List<Transaction> getTransactions(){
        return transactions;
    }
}
