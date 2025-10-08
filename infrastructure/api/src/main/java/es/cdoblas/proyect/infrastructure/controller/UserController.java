package es.cdoblas.proyect.infrastructure.controller;

import es.cdoblas.proyect.domain.port.UserService;
import es.cdoblas.proyect.infrastructure.dto.UserInputDto;
import es.cdoblas.proyect.infrastructure.dto.UserOutputDto;
import es.cdoblas.proyect.infrastructure.mapper.UserDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    UserService userService;
    UserDtoMapper mapper;

    public UserController(UserService userService, UserDtoMapper mapper) {
        this.userService = userService;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<UserOutputDto>> getUsers(){
        return ResponseEntity.ok(userService.getAll().stream().map(mapper::domainToOutputDto).toList());
    }

    @PostMapping
    public ResponseEntity<UserOutputDto> insertUser(@Valid UserInputDto inputDto){
        return ResponseEntity.ok(mapper.domainToOutputDto(userService.add(mapper.inputDtoToDomain(inputDto))));
    }
}
