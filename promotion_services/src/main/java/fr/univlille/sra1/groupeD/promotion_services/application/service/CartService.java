package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;

@Service
public class CartService {

    private final CartRepository cartRepository;

    private final ProductPromotionService  productService;


    public CartService(CartRepository cartRepositoryPort,  ProductPromotionService productServiceClient,  ProductPromotionService productPromotionService) {
        this.cartRepository = cartRepositoryPort;
        this.productService =  productServiceClient;
    }

    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public void addItem(Long idProduct, Long idCart, int quantity) {
        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new RuntimeException("Panier introuvable"));


        List<ProductPromotion> productsPromotion = this.productService.getAllProductPromotionsByReference(idProduct);


        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProductId().equals(idProduct))
                .findFirst()
                .orElse(null);

        if (item != null) {
            // Produit déjà présent : on augmente la quantité
            for (int i = 0; i < quantity; i++) {
                    item.setAppliedDiscount(item.getAppliedDiscount().add(productsPromotion.getFirst().getReductionValeur()));
                    productsPromotion.removeFirst();
            }
            item.setQuantite(Integer.valueOf(item.getQuantite() + quantity));
        } else {
            // Nouveau produit : on crée un nouvel item
            CartItem newItem = new CartItem();
            newItem.setProductId(idProduct);
            newItem.setUnitPrice(BigDecimal.valueOf(0)); //TODO recup le prix de l'article sans reduc
            newItem.setAppliedDiscount(BigDecimal.valueOf(0));
            for (int i = 0; i < quantity; i++) {
                newItem.setAppliedDiscount(newItem.getAppliedDiscount().add(productsPromotion.getFirst().getReductionValeur()));
                productsPromotion.removeFirst();

            }
            newItem.setQuantite(Integer.valueOf(quantity));
            cart.getItems().add(newItem);
        }

        this.cartRepository.save(cart);
    }





    public void removeItem(Long idProduct, Long idCart) {

    }

    public Float getPrice(Integer idCart) {
        return null; //TODO
    }

    public void soldCart(Integer idCart, Integer price) {

    }
  
}
