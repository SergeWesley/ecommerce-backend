package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.UserEntity;

public interface UserRepository {
    Optional<UserEntity> findById(Long id);
    List<UserEntity> findAll();
    UserEntity save(UserEntity user);
}
