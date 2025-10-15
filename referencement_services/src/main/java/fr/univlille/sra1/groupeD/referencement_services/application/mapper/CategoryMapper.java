package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.CategoryRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.CategoryResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    
	public Category toDomain(CategoryRequest request);
	
	public CategoryResponse toResponse(CategoryEntity category);
    
}
