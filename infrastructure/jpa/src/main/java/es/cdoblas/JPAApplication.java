package es.cdoblas;

import es.cdoblas.proyect.infrastructure.jpa.UserJpaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication
@Slf4j
public class JPAApplication implements CommandLineRunner {

    private final UserJpaRepository repository;

    public JPAApplication(UserJpaRepository repository) {
        this.repository = repository;
    }
    public static void main(String[] args) {
        SpringApplication.run(JPAApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {
        log.info(repository.findAll().toString());
    }
}