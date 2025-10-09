package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.UserRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.UserJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.UserMapper;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.UserEntity;

@Component
public class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository jpaRepository;
    private final UserMapper mapper;

    public UserRepositoryAdapter(UserJpaRepository jpaRepository, UserMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
