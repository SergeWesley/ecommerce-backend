package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;

import java.util.Date;
import java.util.List;

public interface ProductService {

    Product getProduct(Integer idProduct);

    List<Product> getAllProducts();

    List<Product> getAllProductsByBrand(Integer idBrand);

    List<Product> getAllProductsOnSale();

    void removeProduct(Integer idProduct);

    void returnProduct(Integer idProduct);

    void addPromotion(Integer idProduct, Date beginDate, Date endDate, Float reductionValue);
}
