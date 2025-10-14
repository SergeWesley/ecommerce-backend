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
public class CartController {

    @Autowired
    private CartService cartService;


    @Autowired
    private CartDtoMapper cartMapper;

    @GetMapping
    public List<Cart> getAllCarts() {
        return cartService.getAllCarts();
    }

    @GetMapping("/{idCart}")
    public Cart getCartById(@PathVariable Long idCart) {
        return cartService.getCartById(idCart)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found with id " + idCart));
    }

    @PostMapping
    public Cart createCart(@RequestBody CartRequestDto cartRequest) {
        Cart cart = cartMapper.toDomain(cartRequest);
        return cartService.createCart(cart);
    }

    @PostMapping("/{idCart}/product/{idProduct}")
    public void addItem(@PathVariable Long idCart, @PathVariable Long idProduct) {
        cartService.addItem(idProduct, idCart,1);
    }

    @PostMapping("/{idCart}/product/{idProduct}/{quantity}")
    public void addItem(@PathVariable Long idCart, @PathVariable Long idProduct,  @PathVariable Integer quantity) {
        cartService.addItem(idProduct, idCart,quantity);
    }

    // Retirer un produit du panier
    @DeleteMapping("/{idCart}/product/{idProduct}")
    public void removeItem(@PathVariable Long idCart, @PathVariable Long idProduct) {
        cartService.removeItem(idProduct, idCart);
    }

    // Obtenir le prix total du panier
    @GetMapping("/{idCart}/price")
    public Float getPrice(@PathVariable Integer idCart) {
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
