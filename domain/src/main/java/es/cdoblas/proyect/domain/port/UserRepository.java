package es.cdoblas.proyect.domain.port;

import es.cdoblas.proyect.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> getAll();
    Optional<User> findById(String id);
    User insertUser(User user);
    boolean deleteUser(String id);
}
