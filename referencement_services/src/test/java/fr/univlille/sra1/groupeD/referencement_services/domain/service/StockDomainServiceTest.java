package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

public class StockDomainServiceTest {
	
	private StockDomainService stockDomainService;
	private List<Stock> stocks;
	
	@BeforeEach
	public void setUp() throws ParseException {
		this.stockDomainService = new StockDomainService();
		this.stocks = asList(
				new Stock("", "", 0, new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"), "REF-BAN"),
				new Stock("", "", 0, null, "REF-MILK"),
				new Stock("", "", 0, null, "REF-MUG"));
	}
	
	@Test
	public void ExistingStockFound() {
		Stock existingStock = this.stockDomainService.getExistingStock(stocks, "REF-MILK");
		assertEquals(existingStock, this.stocks.get(1));
	}
	
	@Test
	public void ExistingStockNotFound() {
		Stock existingStock = this.stockDomainService.getExistingStock(stocks, "REF-Null");
		assertNull(existingStock);
	}
	
	@Test
	public void updateStockWithoutDate() throws ParseException {
		this.stockDomainService.updateExistingStock(this.stocks.get(0), null, 5, false);
		assertTrue(this.stocks.get(0).getQty() == 5);
		assertEquals(this.stocks.get(0).getExpirationDate(), new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"));
	}
	
	@Test
	public void updateStockWithNewDate() throws ParseException {
		this.stockDomainService.updateExistingStock(this.stocks.get(1), new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"), 5, true);
		assertTrue(this.stocks.get(1).getQty() == 5);
		assertEquals(this.stocks.get(1).getExpirationDate(),new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"));
	}
	
	@Test 
	public void updateStockWithNullDate() {
		this.stockDomainService.updateExistingStock(this.stocks.get(0), null, 5, true);
		assertTrue(this.stocks.get(0).getQty() == 5);
		assertNull(this.stocks.get(0).getExpirationDate());
	}
	
    @Test
    void testGetFilteredExpiredStocks_shouldReturnOnlyExpiredStocks() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        Date expiredDate = calendar.getTime();
        this.stocks.get(1).setExpirationDate(expiredDate);
        calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 1);
        Date futureDate = calendar.getTime();
        this.stocks.get(0).setExpirationDate(futureDate);

        List<Stock> result = this.stockDomainService.getFilteredExpiredStocks(this.stocks);

        assertEquals(1, result.size());
        assertTrue(result.contains(this.stocks.get(1)));
    }

    @Test
    void testGetFilteredExpiredStocks_shouldReturnEmptyListWhenNoExpiredStocks() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 5);
        Date futureDate = calendar.getTime();
        
        for (Stock stock : this.stocks) {
        	stock.setExpirationDate(futureDate);
        }

        List<Stock> result = this.stockDomainService.getFilteredExpiredStocks(stocks);

        assertTrue(result.isEmpty());
    }

    @Test
    void testGetFilteredExpiredStocks_shouldReturnEmptyListWhenInputIsEmpty() {
        List<Stock> result = this.stockDomainService.getFilteredExpiredStocks(new ArrayList<>());
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

}
