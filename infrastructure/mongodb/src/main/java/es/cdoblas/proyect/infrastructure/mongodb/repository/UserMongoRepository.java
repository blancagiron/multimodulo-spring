package es.cdoblas.proyect.infrastructure.mongodb.repository;

import es.cdoblas.proyect.infrastructure.mongodb.document.UserDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserMongoRepository extends MongoRepository<UserDocument, String> {

}
