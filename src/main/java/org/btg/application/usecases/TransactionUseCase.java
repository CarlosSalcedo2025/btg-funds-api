package org.btg.application.usecases;

import org.btg.application.dto.TransactionResponse;

import java.util.List;

public interface TransactionUseCase {
    List<TransactionResponse> getTransactionsByUserId(String userId);
}
