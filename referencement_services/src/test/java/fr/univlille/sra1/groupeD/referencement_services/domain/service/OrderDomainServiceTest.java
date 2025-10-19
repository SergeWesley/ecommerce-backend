package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

public class OrderDomainServiceTest {

    private OrderDomainService service;

    @BeforeEach
    void setUp() {
        service = new OrderDomainService();
    }
    
    private Date getDate(int year, int month, int day) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month, day, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    @Test
    void testSortStocksByExpirationShouldSortWithNullsLast() {
        Stock stock1 = new Stock(null, 5, this.getDate(2025, Calendar.JANUARY, 1), null); 
        Stock stock2 = new Stock(null, 5, null, null); 
        Stock stock3 = new Stock(null, 5, this.getDate(2025, Calendar.MARCH, 1), null); 

        List<Stock> unsorted = Arrays.asList(stock2, stock3, stock1);
        List<Stock> sorted = service.sortStocksByExpiration(unsorted);

        assertThat(sorted).containsExactly(stock1, stock3, stock2);
    }

    @Test
    void testConsumeQuantityFromStocksShouldConsumeCorrectly() {
        Stock stock1 = new Stock(null, 3, null, null);
        Stock stock2 = new Stock(null, 4, null, null);
        List<Stock> stocks = Arrays.asList(stock1, stock2);
        int remaining = service.consumeQuantityFromStocks(stocks, 5);
        assertEquals(0, remaining);
        assertEquals(0, stock1.getQty());
        assertEquals(2, stock2.getQty());
    }

    @Test
    void testConsumeQuantityFromStocksShouldReturnRemainingIfInsufficient() {
        Stock stock1 = new Stock(null, 2, null, null);
        Stock stock2 = new Stock(null, 1, null, null);
        List<Stock> stocks = Arrays.asList(stock1, stock2);

        int remaining = service.consumeQuantityFromStocks(stocks, 5);

        assertEquals(2, remaining);
        assertEquals(0, stock1.getQty());
        assertEquals(0, stock2.getQty());
    }
}
