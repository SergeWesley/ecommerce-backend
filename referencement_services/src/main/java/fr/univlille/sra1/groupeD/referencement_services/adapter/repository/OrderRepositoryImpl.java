package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.OrderJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderRepository;

public class OrderRepositoryImpl implements OrderRepository {
	
	private OrderJPARepository jpaRepo;
	
	public OrderRepositoryImpl(OrderJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}

}
