package fr.univlille.sra1.groupeD.promotion_services;

import fr.univlille.sra1.groupeD.promotion_services.application.service.XforYAmountPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XforYAmountPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class XforYAmountPromotionServiceTest {

    @Mock
    private XforYAmountPromotionRepository xforYAmountPromotionRepository;



    @Mock
    private PromotionEventPublisherPort promotionEventPublisherPort;

    @InjectMocks
    private XforYAmountPromotionService xforYAmountPromotionService;

    @InjectMocks
    private XforYAmountPromotionService promotionService;

    @Mock
    private XforYAmountPromotionRepository promotionRepository;

    @Mock
    private ProductServicePort productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ---------------------------------
    // Test de création d'une promotion
    // ---------------------------------

    @Test
    void createXPlusOneFreePromotion_shouldThrowException_whenProductDoesNotExist() {
        // given
        XforYAmountPromotion promo = new XforYAmountPromotion();
        promo.setProductRefs(List.of("UNKNOWN-PROD"));

        when(productService.getProductsByCriteria(null, null, "UNKNOWN-PROD", false))
                .thenReturn(List.of()); // produit introuvable

        // when + then
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class,
                () -> promotionService.createXPlusOneFreePromotion(promo));

        assertEquals("Product does not exist", ex.getMessage());
        verify(promotionRepository, never()).save(any());
        verify(promotionEventPublisherPort, never()).publishPromotionCreated(any());
    }



    @Test
    void findByProductRefActive_shouldReturnNullIfNotFound() {
        when(xforYAmountPromotionRepository.findByProductRefActive("BAD-REF"))
                .thenReturn(Optional.empty());

        XforYAmountPromotion result = xforYAmountPromotionService.findByProductRefActive("BAD-REF");

        assertNull(result);
    }

    // ---------------------------------
    // Test findByProductId
    // ---------------------------------
    @Test
    void findByProductId_shouldReturnPromotionIfExists() {
        XforYAmountPromotion promo = new XforYAmountPromotion();
        promo.setId(10L);

        when(xforYAmountPromotionRepository.findById(10L))
                .thenReturn(Optional.of(promo));

        XforYAmountPromotion result = xforYAmountPromotionService.findByProductId(10L);

        assertNotNull(result);
        assertEquals(10L, result.getId());
    }

    @Test
    void findByProductId_shouldReturnNullIfNotFound() {
        when(xforYAmountPromotionRepository.findById(99L))
                .thenReturn(Optional.empty());

        XforYAmountPromotion result = xforYAmountPromotionService.findByProductId(99L);

        assertNull(result);
    }


}
