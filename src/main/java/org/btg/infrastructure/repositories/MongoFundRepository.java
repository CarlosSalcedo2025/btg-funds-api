package org.btg.infrastructure.repositories;

import org.btg.infrastructure.entities.FundEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MongoFundRepository extends MongoRepository<FundEntity, String> {
}
