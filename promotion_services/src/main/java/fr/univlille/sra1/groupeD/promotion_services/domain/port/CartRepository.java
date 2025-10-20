package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

public interface CartRepository {
    /**
     * Recherche un panier par son identifiant.
     * @param id identifiant du panier
     * @return une Optional contenant le panier si il existe
     */
    Optional<Cart> findById(Long id);

    /**
     * Retourne tous les paniers.
     * @return liste des paniers
     */
    List<Cart> findAll();

    /**
     * Sauvegarde un panier.
     * @param cart le panier à sauvegarder
     * @return le panier sauvegardé
     */
    Cart save(Cart cart);

    /**
     * Supprime un panier par son identifiant.
     * @param id identifiant du panier à supprimer
     */
    void deleteById(Long id);

    /**
     * Retourne les paniers d'un utilisateur donné.
     * @param userId identifiant de l'utilisateur
     * @return liste des paniers de l'utilisateur
     */
    List<Cart> findByUserId(Long userId);
}
