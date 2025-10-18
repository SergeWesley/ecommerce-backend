package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineId;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.OrderLineJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderLineRepository;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;

@Repository
public class OrderLineRepositoryImpl implements OrderLineRepository {
	
	private OrderLineJPARepository jpaRepo;
	
	public OrderLineRepositoryImpl(OrderLineJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}

	@Override
	public OrderLineEntity findById(OrderLineId id) {
		return this.jpaRepo.findById(id).orElseThrow(
				() -> new EntityNotFoundException("OrderLine for " + "(" + id.getOrderId() + ", " + id.getProductRef() + ") not found"));
	}
	
}
