package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.ProductJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.ProductSpecifications;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;

public class ProductRepositoryImpl implements ProductRepository{
	
	private ProductJPARepository jpaRepo;

	@Override
	public Page<ProductEntity> searchProduct(List<String> categories, String name, String reference,
			int page) {
		Specification<ProductEntity> spec = ProductSpecifications.hasCategories(categories); ;
		spec = spec == null ? ProductSpecifications.nameStartsWith(name) : spec.and(ProductSpecifications.nameStartsWith(name));
		spec = spec == null ? ProductSpecifications.referenceStartsWith(reference) : spec.and(ProductSpecifications.referenceStartsWith(reference));
		Pageable pageable = PageRequest.of(0, 10);
		return jpaRepo.findAll(spec, pageable);
	}
	
}
