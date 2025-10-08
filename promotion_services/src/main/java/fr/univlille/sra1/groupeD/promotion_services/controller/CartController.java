package fr.univlille.sra1.groupeD.promotion_services.controller;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("cart/{user}")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/{idCart}/product/{idProduct}")
    public void addProduct(@PathVariable Integer idCart, @PathVariable Integer idProduct) {
        cartService.addProduct(idProduct, idCart);
    }

    // Retirer un produit du panier
    @DeleteMapping("/{idCart}/product/{idProduct}")
    public void removeProduct(@PathVariable Integer idCart, @PathVariable Integer idProduct) {
        cartService.removeProduct(idProduct, idCart);
    }

    // Ajouter une promotion
    @PostMapping("/{idCart}/promotion")
    public void addPromotion(@PathVariable Integer idCart, @RequestBody MarketingOperation promotion) {
        cartService.addPromotion(promotion);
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
