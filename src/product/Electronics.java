package product;

import java.math.BigDecimal;

public class Electronics extends Product {

    public Electronics(String id, String name, BigDecimal basePrice) {
        super(id, name, basePrice, "Electronics");
    }

    @Override
    public BigDecimal getTaxRate() {
        return new BigDecimal("18");
    }
}