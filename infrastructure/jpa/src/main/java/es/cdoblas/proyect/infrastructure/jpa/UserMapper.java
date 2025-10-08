package es.cdoblas.proyect.infrastructure.jpa;

import es.cdoblas.proyect.domain.model.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    private final ModelMapper modelMapper;

    public UserMapper() {
        this.modelMapper = new ModelMapper();
    }

    public UserEntity toEntity(User user) {
        return modelMapper.map(user, UserEntity.class);
    }

    public User toDomain(UserEntity userEntity) {
        return modelMapper.map(userEntity, User.class);
    }
}
