package product;

import java.math.BigDecimal;

public class Clothing extends Product {

    private static final BigDecimal TAX_RATE =
            new BigDecimal("12");

    public Clothing(String id, String name, BigDecimal basePrice) {
        super(id, name, basePrice, "Clothing");
    }

    @Override
    public BigDecimal getTaxRate() {
        return TAX_RATE;
    }
}