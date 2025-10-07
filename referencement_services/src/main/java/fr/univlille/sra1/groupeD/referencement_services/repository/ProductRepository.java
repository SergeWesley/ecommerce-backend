package fr.univlille.sra1.groupeD.referencement_services.repository;

import java.util.List;

import org.springframework.data.domain.Page;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Category;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;

public class ProductRepository {

	public Page<Product> findBy(List<Category> categories, String name, int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
