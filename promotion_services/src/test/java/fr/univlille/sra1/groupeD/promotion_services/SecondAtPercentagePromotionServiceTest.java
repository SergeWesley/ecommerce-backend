package fr.univlille.sra1.groupeD.promotion_services;

import fr.univlille.sra1.groupeD.promotion_services.application.service.SecondAtPercentagePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SecondAtPercentagePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SecondAtPercentagePromotionServiceTest {

    @Mock
    private ProductServicePort productService;

    @Mock
    private SecondAtPercentagePromotionRepository promotionRepository;

    @Mock
    private PromotionEventPublisherPort promotionEventPublisherPort;

    @InjectMocks
    private SecondAtPercentagePromotionService promotionService;

    @BeforeEach
    void setUp() {
        // Le constructeur du service a plusieurs paramètres similaires,
        // donc on force l’injection correcte du repo et du port produit :
        ReflectionTestUtils.setField(promotionService, "secondAtPercentagePromotionRepository", promotionRepository);
        ReflectionTestUtils.setField(promotionService, "productService", productService);
    }

    @Test
    void createSecondAtPercentagePromotion_shouldSavePromotion_whenProductExists() {
        // given
        SecondAtPercentagePromotion promo = new SecondAtPercentagePromotion();
        promo.setProductRefs(List.of("PROD-MILK"));

        Product mockProduct = new Product();
        mockProduct.setReference("PROD-WTW-001");

        when(productService.getProductsByCriteria(null, null, "PROD-MILK", false))
                .thenReturn(List.of(mockProduct));

        when(promotionRepository.save(promo)).thenReturn(promo);

        // when
        SecondAtPercentagePromotion saved = promotionService.createSecondAtPercentagePromotion(promo);

        // then
        assertNotNull(saved);
        verify(promotionRepository, times(1)).save(promo);
        verify(promotionEventPublisherPort, times(1)).publishPromotionCreated(promo);
    }

    @Test
    void createSecondAtPercentagePromotion_shouldThrow_whenProductDoesNotExist() {
        // given
        SecondAtPercentagePromotion promo = new SecondAtPercentagePromotion();
        promo.setProductRefs(List.of("PROD-MILK"));



        when(productService.getProductsByCriteria(null, null, "PROD-MILK", false))
                .thenReturn(Collections.emptyList());

        // when + then
        assertThrows(ResourceNotFoundException.class, () -> promotionService.createSecondAtPercentagePromotion(promo));
        verify(promotionRepository, never()).save(any());
        verify(promotionEventPublisherPort, never()).publishPromotionCreated(any());
    }

    @Test
    void findById_shouldReturnPromotion_whenExists() {
        // given
        SecondAtPercentagePromotion promo = new SecondAtPercentagePromotion();
        when(promotionRepository.findById(1L)).thenReturn(Optional.of(promo));

        // when
        SecondAtPercentagePromotion result = promotionService.findById(1L);

        // then
        assertNotNull(result);
        verify(promotionRepository, times(1)).findById(1L);
    }

    @Test
    void findByProductRefActive_shouldReturnPromotion_whenExists() {
        // given
        SecondAtPercentagePromotion promo = new SecondAtPercentagePromotion();
        when(promotionRepository.findByProductRefActive("PROD-123")).thenReturn(Optional.of(promo));

        // when
        SecondAtPercentagePromotion result = promotionService.findByProductRefActive("PROD-123");

        // then
        assertNotNull(result);
        verify(promotionRepository, times(1)).findByProductRefActive("PROD-123");
    }

    @Test
    void getAllActiveSecondAtPercentagePromotions_shouldReturnList() {
        // given
        List<SecondAtPercentagePromotion> promos = List.of(new SecondAtPercentagePromotion(), new SecondAtPercentagePromotion());
        when(promotionRepository.findAllActive()).thenReturn(promos);

        // when
        List<SecondAtPercentagePromotion> result = promotionService.getAllActiveSecondAtPercentagePromotions();

        // then
        assertEquals(2, result.size());
        verify(promotionRepository, times(1)).findAllActive();
    }
}
