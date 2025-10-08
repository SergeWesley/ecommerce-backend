package fr.univlille.sra1.groupeD.promotion_services.infra.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.UserRepositoryPort;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.User;

public interface UserJpaRepository extends JpaRepository<User, Long>, UserRepositoryPort {}
