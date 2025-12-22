package com.nif.fintrack.controllers;

import com.nif.fintrack.dtos.TransactionDto;
import com.nif.fintrack.models.Transaction;
import com.nif.fintrack.models.User;
import com.nif.fintrack.repositories.TransactionRepository;
import com.nif.fintrack.repositories.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class TransactionController {
    @Autowired
    private TransactionRepository transactionRepository;


    @Autowired
    private UserRepository userRepository;
    @GetMapping("/transaction/{userId}")
    public List<TransactionDto> getTransactionsById(@Valid @PathVariable UUID userId){

        return transactionRepository.findByUser_Id(userId).stream().map(transaction -> new TransactionDto(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getCategory(),
                transaction.getDate(),
                transaction.getDescription()
        )).toList();
    }

    @PostMapping("/transaction")
    public String createTransaction(@Valid @RequestBody TransactionDto transactionDto, HttpServletRequest request){
        String email = (String) request.getAttribute("email");
        User user=userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        transactionRepository.save(new Transaction(transactionDto.getAmount(),transactionDto.getType(),transactionDto.getCategory(),transactionDto.getDate(),transactionDto.getDescription(),user));
        return "saved transaction.";
    }


    @PutMapping("/transaction/{transactionId}")
    public String updateTransaction(@Valid @PathVariable UUID transactionId,@RequestBody Transaction transactionDto){
        Transaction t = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        t.setAmount(transactionDto.getAmount());
        t.setType(transactionDto.getType());
        t.setCategory(transactionDto.getCategory());
        t.setDate(transactionDto.getDate());
        t.setDescription(transactionDto.getDescription());

        transactionRepository.save(t);
        return "updated transaction";
    }

    @DeleteMapping("/transaction/{transactionId}")
    public String deleteTransaction(@Valid @PathVariable UUID transactionId){
        if (!transactionRepository.existsById(transactionId)) {
            throw new RuntimeException("Transaction not found");
        }
        transactionRepository.deleteById(transactionId);
        return "deleted successfully";
    }




}