package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineEntity;

public interface OrderLineJPARepository extends JpaRepository<OrderLineEntity, Long> {

}
