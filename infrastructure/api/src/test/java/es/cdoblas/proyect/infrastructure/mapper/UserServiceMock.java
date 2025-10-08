package es.cdoblas.proyect.infrastructure.mapper;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.domain.port.UserService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserServiceMock implements UserService {
    @Override
    public List<User> getAll() {
        return List.of();
    }

    @Override
    public User get(String id) {
        return null;
    }

    @Override
    public User add(User user) {
        return null;
    }
}
