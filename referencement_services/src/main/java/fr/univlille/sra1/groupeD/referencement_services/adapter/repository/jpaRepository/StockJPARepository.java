package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;

public interface StockJPARepository extends JpaRepository<StockEntity, Long> {

	Optional<StockEntity> findByLot(String lot); 
}
