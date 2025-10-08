package es.cdoblas.proyect.infrastructure.mongodb.repository;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.domain.port.UserRepository;
import es.cdoblas.proyect.infrastructure.mongodb.mapper.UserMongoMapper;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class UserRepositoryImpl implements UserRepository {

    private final UserMongoRepository userMongoRepository;
    private final UserMongoMapper userMapper;

    public UserRepositoryImpl(UserMongoRepository userMongoRepository, UserMongoMapper userMapper) {
        this.userMongoRepository = userMongoRepository;
        this.userMapper = userMapper;
    }

    public List<User> getAll(){
        return userMongoRepository.findAll().stream().map(userMapper::documentToDomain).toList();
    };

    public Optional<User> findById(String id) {
        return userMongoRepository.findById(String.valueOf(id)).map(userMapper::documentToDomain);
    }

    public User insertUser(User user) {
        return userMapper.documentToDomain(userMongoRepository.save(userMapper.domainToDocument(user)));
    }

    public boolean deleteUser(String id) {
        userMongoRepository.deleteById(String.valueOf(id));
        return false;
    }
}
