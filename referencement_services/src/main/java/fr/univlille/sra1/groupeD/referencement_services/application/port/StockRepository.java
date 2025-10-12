package fr.univlille.sra1.groupeD.referencement_services.application.port;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;

public interface StockRepository {
	
	public StockEntity findById(Long id);
	
	public StockEntity save(StockEntity stock);
	
	public void deleteById(Long id);
	
	

}
