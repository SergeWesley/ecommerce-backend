package fr.univlille.sra1.groupeD.promotion_services.infra.adapters.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepositoryPort;

@Repository
public interface CartJpaRepository extends JpaRepository<Cart, Long>, CartRepositoryPort {}
