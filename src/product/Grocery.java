package product;

import java.math.BigDecimal;

public class Grocery extends Product {

    private static final BigDecimal TAX_RATE =
            new BigDecimal("5");

    public Grocery(String id, String name, BigDecimal basePrice) {
        super(id, name, basePrice, "Grocery");
    }

    @Override
    public BigDecimal getTaxRate() {
        return TAX_RATE;
    }
}