package com.nif.fintrack.controllers;

import com.nif.fintrack.dtos.TransactionDto;
import com.nif.fintrack.repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TransactionController {
    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping("/transaction/{id}")
    public List<TransactionDto> getTransactions(){
        return transactionRepository.getTransactions().stream().map(transaction->new TransactionDto(transaction)).toList();
    }


}
