package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Type;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length = 64)
    private String reference;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false)
    private float price;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length = 20)
    private Type type;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "product_categories",
        joinColumns = @JoinColumn(name="product_id"),
        inverseJoinColumns = @JoinColumn(name="category_id")
    )
    @Builder.Default
    private Set<CategoryEntity> categories = new HashSet<>();
}
