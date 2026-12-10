
package pricing;

import java.math.BigDecimal;
import java.util.List;
import cart.CartItem;

public class FlatDiscount implements Discount {

    private final BigDecimal discountAmount;

    public FlatDiscount(BigDecimal discountAmount) {

        if (discountAmount == null ||
            discountAmount.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException("Invalid discount amount");
        }

        this.discountAmount = discountAmount;
    }

    @Override
    public BigDecimal calculateDiscount(List<CartItem> items) {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (CartItem item : items) {
            subtotal = subtotal.add(item.getLineTotal());
        }

        // Discount cannot exceed the subtotal
        return discountAmount.min(subtotal);
    }

    @Override
    public String getDescription() {
        return "Flat Discount of Rs. " + discountAmount;
    }
}
