package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;

public interface ProductJPARepository extends JpaRepository<ProductEntity, Long>, JpaSpecificationExecutor<ProductEntity>{

	Optional<ProductEntity> findByReference(String reference);
}
