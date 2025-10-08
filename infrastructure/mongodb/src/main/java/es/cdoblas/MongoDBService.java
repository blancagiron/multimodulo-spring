package es.cdoblas;

import es.cdoblas.proyect.infrastructure.mongodb.document.UserDocument;
import es.cdoblas.proyect.infrastructure.mongodb.repository.UserMongoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class MongoDBService implements CommandLineRunner {
    private final UserMongoRepository repository;

    public MongoDBService(UserMongoRepository repository) {
        this.repository = repository;
    }

    public static void main(String[] args) {
        SpringApplication.run(MongoDBService.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        repository.save(new UserDocument(null, "Aladin Qamyen", "aladin@example.com", LocalDateTime.now()) );
        repository.findAll().forEach(System.out::println);
    }
}