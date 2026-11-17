package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    User toDomain(UserEntity entity);
    UserEntity toEntity(User domain);
}