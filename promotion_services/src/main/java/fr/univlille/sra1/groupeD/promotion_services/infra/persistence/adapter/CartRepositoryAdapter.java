package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.CartEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.CartJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.CartMapper;

@Repository
public class CartRepositoryAdapter implements CartRepository {

    private final CartJpaRepository cartJpaRepository;
    private final CartMapper cartMapper;

    public CartRepositoryAdapter(CartJpaRepository cartJpaRepository, CartMapper cartMapper) {
        this.cartJpaRepository = cartJpaRepository;
        this.cartMapper = cartMapper;
    }

    @Override
    public Optional<Cart> findById(Long id) {
        return cartJpaRepository.findById(id)
            .map(cartMapper::toDomain);
    }

    @Override
    public Optional<Cart> findByUserId(Long userId) {
        return cartJpaRepository.findByUserId(userId)
            .map(cartMapper::toDomain);
    }

    @Override
    public List<Cart> findAll() {
        return cartJpaRepository.findAll().stream()
            .map(cartMapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public Cart save(Cart cart) {
        CartEntity entity = cartMapper.toEntity(cart);
        CartEntity savedEntity = cartJpaRepository.save(entity);
        return cartMapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        cartJpaRepository.deleteById(id);;
    }
}
