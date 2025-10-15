package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.CategoryJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.CategoryRepository;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;

@Repository
public class CategoryRepositoryImpl implements CategoryRepository{
	
	private CategoryJPARepository jpaRepo;
	
	public CategoryRepositoryImpl(CategoryJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}

	@Override
	public CategoryEntity findById(Long id) {
		return this.jpaRepo.findById(id).orElseThrow(
				() -> new EntityNotFoundException("Category " + id + " not found"));
	}

	@Override
	public CategoryEntity findByName(String name) {
		return this.jpaRepo.findByName(name).orElseThrow(
				() -> new EntityNotFoundException("Category " + name + " not found"));
	}

}
