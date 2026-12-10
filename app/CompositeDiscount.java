package app;

import java.math.BigDecimal;
import java.util.List;
import cart.CartItem;
import pricing.Discount;

/** Stacks several Discounts by summing their amounts. Order caps the total at the subtotal. */
public class CompositeDiscount implements Discount {

    private final List<Discount> parts;

    public CompositeDiscount(List<Discount> parts) {
        if (parts == null || parts.isEmpty() || parts.contains(null)) {
            throw new IllegalArgumentException("At least one valid discount required");
        }
        this.parts = List.copyOf(parts);
    }

    @Override
    public BigDecimal calculateDiscount(List<CartItem> items) {
        BigDecimal total = BigDecimal.ZERO;
        for (Discount d : parts) {
            total = total.add(d.calculateDiscount(items));
        }
        return total;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        for (Discount d : parts) {
            if (sb.length() > 0) sb.append(" + ");
            sb.append(d.getDescription());
        }
        return sb.toString();
    }
}
