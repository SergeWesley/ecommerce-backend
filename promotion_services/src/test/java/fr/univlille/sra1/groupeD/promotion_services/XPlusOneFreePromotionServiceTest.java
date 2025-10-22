package fr.univlille.sra1.groupeD.promotion_services;
import fr.univlille.sra1.groupeD.promotion_services.application.service.XPlusOneFreePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XPlusOneFreePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class XPlusOneFreePromotionServiceTest {

    @Mock
    private ProductServicePort productServicePort;

    @Mock
    private PromotionEventPublisherPort promotionEventPublisherPort;

    @Mock
    private XPlusOneFreePromotionRepository promotionRepository;

    @InjectMocks
    private XPlusOneFreePromotionService promotionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ✅ Cas 1 : Création avec un produit existant
    @Test
    void createXPlusOneFreePromotion_shouldSavePromotion_whenProductExists() {
        // given
        XPlusOneFreePromotion promo = new XPlusOneFreePromotion();
        promo.setProductRefs(List.of("PROD-123"));

        Product product = new Product();
        product.setReference("PROD-123");

        when(productServicePort.getProductsByCriteria(null, null, "PROD-123", false))
                .thenReturn(List.of(product));

        when(promotionRepository.save(promo)).thenReturn(promo);

        // when
        XPlusOneFreePromotion result = promotionService.createXPlusOneFreePromotion(promo);

        // then
        assertNotNull(result);
        verify(promotionRepository, times(1)).save(promo);
        verify(promotionEventPublisherPort, times(1)).publishPromotionCreated(promo);
    }

    // ❌ Cas 2 : Produit inexistant
    @Test
    void createXPlusOneFreePromotion_shouldThrowException_whenProductDoesNotExist() {
        // given
        XPlusOneFreePromotion promo = new XPlusOneFreePromotion();
        promo.setProductRefs(List.of("UNKNOWN-PROD"));

        when(productServicePort.getProductsByCriteria(null, null, "UNKNOWN-PROD", false))
                .thenReturn(List.of()); // pas de produit

        // when + then
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class,
                () -> promotionService.createXPlusOneFreePromotion(promo));

        assertEquals("Product does not exist", ex.getMessage());
        verify(promotionRepository, never()).save(any());
        verify(promotionEventPublisherPort, never()).publishPromotionCreated(any());
    }

    // 🔎 Cas 3 : Recherche par référence produit
    @Test
    void findByProductRefActive_shouldReturnPromotion_whenExists() {
        // given
        XPlusOneFreePromotion promo = new XPlusOneFreePromotion();
        when(promotionRepository.findByProductRefActive("PROD-123"))
                .thenReturn(Optional.of(promo));

        // when
        XPlusOneFreePromotion result = promotionService.findByProductRefActive("PROD-123");

        // then
        assertNotNull(result);
        verify(promotionRepository, times(1)).findByProductRefActive("PROD-123");
    }

    // 📋 Cas 4 : Récupération de toutes les promotions
    @Test
    void findAll_shouldReturnListOfPromotions() {
        // given
        when(promotionRepository.findAll()).thenReturn(List.of(new XPlusOneFreePromotion(), new XPlusOneFreePromotion()));

        // when
        List<XPlusOneFreePromotion> result = promotionService.findAll();

        // then
        assertEquals(2, result.size());
        verify(promotionRepository, times(1)).findAll();
    }

    // 🔍 Cas 5 : Recherche par ID
    @Test
    void findById_shouldReturnPromotion_whenExists() {
        // given
        XPlusOneFreePromotion promo = new XPlusOneFreePromotion();
        when(promotionRepository.findById(1L)).thenReturn(Optional.of(promo));

        // when
        XPlusOneFreePromotion result = promotionService.findById(1L);

        // then
        assertNotNull(result);
        verify(promotionRepository, times(1)).findById(1L);
    }

    @Test
    void findById_shouldReturnNull_whenNotExists() {
        // given
        when(promotionRepository.findById(99L)).thenReturn(Optional.empty());

        // when
        XPlusOneFreePromotion result = promotionService.findById(99L);

        // then
        assertNull(result);
        verify(promotionRepository, times(1)).findById(99L);
    }
}
