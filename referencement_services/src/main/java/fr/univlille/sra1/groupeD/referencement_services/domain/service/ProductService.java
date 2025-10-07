package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;

import fr.univlille.sra1.groupeD.referencement_services.application.mapper.CategoryMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.controller.request.CategoryRequest;
import fr.univlille.sra1.groupeD.referencement_services.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Category;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.repository.ProductRepository;

public class ProductService {
	
	private ProductMapper pm;
	private CategoryMapper cm;
	private ProductRepository pr;

	/**
	 * Convert categoriesRequest DTO in Category model list to find a product by its categories, name, id.
	 * The methode paginate products.
	 * @param categoriesRequest
	 * @param name
	 * @param id
	 * @param page
	 * @return a products page with their reference, name and price. 
	 */
	public Page<ProductResponse> searchProduct(List<CategoryRequest> categoriesRequest, String name, int id, int page) {
		List<Category> categories = categoriesRequest.stream().map(c -> { return this.cm.toDomain(c);}).collect(Collectors.toList());
		Page<Product> products = this.pr.findBy(categories, name, id);
		return products.map(this.pm::toResponse);
	}

	public Boolean modifyProduct(int id, ProductRequest productRequest) {
		// TODO Auto-generated method stub
		return null;
	}

	public Boolean addProduct(ProductRequest productRequest) {
		// TODO Auto-generated method stub
		return null;
	}

}
