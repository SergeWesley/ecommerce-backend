package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.OrderJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderRepository;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
	
	private OrderJPARepository jpaRepo;
	
	public OrderRepositoryImpl(OrderJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}

	@Override
	public void save(OrderEntity orderEntity) {
		this.jpaRepo.save(orderEntity);
	}

	@Override
	public OrderEntity findById(Long id) {
		return this.jpaRepo.findById(id).orElseThrow(
				() -> new EntityNotFoundException("Order not found"));
	}

}
