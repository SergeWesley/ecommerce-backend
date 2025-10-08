package fr.univlille.sra1.groupeD.promotion_services.application;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.CartService;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.MarketingOperationService;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;
import java.util.List;


@Configuration
public class DomainConfiguration {

    @Bean
    public CartService cartService() {
        return new CartService() {
            @Override
            public void addProduct(Integer idProduct, Integer idCart) {

            }

            @Override
            public void removeProduct(Integer idProduct, Integer idCart) {

            }

            @Override
            public void addPromotion(MarketingOperation promotion) {

            }

            @Override
            public Float getPrice(Integer idCart) {
                return 0f;
            }

            @Override
            public void soldCart(Integer idCart, Integer price) {

            }
        };
    }

    @Bean
    public ProductService productService() {
        return new ProductService() {
            @Override
            public Product getProduct(Integer idProduct) {
                return null;
            }

            @Override
            public List<Product> getAllProducts() {
                return List.of();
            }

            @Override
            public List<Product> getAllProductsByBrand(Integer idBrand) {
                return List.of();
            }

            @Override
            public List<Product> getAllProductsOnSale() {
                return List.of();
            }

            @Override
            public void removeProduct(Integer idProduct) {

            }

            @Override
            public void returnProduct(Integer idProduct) {

            }

            @Override
            public void addPromotion(Integer idProduct, Date beginDate, Date endDate, Float reductionValue) {

            }
        };
    }

    @Bean
    public MarketingOperationService marketingOperationService() {
        return new MarketingOperationService() {
            @Override
            public void addPromotion(MarketingOperation promotion) {

            }

            @Override
            public void removePromotion(Integer idPromotion) {

            }

            @Override
            public void newCustomer(Integer idCustomer, Integer idPromotion) {

            }
        };
    }

}
