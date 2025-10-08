package fr.univlille.sra1.groupeD.promotion_services.infra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepositoryPort;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.CartEntity;

@Repository
public interface CartJpaRepository extends JpaRepository<CartEntity, Long>, CartRepositoryPort {}
