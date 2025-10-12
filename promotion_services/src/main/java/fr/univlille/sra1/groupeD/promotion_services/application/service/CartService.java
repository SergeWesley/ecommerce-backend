package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.ProductServiceClient;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;

@Service
public class CartService {

    private final CartRepository cartRepository;

    private final ProductServiceClient  productServiceClient;

    private final ProductPromotionService productPromotionService;

    public CartService(CartRepository cartRepositoryPort,  ProductServiceClient productServiceClient,  ProductPromotionService productPromotionService) {
        this.cartRepository = cartRepositoryPort;
        this.productServiceClient =  productServiceClient;
        this.productPromotionService = productPromotionService;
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

        if(! (this.productServiceClient.existsByReference(idProduct))) throw new IllegalArgumentException("Le product n'existe pas");

        List<ProductPromotion> productsPromotion = this.productPromotionService.getProductPromotionsByIdProduct(idProduct);

        //TODO aussi recup via productServiceClient si pas assez dans productsPromotion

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
            item.setQuantite(item.getQuantite() + quantity);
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
            newItem.setQuantite(quantity);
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
