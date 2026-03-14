package org.btg.domain.ports.out;

import org.btg.domain.models.Transaction;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
    List<Transaction> findByUserId(String userId);
    Optional<Transaction> findTopByUserIdAndFundIdAndTypeOrderByDateDesc(String userId, String fundId, Transaction.TransactionType type);
}
