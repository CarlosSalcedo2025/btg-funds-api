package org.btg.adapter.rest;

import org.btg.application.dto.TransactionResponse;
import org.btg.application.usecases.TransactionUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@CrossOrigin("*")
public class TransactionController {

    private final TransactionUseCase transactionUseCase;

    public TransactionController(TransactionUseCase transactionUseCase) {
        this.transactionUseCase = transactionUseCase;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<TransactionResponse>> getTransactions(@PathVariable String userId) {
        return ResponseEntity.ok(transactionUseCase.getTransactionsByUserId(userId));
    }
}
