package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.UserEntity;

public class UserMapper {

    public User toDomain(UserEntity entity) {
        if (entity == null) return null;
        return new User(
            entity.getId(),
            entity.getUsername(),
            entity.getPassword(),
            entity.getEmail(),
            User.Role.valueOf(entity.getRole().name()),
            entity.getCreatedAt()
        );
    }

    public UserEntity toEntity(User domain) {
        if (domain == null) return null;
        UserEntity entity = new UserEntity();
        entity.setId(domain.getId());
        entity.setUsername(domain.getUsername());
        entity.setPassword(domain.getPassword());
        entity.setEmail(domain.getEmail());
        entity.setRole(UserEntity.Role.valueOf(domain.getRole().name()));
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}
