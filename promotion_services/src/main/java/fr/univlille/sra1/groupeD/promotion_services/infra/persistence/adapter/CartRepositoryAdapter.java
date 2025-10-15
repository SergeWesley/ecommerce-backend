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
    private final CartMapper mapper;

    public CartRepositoryAdapter(CartJpaRepository cartJpaRepository, CartMapper mapper) {
        this.cartJpaRepository = cartJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Cart> findById(Long id) {
        return cartJpaRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    public List<Cart> findByUserId(Long userId) {
        return cartJpaRepository.findByUserId(userId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }


    @Override
    public List<Cart> findAll() {
        return cartJpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public Cart save(Cart cart) {
        CartEntity entity = mapper.toEntity(cart);
        CartEntity savedEntity = cartJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        cartJpaRepository.deleteById(id);
    }
}
