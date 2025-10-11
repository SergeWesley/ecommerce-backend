package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.CategoryMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.ProductDomainService;

@Service
public class ProductService {
	
	private ProductMapper pm;
	private CategoryMapper cm;
	private ProductRepository pr;
	private ProductDomainService productDomaineService;

	/**
	 * Convert categoriesRequest DTO in Category model list to find a product by its categories, name, id.
	 * The methode paginate products.
	 * @param categoriesRequest
	 * @param name
	 * @param id
	 * @param page
	 * @return a products page with their reference, name and price. 
	 */
	public Page<ProductResponse> searchProduct(List<String> categories, String name, String reference, int page) {
		Page<ProductEntity> pageEntity = this.pr.searchProduct(categories, name, reference, page);
		List<ProductResponse> productResponseList = pageEntity.getContent()
				.stream()
				.map(this.pm::entityToResponse)
				.collect(Collectors.toList());
		return new PageImpl<>(productResponseList, pageEntity.getPageable(), pageEntity.getNumberOfElements());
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
