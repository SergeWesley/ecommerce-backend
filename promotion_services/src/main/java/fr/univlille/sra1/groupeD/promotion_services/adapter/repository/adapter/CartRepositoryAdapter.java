package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.CartEntity;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.CartJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.CartMapper;

@Repository
/**
 * Adaptateur du repository pour la gestion des paniers (Cart).
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class CartRepositoryAdapter implements CartRepository {

    private final CartJpaRepository cartJpaRepository;
    private final CartMapper mapper;

    public CartRepositoryAdapter(CartJpaRepository cartJpaRepository, CartMapper mapper) {
        this.cartJpaRepository = cartJpaRepository;
        this.mapper = mapper;
    }

    @Override
    /**
     * Recherche un panier par son identifiant.
     * @param id identifiant du panier
     * @return panier trouvé ou vide si non trouvé
     */
    public Optional<Cart> findById(Long id) {
        return cartJpaRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    /**
     * Recherche les paniers d'un utilisateur par son identifiant.
     * @param userId identifiant de l'utilisateur
     * @return liste des paniers de l'utilisateur
     */
    public List<Cart> findByUserId(Long userId) {
        return cartJpaRepository.findByUserId(userId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    /**
     * Récupère tous les paniers.
     * @return liste des paniers
     */
    public List<Cart> findAll() {
        return cartJpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    /**
     * Sauvegarde un panier.
     * @param cart panier à sauvegarder
     * @return panier sauvegardé
     */
    public Cart save(Cart cart) {
        CartEntity entity = mapper.toEntity(cart);
        CartEntity savedEntity = cartJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    /**
     * Supprime un panier par son identifiant.
     * @param id identifiant du panier à supprimer
     */
    public void deleteById(Long id) {
        cartJpaRepository.deleteById(id);
    }
}
