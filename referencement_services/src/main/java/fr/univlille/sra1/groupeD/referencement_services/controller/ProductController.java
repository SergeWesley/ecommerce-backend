package fr.univlille.sra1.groupeD.referencement_services.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Category;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.ProductService;

@RestController
@RequestMapping("api/{user}/product")
public class ProductController {
	
//	+ searchProducts( categories : List<Category>, name : String, reference : id, page :  Integer) : List<Product>
//	+ modifyProduct(product : Product)
//	+ addProduct(product : Product)
	
	private ProductService ps;
	
	public ProductController(ProductService ps) {
		this.ps = ps;
	}
	
	/**
	 * HTTP request to find a product by its categories, name, reference.
	 * The user can choose to paginate products
	 * @return a products list with their reference, name and price. 
	 */
	@GetMapping("/search")
	public ResponseEntity<List<Product>> searchProduct(
			@RequestParam List<Category> categories,
			@RequestParam String name, 
			@RequestParam int id,
			int page
			) {
//		return ResponseEntity.ok(this.ps.searchProduct(categories, name, id, page));
		return null;
	}
	
	/**
	 * HTTP request to modify a product.
	 * @param id 
	 * @param productRequest
	 * @return
	 */
	@PutMapping("/modify/{productID}")
	public ResponseEntity<Boolean> modifyProduct(@PathVariable int id, @RequestBody ProductRequest productRequest) {
		// return ResponseEntity.ok(this.ps.modifyProduct(productRequest));
		return null;
	}
	
	/**
	 * HTTP request to add a product. 
	 * @param productRequest
	 * @return
	 */
	@PostMapping("/add") 
	public ResponseEntity<Boolean> addProduct(@RequestBody ProductRequest productRequest) {
		// return ResponseEntity.ok(this.ps.addProduct(productRequest)));
		return null;
	}

}
