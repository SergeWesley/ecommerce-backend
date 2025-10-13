package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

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
	 * Update the qty of the stock. 
	 * If the product of the stock is perishable, we update the expirationDate.
	 * @param existingStock
	 * @param expirationDate
	 * @param qty
	 */
	public void updateExistingStock(Stock stock, Date expirationDate, int qty, boolean updateExpirationDate) {
		stock.setQty(stock.getQty() + qty);
		if (updateExpirationDate) {
			stock.setExpirationDate(expirationDate);
		}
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
	
}
