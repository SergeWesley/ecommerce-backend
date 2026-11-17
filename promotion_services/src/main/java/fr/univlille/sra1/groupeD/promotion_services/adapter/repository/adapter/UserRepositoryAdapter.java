package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.UserRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.UserJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.UserMapper;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.UserEntity;

@Component
/**
 * Adaptateur du repository pour la gestion des utilisateurs (User).
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository jpaRepository;
    private final UserMapper mapper;

    public UserRepositoryAdapter(UserJpaRepository jpaRepository, UserMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    /**
     * Recherche un utilisateur par son identifiant.
     * @param id identifiant de l'utilisateur
     * @return utilisateur trouvé ou vide si non trouvé
     */
    public Optional<User> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    /**
     * Récupère tous les utilisateurs.
     * @return liste des utilisateurs
     */
    public List<User> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    /**
     * Sauvegarde un utilisateur.
     * @param user utilisateur à sauvegarder
     * @return utilisateur sauvegardé
     */
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
