package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.TypeRequest;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Type;

@Mapper(componentModel = "spring")
public interface TypeMapper {
	
	public Type toDomain(TypeRequest typeRequest);
	
}
