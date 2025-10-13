package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;

@Service
public class ProductService {

  private final ProductMapper pm;
  private final ProductRepository pr;

  public ProductService(ProductMapper pm, ProductRepository pr) {
    this.pm = pm;
    this.pr = pr;
  }
	public ProductEntity getProduct(Long id) {
		return this.pr.findById(id);
	}
	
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
				.map(this.pm::toResponse)
				.collect(Collectors.toList());
		return new PageImpl<>(productResponseList, pageEntity.getPageable(), pageEntity.getNumberOfElements());
	}

	public boolean modifyProduct(Long id, ProductRequest productRequest) {
		return this.pr.modify(id, productRequest);
	}

	public ProductEntity addProduct(ProductRequest productRequest) {
		return this.pr.save(this.pm.toEntity(productRequest));
	}

	public void deleteProduct(Long id) {
		this.pr.delete(id);
	}

		public ProductEntity findByReference(String reference) {
		return this.pr.findByReference(reference);
	}

		public void applyPromotion(Long productId, BigDecimal percent, BigDecimal value, LocalDate from, LocalDate to) {

		ProductEntity entity = pr.findById(productId);
		if (entity == null) {
		return;
		}

		LocalDate today = LocalDate.now();
		if (from != null && to != null && (today.isBefore(from) || today.isAfter(to))) {
		return;
		}

		float basePrice = entity.getPrice();
		float newPrice = basePrice;

		if (percent != null) {
		newPrice = basePrice * (1f - percent.floatValue() / 100f);
		} else if (value != null) {
		newPrice = basePrice - value.floatValue();
		}

		if (newPrice < 0f) newPrice = 0f;

		entity.setPrice(newPrice);
		pr.save(entity);
	}
}
