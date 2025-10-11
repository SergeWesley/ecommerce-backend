package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "prommotions_produit", schema = "promotions")
public class ProductPromotionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long produitId;  // Référence par ID uniquement

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal reductionPourcentage;
    private BigDecimal reductionValeur;
}
