package es.cdoblas.proyect.infrastructure.jpa;

import es.cdoblas.proyect.domain.model.User;
import es.cdoblas.proyect.domain.model.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(generator = "uuid")   // Generador UUID
    private String id;

    private String name;

    private String email;

    private LocalDateTime creationTimeStamp;

}
