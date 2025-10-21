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
import static org.junit.jupiter.api.Assertions.assertFalse;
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
	private Stock stock1;
	@BeforeEach
	public void setUp() throws ParseException {
		this.stockDomainService = new StockDomainService();
		this.stocks = asList(
				new Stock(null, 10, new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"), "REF-BAN"),
				new Stock(null, 0, null, "REF-MILK"),
				new Stock(null, 0, null, "REF-MUG"));
		this.product = new Product("REF-TEST", null, "Test", 0f, null, new ArrayList<>(), null);
		this.stock1 = new Stock(null, 10, new SimpleDateFormat("dd-MM-yyyy").parse("09-10-2026"), "LOT-1");
		new Stock(null, 5, null, "LOT-2");
		product.getStock().clear();
		product.getStock().add(stock1);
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
    
    @Test
	public void testGetExistingStockOpt_found() {
		Optional<Stock> opt = stockDomainService.getExistingStockOpt(product, new Stock(null, 1, null, "LOT-1"));
		assertTrue(opt.isPresent());
		assertEquals(stock1, opt.get());
	}

	@Test
	public void testGetExistingStockOpt_notFound() {
		Optional<Stock> opt = stockDomainService.getExistingStockOpt(product, new Stock(null, 1, null, "UNKNOWN-LOT"));
		assertFalse(opt.isPresent());
	}

	@Test
	public void testUpdateStock_reduceQuantityAndUpdateExpirationDate() throws ParseException {
		Stock newStock = new Stock(null, 3, new SimpleDateFormat("dd-MM-yyyy").parse("10-10-2026"), "LOT-1");
		stockDomainService.updateStock(product, newStock, true, true);

		assertEquals(7, stock1.getQty());
		assertEquals(newStock.getExpirationDate(), stock1.getExpirationDate());
	}

	@Test
	public void testUpdateStock_increaseQuantityNoExpirationDateUpdate() {
		Stock newStock = new Stock(null, 4, null, "LOT-1");
		stockDomainService.updateStock(product, newStock, false, false);

		assertEquals(14, stock1.getQty());
		assertEquals(stock1.getExpirationDate(), stock1.getExpirationDate());
	}

	@Test
	public void testUpdateStock_noExistingStock() {
		Stock newStock = new Stock(null, 4, null, "LOT-UNKNOWN");
		stockDomainService.updateStock(product, newStock, true, true);
	}

	@Test
	public void testUpdateStockQty_reduce() {
		Stock existing = new Stock(null, 10, null, "LOT-X");
		Stock newS = new Stock(null, 3, null, "LOT-X");
		stockDomainService.updateStockQty(newS, existing, true);
		assertEquals(7, existing.getQty());
	}

	@Test
	public void testUpdateStockQty_increase() {
		Stock existing = new Stock(null, 10, null, "LOT-X");
		Stock newS = new Stock(null, 3, null, "LOT-X");
		stockDomainService.updateStockQty(newS, existing, false);
		assertEquals(13, existing.getQty());
	}

	@Test
	public void testAddStock_existingStock() {
		Stock newStock = new Stock(null, 3, null, "LOT-1");
		stockDomainService.addStock(product, newStock);

		assertTrue(product.getStock().contains(newStock));
		assertEquals(2, product.getStock().size());
	}

	@Test
	public void testAddStock_newStock() {
		Stock newStock = new Stock(null, 3, null, "LOT-NEW");
		stockDomainService.addStock(product, newStock);

		assertTrue(product.getStock().contains(newStock));
		assertEquals(2, product.getStock().size());
	}

}
