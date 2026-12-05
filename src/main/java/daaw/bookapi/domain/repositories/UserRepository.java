package daaw.bookapi.domain.repositories;

import java.util.Optional;

import daaw.bookapi.domain.entities.User;

public interface UserRepository {
    Optional<User> findByEmail(String email);
    User save(User user);
}
