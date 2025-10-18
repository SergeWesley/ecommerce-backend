package fr.univlille.sra1.groupeD.referencement_services.adapter.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductSearchResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.service.ProductService;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;

@RestController
@RequestMapping("api/product")
public class ProductController {

    private ProductService ps;

    public ProductController(ProductService ps) {
        this.ps = ps;
    }

    @GetMapping("/{id}")
    public ProductResponse getProduct(@PathVariable Long id) {
        return this.ps.getProduct(id);
    }

    /**
     * HTTP request to find a product by its categories, name, reference. The
     * user can choose to paginate products
     *
     * @return a products page with their reference, name and price.
     */
    @GetMapping("/search")
    public Page<ProductSearchResponse> searchProduct(
            @RequestParam(required = false) List<String> categories,
            @RequestParam(required = false) List<String> brands,
			@RequestParam(required = false) String name, 
			@RequestParam(required = false) String reference,
			@RequestParam(required = false) Long promotionId,
			@RequestParam(defaultValue = "10") int page
			) {
		return this.ps.searchProduct(categories, brands, name, reference, promotionId, page);
	}
	
	/**
	 * HTTP request to modify a product.
	 * @param id 
	 * @param productRequest
	 * @return
	 */
	@PutMapping("/modify/{id}")
	public ResponseEntity<Boolean> modifyProduct(@PathVariable Long id, @RequestBody ProductRequest productRequest) {
		try {
			this.ps.modifyProduct(id, productRequest);
			return ResponseEntity.ok(true);
		} catch (EntityNotFoundException e) {
			return ResponseEntity.ok(false);
		}
	}
	
	/**
	 * HTTP request to add a product. 
	 * @param productRequest
	 * @return
	 */
	@PostMapping("/add") 
	public ProductEntity addProduct(@RequestBody ProductRequest productRequest) {
		 return this.ps.addProduct(productRequest);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteProduct(@PathVariable Long id) {
		this.ps.deleteProduct(id);
	}

    /**
     * HTTP request to modify a product.
     *
     * @param id
     * @param productRequest
     * @return
     */
    @PutMapping("/modify/{id}")
    public ResponseEntity<Boolean> modifyProduct(@PathVariable Long id, @RequestBody ProductRequest productRequest) {
        try {
            this.ps.modifyProduct(id, productRequest);
            return ResponseEntity.ok(true);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.ok(false);
        }
    }

    /**
     * HTTP request to add a product.
     *
     * @param productRequest
     * @return
     */
    @PostMapping("/add")
    public ProductEntity addProduct(@RequestBody ProductRequest productRequest) {
        return this.ps.addProduct(productRequest);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        this.ps.deleteProduct(id);
    }

    @GetMapping("/exists/reference/{reference}")
    public ResponseEntity<Boolean> existsByReference(@PathVariable String reference) {
        try {
            this.ps.findByReference(reference);
            return ResponseEntity.ok(true);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.ok(false);
        }
    }

    @GetMapping("/exists/{productId}")
    public ResponseEntity<Boolean> existsById(@PathVariable Long productId) {
        try {
            this.ps.getProduct(productId);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.ok(false);
        }
    }

}
