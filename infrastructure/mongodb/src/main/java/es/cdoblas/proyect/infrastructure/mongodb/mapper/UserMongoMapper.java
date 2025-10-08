package es.cdoblas.proyect.infrastructure.mongodb.mapper;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.infrastructure.mongodb.document.UserDocument;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMongoMapper {
    private final ModelMapper modelMapper;

    public UserMongoMapper() {
        this.modelMapper = new ModelMapper();
    }

    public User documentToDomain(UserDocument inputDto) {
        return modelMapper.map(inputDto, User.class);
    }

    public UserDocument domainToDocument(User domain) {
        return modelMapper.map(domain, UserDocument.class);
    }
}
