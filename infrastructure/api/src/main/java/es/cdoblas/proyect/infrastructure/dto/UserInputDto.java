package es.cdoblas.proyect.infrastructure.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class UserInputDto {
    @NotBlank
    private String name;
    @NotBlank
    private String email;
}
