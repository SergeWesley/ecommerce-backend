package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.text.ParseException;
import java.text.SimpleDateFormat;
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

}
