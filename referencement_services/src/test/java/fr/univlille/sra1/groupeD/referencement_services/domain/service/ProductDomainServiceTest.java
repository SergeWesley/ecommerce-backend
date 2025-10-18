package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import static java.util.Arrays.asList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Category;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Type;

public class ProductDomainServiceTest {
	
	private ProductDomainService productDomainService;
	private Product product;
	private Product productV2;
	
	@BeforeEach
	public void setUp() {
		this.productDomainService = new ProductDomainService();
		this.product = new Product("REF-POM", null, "Pomme", 2.50F, null, null, Type.PERISHABLE);
		this.productV2 = new Product(null, null, "Pomme", 2.50F, null, null, Type.PERISHABLE);
	}
	

    @Test
    public void testUpdateAllFields() {
    	Category cat = new Category("Fruits");
    	this.productV2.setName("New Name");
    	this.productV2.setPrice(20.0f);
    	this.productV2.setReference("REF-NEW");
    	this.productV2.setCategories(asList(cat));
    	this.productV2.setType(Type.Classic);

        this.productDomainService.transfertFieldsValuesFromSourceToTarget(this.product, this.productV2);

        assertEquals("REF-NEW", this.product.getReference()); 
        assertEquals("New Name", this.product.getName());
        assertEquals(20.0f, this.product.getPrice());
        assertEquals(Type.Classic, this.product.getType());
        assertEquals(1, this.product.getCategories().size());
        assertEquals(cat, this.product.getCategories().get(0));
    }

    @Test
    public void testUpdateWithNullFieldsShouldNotOverride() {
        this.productDomainService.transfertFieldsValuesFromSourceToTarget(this.product, this.productV2);

        assertEquals("REF-POM", this.product.getReference()); 
        assertEquals("Pomme", this.product.getName());
        assertEquals(2.50f, this.product.getPrice());
        assertEquals(Type.PERISHABLE, this.product.getType());
    }

    @Test
    public void testUpdateWithSomeNonNullFields() {
    	this.productV2.setReference("REF-NEW");
    	this.productV2.setName("New Product");
    	this.productV2.setPrice(99.99f);

    	this.productDomainService.transfertFieldsValuesFromSourceToTarget(this.product, this.productV2);

        assertEquals("REF-NEW", this.product.getReference());
        assertEquals("New Product", this.product.getName());
        assertEquals(99.99f, this.product.getPrice());
    }

}
