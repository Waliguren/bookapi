package daaw.bookapi.infrastructure.persistence;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import daaw.bookapi.domain.entities.User;
import daaw.bookapi.domain.repositories.UserRepository;


@Repository
public class JpaUserRepositoryAdapter implements UserRepository {

    private final JpaUserRepository jpaUserRepository;

    public JpaUserRepositoryAdapter(JpaUserRepository jpaUserRepository)
{
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email)
                .map(this::toDomain);
    }

    @Override
    public User save(User user) {
        JpaUserEntity savedUser =
jpaUserRepository.save(toJpaEntity(user));
        return toDomain(savedUser);
    }

    private User toDomain(JpaUserEntity entity) {
        return new User(
                entity.getId(),
                entity.getEmail(),
                entity.getPasswordHash(),
                entity.getRole()
        );
    }

    private JpaUserEntity toJpaEntity(User user) {
        return new JpaUserEntity(
                user.getId(),
                user.getEmail(),
                user.getPasswordHash(),
                user.getRole()
        );
    }

}
