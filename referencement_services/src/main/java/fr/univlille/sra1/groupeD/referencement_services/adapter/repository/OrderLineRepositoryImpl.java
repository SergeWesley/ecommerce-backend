package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.OrderLineJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderLineRepository;

public class OrderLineRepositoryImpl implements OrderLineRepository {
	
	private OrderLineJPARepository jpaRepo;
	
	public OrderLineRepositoryImpl(OrderLineJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}
	
}
