package fr.univlille.sra1.groupeD.referencement_services.application.port;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;

public interface CategoryRepository {
	
	public CategoryEntity findById(Long id);
	
	public CategoryEntity findByName(String name);

}
