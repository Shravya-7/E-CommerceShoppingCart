
package pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import cart.CartItem;

public class PercentageDiscount implements Discount {

    private final BigDecimal percentage;

    public PercentageDiscount(BigDecimal percentage) {

        if (percentage == null ||
            percentage.compareTo(BigDecimal.ZERO) < 0 ||
            percentage.compareTo(new BigDecimal("100")) > 0) {

            throw new IllegalArgumentException("Invalid percentage");
        }

        this.percentage = percentage;
    }

    @Override
    public BigDecimal calculateDiscount(List<CartItem> items) {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (CartItem item : items) {
            subtotal = subtotal.add(item.getLineTotal());
        }

        return subtotal.multiply(percentage)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String getDescription() {
        return percentage + "% Discount";
    }
}
