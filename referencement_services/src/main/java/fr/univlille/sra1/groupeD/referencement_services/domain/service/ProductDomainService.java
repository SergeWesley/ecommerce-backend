package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.lang.reflect.Field;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;

public class ProductDomainService {
	
	
	/**
	 * Copy non null Field from the Product source to the Product target.
	 * @param target
	 * @param source
	 */
	public void transfertFieldsValuesFromSourceToTarget(Product target, Product source) {
		Field[] requestFieldList = source.getClass().getDeclaredFields();
		for (Field f : requestFieldList) {
			f.setAccessible(true);
			try {
				Object value = f.get(source);
				if (value != null) {
					String fieldName = f.getName();
					Field entityField = target.getClass().getDeclaredField(fieldName);
					entityField.setAccessible(true);
	                if (entityField.getType().isAssignableFrom(f.getType())) {
	                    entityField.set(target, value);
	                }
				}
			} catch (NoSuchFieldException | IllegalAccessException e) {
                continue;
            }
			
		}
	}

}
