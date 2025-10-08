package es.cdoblas.proyect.infrastructure.mapper;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.infrastructure.dto.UserInputDto;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class UserMapperTest {

    @Autowired
    UserDtoMapper mapper;

    @Test
    public void domaintoInputDto(){
        User user = User.builder()
            .name("Aladin")
            .email("aladin@gmaill.com")
            .build();

        log.info(mapper.domainToOutputDto(user).toString());
    }
    @Test
    public void inputToOutput(){
        UserInputDto user = UserInputDto.builder()
                .name("Aladin")
                .email("aladin@gmaill.com")
                .build();

        log.info(mapper.inputDtoToOutput(user).toString());
    }
}
