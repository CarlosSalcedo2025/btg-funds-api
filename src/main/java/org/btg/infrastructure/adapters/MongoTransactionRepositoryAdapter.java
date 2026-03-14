package org.btg.infrastructure.adapters;

import org.btg.domain.models.Transaction;
import org.btg.domain.ports.out.TransactionRepository;
import org.btg.infrastructure.entities.TransactionEntity;
import org.btg.infrastructure.repositories.MongoTransactionRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class MongoTransactionRepositoryAdapter implements TransactionRepository {

    private final MongoTransactionRepository mongoRepository;

    public MongoTransactionRepositoryAdapter(MongoTransactionRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        TransactionEntity entity = toEntity(transaction);
        return toModel(mongoRepository.save(entity));
    }

    @Override
    public List<Transaction> findByUserId(String userId) {
        return mongoRepository.findByUserIdOrderByDateDesc(userId)
                .stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Transaction> findTopByUserIdAndFundIdAndTypeOrderByDateDesc(String userId, String fundId, Transaction.TransactionType type) {
        return mongoRepository.findFirstByUserIdAndFundIdAndTypeOrderByDateDesc(userId, fundId, type.name())
                .map(this::toModel);
    }

    private Transaction toModel(TransactionEntity entity) {
        return Transaction.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .fundId(entity.getFundId())
                .type(Transaction.TransactionType.valueOf(entity.getType()))
                .amount(entity.getAmount())
                .date(entity.getDate())
                .build();
    }

    private TransactionEntity toEntity(Transaction transaction) {
        return TransactionEntity.builder()
                .id(transaction.getId())
                .userId(transaction.getUserId())
                .fundId(transaction.getFundId())
                .type(transaction.getType().name())
                .amount(transaction.getAmount())
                .date(transaction.getDate())
                .build();
    }
}
