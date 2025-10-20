package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductSearchResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.CategoryRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.ProductDomainService;
import jakarta.transaction.Transactional;

@Service
public class ProductService {

    private ProductMapper pm;
    private ProductRepository pr;
    private CategoryRepository cr;
    private ProductDomainService productDomainService;

    public ProductService(ProductMapper pm,
            ProductRepository pr,
            CategoryRepository cr,
            ProductDomainService productDomainService) {
        this.pm = pm;
        this.pr = pr;
        this.cr = cr;
        this.productDomainService = productDomainService;
    }

    public ProductResponse getProduct(Long id) {
        return this.pm.toResponse(this.pr.findById(id));
    }

    /**
     * Find a product by its categories, brands, name, id. 
     * The methode paginate products.
     *
     * @param categoriesRequest
     * @param name
     * @param id
     * @param page
     * @return a products page with their reference, name and price.
     */
    public Page<ProductSearchResponse> searchProduct(List<String> categories, List<String> brands, String name, String reference, Long promotionId, int page) {
        Page<ProductEntity> pageEntity = this.pr.searchProduct(categories, brands, name, reference, promotionId, page);
        List<ProductSearchResponse> productResponseList = this.convertPageEntityToProductSearchResponse(pageEntity);
        return new PageImpl<>(productResponseList, pageEntity.getPageable(), pageEntity.getTotalElements());
    }
    
    /**
     * 
     * @param references
     * @return
     */
	public Page<ProductSearchResponse> searchProductByRefOnly(List<String> references, int page) {
		Page<ProductEntity> pageEntity = this.pr.searchProductByRefOnly(references, page);
		List<ProductSearchResponse> productResponseList = this.convertPageEntityToProductSearchResponse(pageEntity);
		return new PageImpl<>(productResponseList, pageEntity.getPageable(), pageEntity.getTotalElements());
	}
	
	/**
	 * Convert a Page of a ProductEntity to a ProductSearchResponse list
	 * @param pageEntity
	 * @return
	 */
	public List<ProductSearchResponse> convertPageEntityToProductSearchResponse(Page<ProductEntity> pageEntity) {
		return pageEntity.getContent()
                .stream()
                .map(this.pm::toSearchResponse)
                .collect(Collectors.toList());
	}

    /**
     * Find the productEntity with his id. Transfet simple fields value from the
     * product request to the productEntity map in product. Map the transformed
     * product in ProductEntity by providing the correct id. Change categories
     * manually then save with the ProductRepository.
     *
     * @param id
     * @param productRequest
     * @return
     */
     @Transactional 
    public boolean modifyProduct(Long id, ProductRequest productRequest) {
        ProductEntity productEntity = this.pr.findById(id);
        Product product = this.pm.toDomain(productEntity);
        this.productDomainService.transfertFieldsValuesFromSourceToTarget(product, this.pm.toDomain(productRequest));
        ProductEntity newProductEntity = this.pm.toEntity(product);

        Set<CategoryEntity> newCategories = productRequest.categories.stream()
                .map(catReq -> this.cr.findByName(catReq.name)).collect(Collectors.toSet());

        return this.pr.mergeDetachedProductWithNewCategories(id, newProductEntity, newCategories);
    }

    /**
     * Map the productRequest to entity then find category managed by the
     * database to set it in the mapped productEntity to save.
     *
     * @param productRequest
     * @return
     */
    public ProductEntity addProduct(ProductRequest productRequest) {
        ProductEntity product = this.pm.toEntity(productRequest);
        product.setPreviousPrice(product.getPrice());
        product.setBasePrice(product.getPrice());
        Set<CategoryEntity> managedCategory = productRequest.categories.stream()
                .map(catReq -> this.cr.findByName(catReq.name)).collect(Collectors.toSet());
        product.setCategories(managedCategory);
        return this.pr.save(product);
    }

    public void deleteProduct(Long id) {
        this.pr.delete(id);
    }

    public ProductEntity findByReference(String reference) {
        return this.pr.findByReference(reference);
    }

    public void applyPromotionByReference(String productReference, Long promotionId, BigDecimal percent, BigDecimal value, LocalDate from, LocalDate to) {

        ProductEntity entity = pr.findByReference(productReference);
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
            newPrice = this.productDomainService.calculateDiscountedPriceByRate(basePrice, percent);

        } else if (value != null) {
            newPrice = this.productDomainService.calculateDiscountedPriceByAmount(basePrice, value);
        }

        if (newPrice < 0f) {
            newPrice = 0f;
        }

        // If price changed, store the old price as previousPrice before updating
        if (Float.compare(newPrice, basePrice) != 0) {
            entity.setPreviousPrice(basePrice);
            entity.setPrice(newPrice);
        }

        entity.setPromotionId(promotionId);
        pr.save(entity);
    }

    public void removePromotionByPromotionId(Long promotionId) {
        List<ProductEntity> products = pr.searchProduct(null, null, null, null, promotionId, 1000).getContent();
        for (ProductEntity product : products) {
            product.setPromotionId(null);
            product.setPrice(product.getPreviousPrice() != null ? product.getPreviousPrice() : product.getPrice());
            product.setPreviousPrice(null);
            pr.save(product);
        }
    }
}
