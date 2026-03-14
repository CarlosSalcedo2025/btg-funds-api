package org.btg.infrastructure.repositories;

import org.btg.infrastructure.entities.TransactionEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MongoTransactionRepository extends MongoRepository<TransactionEntity, String> {
    List<TransactionEntity> findByUserIdOrderByDateDesc(String userId);
    Optional<TransactionEntity> findFirstByUserIdAndFundIdAndTypeOrderByDateDesc(String userId, String fundId, String type);
}
