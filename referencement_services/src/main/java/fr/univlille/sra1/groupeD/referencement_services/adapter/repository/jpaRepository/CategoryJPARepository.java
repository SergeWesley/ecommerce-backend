package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;

public interface CategoryJPARepository extends JpaRepository<CategoryEntity, Long>{

	Optional<CategoryEntity> findByName(String name);
	
}
