package fr.univlille.sra1.groupeD.promotion_services.domain.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;

public interface CartService {

    void addProduct(Integer idProduct, Integer idCart);

    void removeProduct(Integer idProduct, Integer idCart);

    void addPromotion(MarketingOperation promotion);

    Float getPrice(Integer idCart);

    void soldCart(Integer idCart, Integer price);
}
