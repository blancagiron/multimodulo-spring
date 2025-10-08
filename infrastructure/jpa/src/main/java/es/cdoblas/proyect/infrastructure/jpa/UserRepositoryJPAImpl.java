package es.cdoblas.proyect.infrastructure.jpa;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.domain.port.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class UserRepositoryJPAImpl implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    public UserRepositoryJPAImpl(UserJpaRepository userJpaRepository, UserMapper userMapper) {
        this.userJpaRepository = userJpaRepository;
        this.userMapper = userMapper;
    }

    @Override
    public List<User> getAll() {
        return userJpaRepository.findAll().stream()
                .map(userMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> findById(String id) {
        return userJpaRepository.findById(id).map(userMapper::toDomain);
    }

    @Override
    public User insertUser(User user) {
        UserEntity userEntity = userMapper.toEntity(user);
        return userMapper.toDomain(userJpaRepository.save(userEntity));
    }

    @Override
    public boolean deleteUser(String id) {
        if (userJpaRepository.existsById(id)) {
            userJpaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
