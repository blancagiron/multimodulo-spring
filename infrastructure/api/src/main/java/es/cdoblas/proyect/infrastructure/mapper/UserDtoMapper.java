package es.cdoblas.proyect.infrastructure.mapper;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.infrastructure.dto.UserInputDto;
import es.cdoblas.proyect.infrastructure.dto.UserOutputDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserDtoMapper {

    private final ModelMapper modelMapper;

    public UserDtoMapper() {
        this.modelMapper = new ModelMapper();
    }

    public User inputDtoToDomain (UserInputDto inputDto){
        return modelMapper.map(inputDto, User.class);
    }
    public UserOutputDto inputDtoToOutput (UserInputDto inputDto){
        return modelMapper.map(inputDto, UserOutputDto.class);
    }
    public UserOutputDto domainToOutputDto(User domain){
        return modelMapper.map(domain, UserOutputDto.class);
    }
}
