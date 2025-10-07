package fr.univlille.sra1.groupeD.promotion_services.domain.ports;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;

public interface UserRepositoryPort {
    Optional<User> findById(Long id);
    List<User> findAll();
    User save(User user);
}
