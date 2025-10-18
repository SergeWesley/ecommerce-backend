package fr.univlille.sra1.groupeD.referencement_services.application.port;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;

public interface OrderRepository {

	void save(OrderEntity orderEntity);

	OrderEntity findById(Long id);

	void configureOrderEntity(OrderEntity orderEntity);

}
