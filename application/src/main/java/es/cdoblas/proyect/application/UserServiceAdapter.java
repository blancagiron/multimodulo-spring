package es.cdoblas.proyect.application;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.domain.port.UserRepository;
import es.cdoblas.proyect.domain.port.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceAdapter implements UserService {

    UserRepository repository;

    public UserServiceAdapter(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<User> getAll() {
        return repository.getAll();
    }

    @Override
    public User get(String id) {
        return repository.findById(id).get();
    }

    @Override
    public User add(User user) {
        return repository.insertUser(user);
    }
}
