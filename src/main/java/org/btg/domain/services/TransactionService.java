package org.btg.domain.services;

import org.btg.application.dto.TransactionResponse;
import org.btg.application.usecases.TransactionUseCase;
import org.btg.domain.ports.out.TransactionRepository;

import java.util.List;
import java.util.stream.Collectors;

public class TransactionService implements TransactionUseCase {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public List<TransactionResponse> getTransactionsByUserId(String userId) {
        return transactionRepository.findByUserId(userId)
                .stream()
                .map(t -> TransactionResponse.builder()
                        .id(t.getId())
                        .userId(t.getUserId())
                        .fundId(t.getFundId())
                        .type(t.getType())
                        .amount(t.getAmount())
                        .date(t.getDate())
                        .build())
                .collect(Collectors.toList());
    }
}
