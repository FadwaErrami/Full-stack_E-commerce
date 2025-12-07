package app.ensaf.repository;

import app.ensaf.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    
    // Méthode pour trouver un utilisateur par email
    Optional<User> findByEmail(String email);

    // Méthode pour vérifier l'existence d'un utilisateur par email
    boolean existsByEmail(String email);
}
