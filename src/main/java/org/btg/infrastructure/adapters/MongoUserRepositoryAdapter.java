package org.btg.infrastructure.adapters;

import org.btg.domain.models.User;
import org.btg.domain.ports.out.UserRepository;
import org.btg.infrastructure.entities.UserEntity;
import org.btg.infrastructure.repositories.MongoUserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class MongoUserRepositoryAdapter implements UserRepository {

    private final MongoUserRepository mongoRepository;

    public MongoUserRepositoryAdapter(MongoUserRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Optional<User> findById(String id) {
        return mongoRepository.findById(id).map(this::toModel);
    }

    @Override
    public User save(User user) {
        UserEntity entity = toEntity(user);
        UserEntity saved = mongoRepository.save(entity);
        return toModel(saved);
    }

    private User toModel(UserEntity entity) {
        return User.builder()
                .id(entity.getId())
                .name(entity.getName())
                .balance(entity.getBalance())
                .notificationPreference(User.NotificationPreference.valueOf(entity.getNotificationPreference()))
                .build();
    }

    private UserEntity toEntity(User user) {
        return UserEntity.builder()
                .id(user.getId())
                .name(user.getName())
                .balance(user.getBalance())
                .notificationPreference(user.getNotificationPreference() != null ? user.getNotificationPreference().name() : null)
                .build();
    }
}
