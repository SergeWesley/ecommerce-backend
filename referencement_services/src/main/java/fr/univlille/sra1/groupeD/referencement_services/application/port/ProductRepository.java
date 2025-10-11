package fr.univlille.sra1.groupeD.referencement_services.application.port;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.*;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.*;

@Repository
public interface ProductRepository {

	public Page<ProductResponse> findBy(List<CategoryRequest> categories, String name, int id);

}
