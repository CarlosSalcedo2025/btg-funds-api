package org.btg.infrastructure.repositories;

import org.btg.infrastructure.entities.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MongoUserRepository extends MongoRepository<UserEntity, String> {
}
