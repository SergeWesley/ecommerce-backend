package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.UserEntity;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {}
