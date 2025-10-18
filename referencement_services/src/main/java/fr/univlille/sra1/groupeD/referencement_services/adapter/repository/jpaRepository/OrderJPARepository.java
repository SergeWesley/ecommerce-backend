package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;

public interface OrderJPARepository extends JpaRepository<OrderEntity, Long> {

}
