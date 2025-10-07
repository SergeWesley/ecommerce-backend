package fr.univlille.sra1.groupeD.promotion_services.infra.adapters.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import fr.univlille.sra1.groupeD.promotion_services.domain.ports.UserRepositoryPort;

public interface JpaUserRepository extends JpaRepository<User, Long>, UserRepositoryPort {}
