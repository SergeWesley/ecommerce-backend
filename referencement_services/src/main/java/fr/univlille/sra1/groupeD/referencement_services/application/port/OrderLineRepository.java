package fr.univlille.sra1.groupeD.referencement_services.application.port;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineId;

public interface OrderLineRepository {
	
	public OrderLineEntity findById(OrderLineId id);

}
