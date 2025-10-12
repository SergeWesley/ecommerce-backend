package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.ProductServiceClient;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;

@Service
public class CartService {

    private final CartRepository cartRepository;

    private final ProductServiceClient  productServiceClient;

    public CartService(CartRepository cartRepositoryPort,  ProductServiceClient productServiceClient) {
        this.cartRepository = cartRepositoryPort;
        this.productServiceClient =  productServiceClient;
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

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProductId().equals(idProduct))
                .findFirst()
                .orElse(null);

        if (item != null) {
            // Produit déjà présent : on augmente la quantité
            item.setQuantite(item.getQuantite() + quantity);
        } else {
            // Nouveau produit : on crée un nouvel item
            CartItem newItem = new CartItem();
            newItem.setProductId(idProduct);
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
