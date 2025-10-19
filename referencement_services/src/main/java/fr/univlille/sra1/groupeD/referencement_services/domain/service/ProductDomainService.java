package fr.univlille.sra1.groupeD.referencement_services.domain.service;

import java.lang.reflect.Field;
import java.math.BigDecimal;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;

public class ProductDomainService {

    /**
     * Copy non null Field from the Product source to the Product target.
     *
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

    /**
     * Calculate the discounted price based on the original price and discount
     * rate.
     *
     * @param price
     * @param discountRate
     * @return the discounted price
     */
    public float calculateDiscountedPriceByRate(float price, BigDecimal discountRate) {

        if (discountRate == null) {
            return price;
        }
        BigDecimal discountAmount = BigDecimal.valueOf(price).multiply(discountRate).divide(BigDecimal.valueOf(100));
        return price - discountAmount.floatValue();
    }

    /**
     * Calculate the discounted price based on the original price and discount
     * amount.
     *
     * @param price
     * @param discountAmount
     * @return the discounted price
     */
    public float calculateDiscountedPriceByAmount(float price, BigDecimal discountAmount) {

        if (discountAmount == null) {
            return price;
        }
        return price - discountAmount.floatValue();
    }

}
