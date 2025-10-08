package es.cdoblas.proyect.infrastructure.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserOutputDto {
    private String id;
    private String name;
    private String email;
    private LocalDateTime creationTimeStamp;
}
