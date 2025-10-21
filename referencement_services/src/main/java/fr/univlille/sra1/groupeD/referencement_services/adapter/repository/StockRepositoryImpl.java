package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.StockJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;


@Repository
public class StockRepositoryImpl implements StockRepository {
	
	private StockJPARepository jpaRepo;
	
	public StockRepositoryImpl(StockJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}
	
	@Override
	public List<StockEntity> findAll() {
		return this.jpaRepo.findAll();
	}
	
	public StockEntity findByLot(String lot) {
		return this.jpaRepo.findByLot(lot).orElseThrow(
				() -> new EntityNotFoundException("Stock not found"));
	}

	@Override
	public StockEntity findById(Long id) {
		return this.jpaRepo.findById(id).orElseThrow(
				() -> new EntityNotFoundException("Stock not found"));
	}

	@Override
	public StockEntity save(StockEntity stock) {
		return this.jpaRepo.save(stock);
	}

	@Override
	public void deleteById(Long id) {
		this.jpaRepo.deleteById(id);
	}
	
	@Override
	public void deleteByLot(String lot) {
		StockEntity stock = this.jpaRepo.findByLot(lot).orElseThrow(
				() -> new EntityNotFoundException("Stock not found"));
		this.jpaRepo.delete(stock);
	}

}
