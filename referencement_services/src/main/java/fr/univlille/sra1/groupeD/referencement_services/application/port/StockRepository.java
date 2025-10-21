package fr.univlille.sra1.groupeD.referencement_services.application.port;

import java.util.List;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;

public interface StockRepository {
	
	public List<StockEntity> findAll();
	
	public StockEntity findByLot(String lot);
	
	public StockEntity findById(Long id);
	
	public StockEntity save(StockEntity stock);
	
	public void deleteById(Long id);
	
	public void deleteByLot(String lot);
	
	

}
