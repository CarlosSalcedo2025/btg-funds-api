package org.btg.domain.ports.out;

import org.btg.domain.models.User;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(String id);
    User save(User user);
}
