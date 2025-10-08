package es.cdoblas.proyect.domain.port;

import es.cdoblas.proyect.domain.model.User;

import java.util.List;

public interface UserService {
    List<User> getAll();
    User get(String id);
    User add(User user);
}
