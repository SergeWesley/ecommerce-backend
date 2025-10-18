package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

public class OrderDomainService {
	
    public List<Stock> sortStocksByExpiration(List<Stock> stockList) {
        return stockList.stream()
        				.sorted(Comparator.comparing((Stock s) -> {
        					Date d = s.getExpirationDate();
        					return d == null ? new Date(Long.MAX_VALUE) : d;
        					}
        				))
        				.collect(Collectors.toList());
        }
    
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
    
    public List<Stock> getDepletedStock(Product product, List<Stock> stocks) {
        return stocks.stream()
            .filter(stock -> stock.getQty() == 0)
            .collect(Collectors.toList());
    }

}
