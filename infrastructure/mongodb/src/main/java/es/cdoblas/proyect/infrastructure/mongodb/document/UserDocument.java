package es.cdoblas.proyect.infrastructure.mongodb.document;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "users")
@AllArgsConstructor
@Data
public class UserDocument {
    @Id
    private String id;
    private String name;
    private String email;
    private LocalDateTime creationTimeStamp;

}
