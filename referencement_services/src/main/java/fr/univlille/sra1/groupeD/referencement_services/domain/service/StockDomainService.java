package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

public class StockDomainService {

	/**
	 * Verify if a stock with the specified lot exist. 
	 * If true return the existing stock. Otherwise, return null.
	 * @param stocks
	 * @param lot
	 * @return
	 */
	public Stock getExistingStock(List<Stock> stocks, String lot) {
		for (Stock stock : stocks) {
			if (stock.getLot().equals(lot)) {
				return stock;
			}
		}
		return null;
	}
	
	/**
	 * Filter the stocks list in parameter by checking 
	 * if the date of a stock is before the current date then return a new list.
	 * @param stocks
	 * @return
	 */
	public List<Stock> getFilteredExpiredStocks(List<Stock> stocks) {
		return stocks.stream()
				.filter(stock ->(
				stock.getExpirationDate() != null && stock.getExpirationDate().before(new Date())))
				.collect(Collectors.toList());
	}
	
	/**
	 * Update the qty of the stock. 
	 * If updateExpirationDate is true, we update the expirationDate.
	 * @param product
	 * @param newStock
	 * @param updateExpirationDate
	 */
    public void addOrUpdateStock(Product product, Stock newStock, boolean updateExpirationDate) {
        Optional<Stock> existingStockOpt = product.getStock().stream()
                .filter(s -> s.getLot().equals(newStock.getLot()))
                .findFirst();

        if (existingStockOpt.isPresent()) {
            Stock existingStock = existingStockOpt.get();
            existingStock.setQty(existingStock.getQty() + newStock.getQty());

            if (updateExpirationDate && newStock.getExpirationDate() != null) {
                existingStock.setExpirationDate(newStock.getExpirationDate());
            }
        } else {
            product.getStock().add(newStock);
        }
    }
	
}
