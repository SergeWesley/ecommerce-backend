package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.StockJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;


@Repository
public class StockRepositoryImpl implements StockRepository {
	
	private final StockJPARepository jpaRepo;

	public StockRepositoryImpl(StockJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}

	@Override
	public StockEntity findById(Long id) {
		return this.jpaRepo.findById(id).get();
	}

	@Override
	public StockEntity save(StockEntity stock) {
		return this.jpaRepo.save(stock);
	}

	@Override
	public void deleteById(Long id) {
		this.jpaRepo.deleteById(id);
	}

}
