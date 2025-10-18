package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineId;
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
	
	@Override
	public void configureOrderEntity(OrderEntity orderEntity) {
		orderEntity.getOrderLines()
		.forEach(ole -> {
			ole.setOrder(orderEntity);
			ole.setOrderId(new OrderLineId());
			ole.getOrderId().setProductRef(ole.getProductRef());
			ole.setIsReturned(false);
			ole.setWithdrawalDateLimit(Date.from(LocalDate.now().plusDays(7).atStartOfDay(ZoneId.systemDefault()).toInstant()));
			});;
		orderEntity.setValidated(false);
	}
}
