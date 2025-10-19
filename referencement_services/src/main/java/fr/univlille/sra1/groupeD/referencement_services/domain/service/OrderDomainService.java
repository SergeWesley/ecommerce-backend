package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

public class OrderDomainService {
	
	
	/**
	 * Sorts the list of stock items by their expiration date in ascending order.
	 * If a stock item has no expiration date (null), it is placed at the end of the list.
	 *
	 * @param stockList The list of stocks to sort.
	 * @return A new sorted list with soon-to-expire stock items first.
	 */
    public List<Stock> sortStocksByExpiration(List<Stock> stockList) {
        return stockList.stream()
        				.sorted(Comparator.comparing((Stock s) -> {
        					Date d = s.getExpirationDate();
        					return d == null ? new Date(Long.MAX_VALUE) : d;
        					}
        				))
        				.collect(Collectors.toList());
        }
    
    /**
     * Consumes the requested quantity from the provided list of stocks.
     * It updates the stock quantities in-place, reducing them as needed, 
     * and stops once the total quantity is fulfilled or the stocks are exhausted.
     *
     * @param stocks The list of stocks to consume from.
     * @param qtyToConsume The total quantity to consume.
     * @return The remaining quantity that could not be fulfilled (0 if fully consumed).
     */
    public int consumeQuantityFromStocks(List<Stock> stocks, int qtyToConsume) {
        int remaining = qtyToConsume;

        for (Stock stock : stocks) {
            if (remaining == 0) break;
            if (stock.getQty() <= 0) continue;

            int qtyTaken = Math.min(remaining, stock.getQty());
            stock.setQty(stock.getQty() - qtyTaken);
            remaining -= qtyTaken;
        }

        return remaining;
    }
    
    public boolean hasTheWithdrawalDateLimitBeenPassed(Date withrawalDateLimit) {
        Date now = new Date();
    	long diffMs = now.getTime() - withrawalDateLimit.getTime();
        long sevenDaysMs = 7L * 24 * 60 * 60 * 1000;
        return diffMs > sevenDaysMs;
    }

}
