package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.CartDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.CartService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.CartRequestDto;

@RestController
@RequestMapping("cart")
/**
 * Contrôleur REST pour la gestion des paniers et des opérations associées.
 */
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private CartDtoMapper cartMapper;

    @GetMapping
    /**
     * Récupère tous les paniers.
     * @return liste des paniers
     */
    public List<Cart> getAllCarts() {
        return cartService.getAllCarts();
        }

    @GetMapping("/{idCart}")
    /**
     * Récupère un panier par son identifiant.
     * @param idCart identifiant du panier
     * @return le panier correspondant
     */
    public Cart getCartById(@PathVariable Long idCart) {
        return cartService.getCartById(idCart)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found with id " + idCart));
    }

    @PostMapping
    /**
     * Crée un nouveau panier.
     * @param cartRequest DTO du panier à créer
     * @return le panier créé
     */
    public Cart createCart(@RequestBody CartRequestDto cartRequest) {
        Cart cart = cartMapper.toDomain(cartRequest);
        return cartService.createCart(cart);
    }

    @PostMapping("/{idCart}/product/{reference}")
    /**
     * Ajoute un produit au panier.
     * @param idCart identifiant du panier
     * @param reference référence du produit à ajouter
     */
    public void addItem(@PathVariable Long idCart, @PathVariable String  reference) {
        cartService.addItem(reference, idCart);
    }

    // Retirer un produit du panier
    @DeleteMapping("/{idCart}/product/{idProduct}")
    /**
     * Retire un produit du panier.
     * @param idCart identifiant du panier
     * @param idProduct identifiant du produit à retirer
     */
    public void removeItem(@PathVariable Long idCart, @PathVariable Long idProduct) {
        cartService.removeItem(idProduct, idCart);
    }

    // Obtenir le prix total du panier
    @GetMapping("/{idCart}/price")
    /**
     * Récupère le prix total du panier.
     * @param idCart identifiant du panier
     * @return prix total
     */
    public Float getPrice(@PathVariable Long idCart) {
        return cartService.getPrice(idCart);
    }

    // Finaliser la vente
    @PostMapping("/{idCart}/sold")
    public void soldCart(@PathVariable Integer idCart, @RequestParam Integer price) {
        cartService.soldCart(idCart, price);
    }

    @PostMapping("/{idCart}/addPromo")
    public void addPromo(@PathVariable Long idCart, @RequestParam Long promoCode) {
        this.cartService.addPromoOnCart(idCart, promoCode);
    }
}
