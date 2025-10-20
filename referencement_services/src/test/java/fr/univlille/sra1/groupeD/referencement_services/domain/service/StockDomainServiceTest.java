package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import static java.util.Arrays.asList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

public class StockDomainServiceTest {
	
	private StockDomainService stockDomainService;
	private List<Stock> stocks;
	private Product product;
	
	@BeforeEach
	public void setUp() throws ParseException {
		this.stockDomainService = new StockDomainService();
		this.stocks = asList(
				new Stock(null, 10, new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"), "REF-BAN"),
				new Stock(null, 0, null, "REF-MILK"),
				new Stock(null, 0, null, "REF-MUG"));
		this.product = new Product("REF-TEST", null, "Test", 0f, null, null, null);
	}
	
	@Test
	public void testExistingStockFound() {
		Stock existingStock = this.stockDomainService.getExistingStock(stocks, "REF-MILK");
		assertEquals(existingStock, this.stocks.get(1));
	}
	
	@Test
	public void testExistingStockNotFound() {
		Stock existingStock = this.stockDomainService.getExistingStock(stocks, "REF-Null");
		assertNull(existingStock);
	}
	
    @Test
    void testShouldUpdateExistingStockQuantityAndExpirationDate() throws ParseException {
        Date date = new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026");
        this.product.setStock(new ArrayList<>(asList(this.stocks.get(0))));
        Stock newStock = new Stock(product, 5, date, "REF-BAN");

        this.stockDomainService.addOrUpdateStock(product, newStock, true);

        assertEquals(1, this.product.getStock().size());
        Stock updatedStock = this.product.getStock().get(0);
        assertEquals(15, updatedStock.getQty());
        assertEquals(date, updatedStock.getExpirationDate());
    }

    @Test
    void testShouldUpdateQuantityButNotExpirationDateIfFlagIsFalse() throws ParseException {
        Date oldDate = this.stocks.get(0).getExpirationDate();

        product.setStock(new ArrayList<>(asList(this.stocks.get(0))));
        Stock newStock = new Stock(product, 5, new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"), "REF-BAN");
        stockDomainService.addOrUpdateStock(product, newStock, false);

        assertEquals(1, product.getStock().size());
        Stock updatedStock = product.getStock().get(0);
        assertEquals(15, updatedStock.getQty());
        assertEquals(oldDate, updatedStock.getExpirationDate()); 
    }

    @Test
    void testShouldAddNewStockIfLotDoesNotExist() throws ParseException {
        product.setStock(new ArrayList<>(asList(this.stocks.get(0))));
        Stock newStock = new Stock(product, 7, new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"), "LOT-456");

        stockDomainService.addOrUpdateStock(product, newStock, true);

        assertEquals(2, product.getStock().size());

        Optional<Stock> addedStock = product.getStock().stream()
                .filter(s -> s.getLot().equals("LOT-456"))
                .findFirst();
        assertTrue(addedStock.isPresent());
        assertEquals(7, addedStock.get().getQty());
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
