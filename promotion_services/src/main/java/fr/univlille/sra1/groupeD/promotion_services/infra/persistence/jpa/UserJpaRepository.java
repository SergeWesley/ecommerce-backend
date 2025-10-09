package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.UserRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.UserEntity;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long>, UserRepository {}
