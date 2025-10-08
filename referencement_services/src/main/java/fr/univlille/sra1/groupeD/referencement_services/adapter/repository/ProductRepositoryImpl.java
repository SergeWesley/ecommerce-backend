package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import java.util.List;

import org.springframework.data.domain.Page;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.CategoryRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;

public class ProductRepositoryImpl implements ProductRepository{

	public Page<ProductResponse> findBy(List<CategoryRequest> categories, String name, int id) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
