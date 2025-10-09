package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/{idCart}/product/{idProduct}")
    public void addItem(@PathVariable Long idCart, @PathVariable Long idProduct) {
        cartService.addItem(idProduct, idCart);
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
}
